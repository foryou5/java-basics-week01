import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLOutput;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseService service = new ExpenseService();
        Scanner sc = new Scanner(System.in);
        System.out.println("输入「分类 金额」，每行一笔，输入 0 结束");

        while (sc.hasNext()){
            String category = sc.next();
            if(category.equals("0")){
                break;
            }
            if(!sc.hasNext()){
                break;
            }
            BigDecimal amoumt = sc.nextBigDecimal();
            service.add(new Expense(category,amoumt));
        }
        sc.close();
        if(service.count()==0){
            System.out.println("未记录任何输出");
            return;
        }
        System.out.println("记录笔数:" + service.count());
        System.out.println("支出总额" + service.total().setScale(2,RoundingMode.HALF_UP));
        System.out.println("分类明细：");

        for (Map.Entry<String, BigDecimal> entry : service.totalByCategory().entrySet()) {
            System.out.println("  " + entry.getKey() + "："
                    + entry.getValue().setScale(2, RoundingMode.HALF_UP));
        }
    }

}
