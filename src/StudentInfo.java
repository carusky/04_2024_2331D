       import java.util.Scanner;

    public class StudentInfo {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();

            System.out.print("Enter Index Number: ");
            String indexNumber = scanner.nextLine();

            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Gender (M/F): ");
            char gender = scanner.nextLine().charAt(0);

            System.out.print("Enter Department: ");
            String department = scanner.nextLine();

            System.out.print("Enter Level: ");
            int level = scanner.nextInt();

            System.out.print("Enter GPA: ");
            double gpa = scanner.nextDouble();

            System.out.println("\n=== STUDENT PROFILE ===");
            System.out.println("Name: " + fullName);
            System.out.println("Index: " + indexNumber);
            System.out.println("Age: " + age);
            System.out.println("Gender: " + gender);
            System.out.println("Department: " + department);
            System.out.println("Level: " + level);
            System.out.println("GPA: " + gpa);

            // Determine adult status
            String adultStatus = (age >= 18) ? "YES" : "NO";
            System.out.println("\nAdult Status: " + adultStatus);

            // Determine academic classification based on GPA
            String academicClass;
            if (gpa >= 3.5 && gpa <= 4.0) {
                academicClass = "First Class";
            } else if (gpa >= 3.0 && gpa < 3.5) {
                academicClass = "Second Class Upper";
            } else if (gpa >= 2.5 && gpa < 3.0) {
                academicClass = "Second Class Lower";
            } else if (gpa < 2.5 && gpa >= 0.0) {
                academicClass = "Pass";
            } else {
                academicClass = "Invalid GPA";
            }
            System.out.println("Academic Class: " + academicClass);

            System.out.println("===============");

            scanner.close();
        }
    }


