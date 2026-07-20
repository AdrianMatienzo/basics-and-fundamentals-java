import java.util.*;

public class Matienzo_GradeAnalysisSystem {
    public static Scanner sc = new Scanner (System.in);
    public static boolean isValid;

    public static void getNames (String[] names, int numStudents){
        System.out.println("Enter names of students:");
        for (int i = 0; i < numStudents; i++){
            System.out.printf("Student %d - ", i + 1);
            names[i] = sc.nextLine();
        }
    }

    public static void getFinalGrades(int[] grades, String[] names, int numStudents){
        System.out.println("Enter final grades of students:");
        for (int i = 0;  i < numStudents; i++){
            isValid = false;
            while (!isValid) {
                System.out.printf("%-25s - ", names[i]);
                try {
                    grades[i] = sc.nextInt();
                    if (grades[i] < 0 || grades[i] > 100) {
                        throw new IllegalArgumentException();
                    }
                    isValid = true;
                } catch (InputMismatchException e) {
                    System.out.println("Please enter a valid number.");
                    sc.nextLine();
                } catch (IllegalArgumentException e) {
                    System.out.println("Grades must be between 0 and 100.");
                    sc.nextLine();
                }
            }
        }
    }

    public static void getLetterGrades(String[] letterGrade, int[] grades, int numStudents){
        for (int i = 0; i < numStudents; i++){
            if (grades[i] >= 98 && grades[i] <= 100){
                letterGrade[i] = "A+";
            }
            else if (grades[i] >= 92 && grades[i] <= 97){
                letterGrade[i] = "A";
            }
            else if (grades[i] >= 87 && grades[i] <= 91){
                letterGrade[i] = "B+";
            }
            else if (grades[i] >= 81 && grades[i] <= 86){
                letterGrade[i] = "B";
            }
            else if (grades[i] >= 77 && grades[i] <= 80){
                letterGrade[i] = "C+";
            }
            else if (grades[i] >= 71 && grades[i] <= 76){
                letterGrade[i] = "C";
            }
            else if (grades[i] >= 60 && grades[i] <= 70){
                letterGrade[i] = "D";
            }
            else if (grades[i] >= 0 && grades[i] <= 59){
                letterGrade[i] = "F";
            }
            else{
                System.out.println("Invalid Grade.");
            }
        }
    }

    public static int getClassAverage(int[] grades, int numStudents){
        int gradesSum = 0;
        for (int i = 0; i < numStudents; i++){
            gradesSum += grades[i];
        }
        return gradesSum/numStudents;
    }

    public static int getPassCount (int[] grades, int numStudents){
        int passCount = 0;
        for (int i = 0; i < numStudents; i++){
            if (grades[i] >= 60){
                passCount++;
            }
        }
        return passCount;
    }

    public static int getFailCount (int[] grades, int numStudents){
        int failCount = 0;
        for (int i = 0; i < numStudents; i++){
            if (grades[i] < 60){
                failCount++;
            }
        }
        return failCount;
    }

    public static void main (String[]args){
        System.out.println("=========================================================================");
        System.out.println("                        GRADE ANALYSIS SYSTEM                            ");
        System.out.println("=========================================================================");

        int numStudents = 0;

        isValid = false;
        while (!isValid) {
            System.out.print("Enter number of students in the classroom: ");
            try {
                numStudents = sc.nextInt();
                if (numStudents <= 0) {
                    throw new IllegalArgumentException();
                }
                isValid = true;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Number of students must be greater than 0.");
                sc.nextLine();
            }
        }
        sc.nextLine();
        System.out.println();

        String[] names = new String [numStudents];
        int[] grades = new int [numStudents];
        String[] letterGrade = new String [numStudents];

        getNames(names, numStudents);

        System.out.println();

        getFinalGrades(grades, names, numStudents);

        getLetterGrades(letterGrade, grades, numStudents);

        System.out.println();
        System.out.println("=============================CLASS GRADES================================");
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("%-35s %-20s %s\n", "NAME", "SCORE", "LETTER GRADE");
        System.out.println("-------------------------------------------------------------------------");

        for (int i = 0; i < numStudents; i++){
            System.out.printf("%-35s %-20s %s", names[i], grades[i], letterGrade[i]);
            System.out.println();
        }

        System.out.println("=========================================================================");
        System.out.println("\n");

        System.out.println("===========================TOP PERFORMER(S)==============================");
        System.out.println("-------------------------------------------------------------------------");
        System.out.printf("%-45s %s\n", "NAME", "SCORE");
        System.out.println("-------------------------------------------------------------------------");

        int maxScore = grades[0];
        for (int i = 0; i < numStudents; i++){
            if (grades[i] > maxScore) {
                maxScore = grades[i];
            }
        }

        for (int i = 0; i < numStudents; i++){
            if (grades[i] == maxScore){
                System.out.printf("%-45s %d",names[i], maxScore);
                System.out.println();
            }
        }

        System.out.println("=========================================================================");
        System.out.println("\n");

        System.out.println("==============================SUMMARY====================================");

        int classAverage = getClassAverage(grades, numStudents);
        int passCount = getPassCount(grades, numStudents);
        int failCount = getFailCount(grades, numStudents);

        boolean avgBelow70 = classAverage < 70;

        System.out.printf("Class Average: %d\n", classAverage);
        System.out.printf("No. of Students Passed: %d\n", passCount);
        System.out.printf("No. of Students Failed: %d\n", failCount);

        if (avgBelow70){
            System.out.println("Is class average below 70?: Yes");
        }
        else{
            System.out.println("Is class average below 70?: No");
        }
        System.out.println("=========================================================================");
    }
}