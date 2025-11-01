
import java.util.Scanner;
public class StudentResult {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks five subjects:");
        System.out.print("Subject 1: ");
        double Sub1 = sc.nextDouble();
        System.out.print("Subject 2: ");
        double Sub2 = sc.nextDouble();
        System.out.print("Subject 3: ");
        double Sub3 = sc.nextDouble();
        System.out.print("Subject 4: ");
        double Sub4 = sc.nextDouble();
        System.out.print("Subject 5: ");
        double Sub5 = sc.nextDouble();

        if (Sub1<40||Sub2<40||Sub3<40||Sub4<40||Sub5<40) {
            System.out.println("Grade: Fail");
        } else {
            double avg = (Sub1 + Sub2 + Sub3 + Sub4 + Sub5) / 5;
            if (avg >= 90) {
                System.out.println("Grade: A+");
            } else {
                if (avg >= 75) {
                    System.out.println("Pass with Grade: A");
                } else {
                    if (avg >= 60) {
                        System.out.println("Pass with Grade: B");
                    } else {
                        if (avg >= 40) {
                            System.out.println("Pass with Grade: C");
                        } else {
                            System.out.println("Grade: Fail");
                        }
                    }
                }
            }

            System.out.println("Student got "+avg+"% marks");
        }
    }
}
