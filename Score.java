import java.util.Scanner;

public class Score {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("กรุณาป้อนคะแนนของคุณ (0 - 100): ");

        if (scanner.hasNextDouble()) {

            double score = scanner.nextDouble();

            boolean isValidScore = (score >= 0 && score <= 100);
            boolean isPassed = (score >= 50);

            System.out.println("-------------------------");

            if (!isValidScore) { 
                System.out.println("ข้อผิดพลาด: ป้อนคะแนนไม่ถูกต้อง! กรุณาป้อนตัวเลขระหว่าง 0 ถึง 100 เท่านั้น");
            } else if (isPassed) { 
                System.out.println("สถานะ: ผ่านเกณฑ์ (คุณได้ " + score + " คะแนน)");
            } else { 
                System.out.println("สถานะ: ไม่ผ่านเกณฑ์ (คุณได้ " + score + " คะแนน)");
            }

        } else {
            String invalidInput = scanner.next(); 
            
            System.out.println("-------------------------");
            System.out.println("ข้อผิดพลาด: คุณป้อนคำว่า '" + invalidInput + "' ซึ่งไม่ใช่ตัวเลข!");
            System.out.println("กรุณารันโปรแกรมใหม่ และป้อนเป็นตัวเลขเท่านั้นครับ");
        }

        scanner.close();
    }
}