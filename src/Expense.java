import java.math.BigDecimal;

public class Expense {
   private String category;
   private  BigDecimal amount;



    public Expense(String category, BigDecimal amount){
       this.category = category;
       this.amount = amount;

   }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}


