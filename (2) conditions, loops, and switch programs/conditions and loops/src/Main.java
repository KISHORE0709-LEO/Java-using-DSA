import java.util.Scanner;
public class Main{
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("Enter your salary = ");
    int salary = in.nextInt();
    if (salary > 20000){
      salary = salary + 2000;
    } else if (salary > 10000) {
      salary = salary + 1000;
    }else {
      salary = salary + 500;
    }
    System.out.println("Salary = " + salary);
  }
}