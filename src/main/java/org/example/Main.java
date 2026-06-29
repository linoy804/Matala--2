package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        }

    public static List<String> studentsInDepartment(List<Student> students, String departmentName) {

        return students.stream()
                // 1 מסנן רק מי שלומד במחלקה המבוקשת
                .filter(student -> student.getCourses().stream()
                        .anyMatch(course -> course.getDepartment().getName().equals(departmentName)))

                //  לוקחיפ את השם
                .map(Student::getName)

                // זורקים שמות כפולים
                .distinct()

                //  מסדרים לפי א'-ב'
                .sorted()

                //  מכניסים הכל לתוך רשימה ומחזירים
                .collect(Collectors.toList());
    }

    public static String topStudentByCredits(List<Student> students) {
        // בדיקה מקרי קיצון: אם הרשימה ריקהנחזיר null
        if (students == null || students.isEmpty()) {
            return null;
        }

        return students.stream()
                // 1. מיון הסטודנטים מהסכום הגבוה ביותר לנמוך ביותר
                .sorted((student1, student2) -> {
                    int sum1 = student1.getCourses().stream().mapToInt(Course::getCredits).sum();
                    int sum2 = student2.getCourses().stream().mapToInt(Course::getCredits).sum();
                    return Integer.compare(sum2, sum1); // סדר יורד (הגבוה ראשון)
                })
                // 2. תפיסת הסטודנט הראשון בתור הממוין
                .findFirst()
                // 3. שליפת האובייקט שלו
                .get()
                // 4. החזרת השם שלו
                .getName();
    }

    public static Map<String, List<String>> courseTitlesByDepartmentFromYear(List<Student> students, int fromYear) {

        //  1: נאסוף את כל הקורסים הרלוונטיים מכל הסטודנטים לרשימה אחת פשוטה
        List<Course> validCourses = students.stream()
                .flatMap(student -> student.getCourses().stream())
                .filter(course -> course.getYear() >= fromYear)    // מסננים לפי השנה
                .distinct()                                        // זורקים כפילויות של קורסים זהים
                .collect(Collectors.toList());                     // שומרים ברשימה זמנית

        //  2: עכשיו כשיש לנו רשימת קורסים נקייה, נחלק אותם לפי שם המחלקה
        return validCourses.stream()
                .collect(Collectors.groupingBy(
                        course -> course.getDepartment().getName(), // המפתח: שם המחלקה
                        Collectors.mapping(Course::getTitle, Collectors.toList()) // הערך: רשימת שמות הקורסים
                ));
    }
    }
