const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_student_1";
const BOB_UID = "bob_student_2";
const ADMIN_UID = "admin_sana_1";
const ADMIN_EMAIL = "sanakhatun0870@gmail.com";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function validStudentProfile(uid, ts) {
  return {
    userId: uid,
    displayName: "Aarav Sharma",
    medium: "ENGLISH",
    dailyGoalMinutes: 45,
    streakDays: 3,
    lastStudyDate: "2026-12-01",
    examName: "Class 9 Annual Exam 2027",
    examDateMillis: 1799990000000,
    totalStudyMinutes: 120,
    completedChapterIds: ["math_ch1", "sci_ch1"],
    darkMode: false,
    reminderEnabled: true,
    reminderHour: 18,
    reminderMinute: 30,
    createdAt: ts,
    updatedAt: ts,
  };
}

test("Unauthenticated user is denied all reads and writes", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("subjects").where("published", "==", true).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validStudentProfile(ALICE_UID, new Date(Date.now() - 1000)))
  );
});

test("Owner can create and partially update StudentProfile; ghost fields and future timestamps fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validStudentProfile(ALICE_UID, past))
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      medium: "HINDI",
      dailyGoalMinutes: 60,
      completedChapterIds: ["math_ch1", "sci_ch1", "sst_hist_ch1"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost role escalation field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyGoalMinutes: 90,
      updatedAt: new Date(Date.now() + 60000),
    })
  );
});

test("Cross-user isolation blocks Bob from reading or modifying Alice's profile and subcollections", async () => {
  const past = new Date(Date.now() - 10000);
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("users").doc(ALICE_UID).set(validStudentProfile(ALICE_UID, past));
    await db.collection("users").doc(ALICE_UID).collection("bookmarks").doc("bm_1").set({
      userId: ALICE_UID,
      itemType: "QUESTION",
      subjectId: "math",
      chapterId: "math_ch1",
      title: "Rational Number Question",
      content: "Find five rational numbers between 1 and 2.",
      medium: "ENGLISH",
      createdAt: past,
      updatedAt: past,
    });
    await db.collection("users").doc(ALICE_UID).collection("saved_notes").doc("note_1").set({
      userId: ALICE_UID,
      subjectId: "science",
      chapterId: "sci_ch1",
      title: "Matter Summary",
      body: "Particles of matter have space between them.",
      tags: ["physics", "ncert"],
      offlineDownloaded: true,
      createdAt: past,
      updatedAt: past,
    });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("bookmarks").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("saved_notes").doc("note_1").get());
});

test("Student subcollections: test_attempts, bookmarks, saved_notes, study_logs", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const past = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("test_attempts").doc("att_1").set({
      userId: ALICE_UID,
      testId: "test_math_ch1",
      testTitle: "Number Systems Mock Test",
      subjectId: "math",
      totalQuestions: 20,
      correctCount: 17,
      wrongCount: 3,
      scorePercent: 85,
      timeSpentSeconds: 640,
      weakTopics: ["Irrational Numbers"],
      createdAt: past,
      updatedAt: past,
    })
  );

  // @DocumentId `id` key must be rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("bookmarks").doc("bm_bad").set({
      id: "bm_bad",
      userId: ALICE_UID,
      itemType: "FORMULA",
      subjectId: "math",
      chapterId: "math_ch2",
      title: "Algebra Identity",
      content: "(a+b)^2 = a^2 + 2ab + b^2",
      medium: "ENGLISH",
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("study_logs").doc("log_2026_12_01").set({
      userId: ALICE_UID,
      dateKey: "2026-12-01",
      minutesStudied: 45,
      chaptersCompletedCount: 2,
      testsTakenCount: 1,
      subjectId: "math",
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("test_attempts").get()
  );
});

test("Admin RBAC: email spoofing without email_verified fails; verified admin can publish curriculum", async () => {
  const spoofedAdminDb = testEnv
    .authenticatedContext("spoof_uid", { email: ADMIN_EMAIL, email_verified: false })
    .firestore();
  const past = new Date(Date.now() - 5000);

  await assertFails(
    spoofedAdminDb.collection("subjects").doc("sub_ai").set({
      titleEn: "Artificial Intelligence",
      titleHi: "कृत्रिम बुद्धिमत्ता",
      descriptionEn: "CBSE Skill Subject",
      descriptionHi: "सीबीएसई कौशल विषय",
      syllabusSummary: "Unit 1 to Unit 4",
      category: "Elective",
      published: true,
      createdBy: "spoof_uid",
      createdAt: past,
      updatedAt: past,
    })
  );

  const realAdminDb = testEnv
    .authenticatedContext(ADMIN_UID, { email: ADMIN_EMAIL, email_verified: true })
    .firestore();

  await assertSucceeds(
    realAdminDb.collection("subjects").doc("sub_ai").set({
      titleEn: "Artificial Intelligence",
      titleHi: "कृत्रिम बुद्धिमत्ता",
      descriptionEn: "CBSE Skill Subject",
      descriptionHi: "सीबीएसई कौशल विषय",
      syllabusSummary: "Unit 1 to Unit 4",
      category: "Elective",
      published: true,
      createdBy: ADMIN_UID,
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    realAdminDb.collection("online_tests").doc("test_custom_1").set({
      titleEn: "Force & Laws Quiz",
      titleHi: "बल और गति के नियम क्विज़",
      subjectId: "science",
      chapterId: "sci_ch9",
      durationMinutes: 15,
      questions: [
        {
          prompt: "SI unit of force is?",
          options: ["Newton", "Joule", "Watt", "Pascal"],
          correctIndex: 0,
          explanation: "Force is measured in Newton (N).",
        },
      ],
      published: true,
      createdBy: ADMIN_UID,
      createdAt: past,
      updatedAt: past,
    })
  );

  // Student filtered query on published == true succeeds; unfiltered query fails
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertSucceeds(aliceDb.collection("subjects").where("published", "==", true).get());
  await assertFails(aliceDb.collection("subjects").get());
  await assertFails(
    aliceDb.collection("subjects").doc("sub_ai").update({ titleEn: "Hacked", updatedAt: new Date(Date.now() - 1000) })
  );
});
