import java.util.Scanner;

public class jizhang {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double total = 0;
        int days = 0;

        System.out.println("记账小程序：依次输入每日支出，输入 0 结束");

        while (scanner.hasNextDouble()) {
            double money = scanner.nextDouble();
            if (money == 0) {
                break;
            }
            total += money;
            days++;
        }

        scanner.close();

        if (days == 0) {
            System.out.println("未记录任何支出");
            return;
        }

        double average = total / days;

        System.out.println("记录天数：" + days);
        System.out.printf("支出总额：%.2f%n", total);
        System.out.printf("日均支出：%.2f%n", average);
    }
}