import java.util.Scanner;

public class Xuatsac1 {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Vui long nhap can nang: ");
        float weight = Float.parseFloat(scanner.nextLine());
        System.out.println("Vui long nhap chieu cao: ");
        float height = Float.parseFloat(scanner.nextLine());

       double bmi = weight / Math.pow(height, 2);
       System.out.printf("BMI: %.2f",bmi);
   }
}
