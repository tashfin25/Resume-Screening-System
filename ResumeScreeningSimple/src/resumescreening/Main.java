package resumescreening;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CandidateDAO dao = new CandidateDAO();
        ResumeAnalyzer analyzer = new ResumeAnalyzer();

        while (true) {
            System.out.println("\n===== RESUME SCREENING SYSTEM =====");
            System.out.println("1. Add candidate and analyze resume");
            System.out.println("2. View all candidates");
            System.out.println("3. Update candidate email");
            System.out.println("4. Delete candidate");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number from 1 to 5.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Candidate name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Email: ");
                        String email = sc.nextLine().trim();
                        System.out.print("Skills (comma separated): ");
                        String skills = sc.nextLine().trim();
                        System.out.print("Resume text file path: ");
                        String path = sc.nextLine().trim();
                        System.out.print("Required job skills (comma separated): ");
                        String required = sc.nextLine().trim();

                        double score = analyzer.analyzeResume(path, required);
                        Candidate candidate = new Candidate(0, name, email,
                                skills, path, score);
                        dao.addCandidate(candidate);
                        System.out.printf("Resume analyzed. Matching score: %.2f%%%n", score);
                        System.out.println("Candidate saved to MySQL.");
                        break;

                    case 2:
                        dao.viewCandidates();
                        break;

                    case 3:
                        System.out.print("Candidate ID: ");
                        int updateId = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New email: ");
                        dao.updateEmail(updateId, sc.nextLine().trim());
                        break;

                    case 4:
                        System.out.print("Candidate ID: ");
                        int deleteId = Integer.parseInt(sc.nextLine().trim());
                        dao.deleteCandidate(deleteId);
                        break;

                    case 5:
                        System.out.println("Thank you for using Resume Screening System.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Operation failed: " + e.getMessage());
                System.out.println("Check MySQL connection and resume file path.");
            }
        }
    }
}
