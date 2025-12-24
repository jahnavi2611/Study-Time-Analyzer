import java.io.*;
import java.util.*;

public class StudyTimeAnalyzer {

    private static final String FILE_NAME = "study_data.txt";

    static class StudySession {
        String subject;
        int minutes;

        StudySession(String subject, int minutes) {
            this.subject = subject;
            this.minutes = minutes;
        }

        @Override
        public String toString() {
            return subject + "," + minutes;
        }
    }

    private static void addSession(StudySession session) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(session.toString() + "\n");
            System.out.println("✅ Study session saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving study data.");
        }
    }

    private static List<StudySession> getAllSessions() {
        List<StudySession> sessions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                sessions.add(new StudySession(parts[0], Integer.parseInt(parts[1])));
            }
        } catch (IOException e) {
            // File may not exist initially
        }
        return sessions;
    }

    private static void analyzeSessions() {
        List<StudySession> sessions = getAllSessions();

        if (sessions.isEmpty()) {
            System.out.println("⚠ No study data found.");
            return;
        }

        Map<String, Integer> subjectTime = new HashMap<>();
        int totalTime = 0;

        for (StudySession s : sessions) {
            subjectTime.put(
                    s.subject,
                    subjectTime.getOrDefault(s.subject, 0) + s.minutes
            );
            totalTime += s.minutes;
        }

        System.out.println("\n📊 Study Analysis");
        System.out.println("Total Study Time: " + totalTime + " minutes");

        String topSubject = "";
        int maxTime = 0;

        for (String subject : subjectTime.keySet()) {
            int time = subjectTime.get(subject);
            System.out.println(subject + ": " + time + " minutes");

            if (time > maxTime) {
                maxTime = time;
                topSubject = subject;
            }
        }

        System.out.println("⭐ Most Studied Subject: " + topSubject);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Study Time Analyzer ---");
            System.out.println("1. Add Study Session");
            System.out.println("2. View Analysis");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Minutes Studied: ");
                    int minutes = sc.nextInt();

                    addSession(new StudySession(subject, minutes));
                    break;

                case 2:
                    analyzeSessions();
                    break;

                case 3:
                    System.out.println("🙏 Thank you! Keep learning.");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }
}
