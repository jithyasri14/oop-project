public class Student {
    String name;
    int roll;
    int numSubjects;
    String[] subjectNames;
    int[] marks;
    int[] credits;
    char[] grades;
    int totalMarks = 0;
    boolean pass = true;
    double percentage, sgpa, cgpa;

    public Student(String name, int roll, String[] subjectNames, int[] marks, int[] credits) {
        this.name = name;
        this.roll = roll;
        this.subjectNames = subjectNames;
        this.marks = marks;
        this.credits = credits;
        this.numSubjects = subjectNames.length;
        grades = new char[numSubjects];

        calculateResults();
    }

    char calculateGrade(int mark) {
        if (mark >= 90) return 'A';
        else if (mark >= 75) return 'B';
        else if (mark >= 60) return 'C';
        else if (mark >= 50) return 'D';
        return 'F';
    }

    int gradePoint(char grade) {
        switch (grade) {
            case 'A': return 10;
            case 'B': return 8;
            case 'C': return 6;
            case 'D': return 5;
            default: return 0;
        }
    }

    void calculateResults() {
        int totalCredits = 0;
        int totalGradePoints = 0;

        for (int i = 0; i < numSubjects; i++) {
            totalMarks += marks[i];
            grades[i] = calculateGrade(marks[i]);

            int gp = gradePoint(grades[i]);
            totalCredits += credits[i];
            totalGradePoints += gp * credits[i];

            if (grades[i] == 'F') pass = false;
        }

        percentage = (double) totalMarks / numSubjects;
        sgpa = (double) totalGradePoints / totalCredits;
        cgpa = sgpa;
    }
}
