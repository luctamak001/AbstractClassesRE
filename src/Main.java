import org.school.model.*;
import java.time.LocalDate;
import java.util.List;

import static org.school.model.GradeLevel.*;
import static org.school.model.Status.*;
import static org.school.model.Subject.*;

public class Main {
    public static void main(String[] args) {

        // TODO 0: Make an enum named Subject with values of Math, English, Japanese, Chemistry, and Software Development
        // TODO 0.5: make an enum named GradeLevel with values of Freshmen, Sophomore, Junior, and Senior
        // TODO: 0.75:  replace the int gradeLevel in Student with the enum GradeLevel
        // TODO: 0.99: replace the String subject in Teacher with the enum Subject
        // TODO 1: Create two Students and one Teacher with realistic data.
        Student s1 = new Student("Jim", "Smith", Junior);
        Student s2 = new Student("Lay", "kim", Senior);
        Teacher t1 = new Teacher("Rachel", "lens", Chemistry);

        // TODO 2: Give each a ContactInfo record, then print it.
        ContactInfo contact1 = new ContactInfo("jsmith@gmail.com", "123-456-7890");
        ContactInfo contact2 = new ContactInfo("lkim@gmail.com", "123-637-0830");
        ContactInfo contact3 = new ContactInfo("rlens@gmail.com", "210-302-9180");

        System.out.println("Contact 1: " + contact1);
        System.out.println("Contact 2: " + contact2);
        System.out.println("Contact 3: " + contact3);
        // TODO 3: Create Enrollments for all persons using Status.ACTIVE and today's date.
        // Print each enrollment summary.
        Enrollment enrollment1 = new Enrollment(s1, ACTIVE, "10/31/2025");
        Enrollment enrollment2 = new Enrollment(s2, INACTIVE, "6/17/2023");
        Enrollment enrollment3 = new Enrollment(t1, ACTIVE, "20/2/2016");

        System.out.println("first name: " + enrollment1);

    }
}