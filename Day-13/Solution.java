public class Solution {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.displayName();
    }
}

class Student {
    static String collegeName = "ABC College";
    String studentName = "Saurabh";

    static void study() {
        System.out.println("Student are Studying");
    }

    static void attendClass() {
        System.out.println("Students are attending class");
    }

    void displayName() {
        System.out.println(studentName);
    }

    void submitAssignment() {
        System.out.println("Students has submitting the asssignment");
    }
}
