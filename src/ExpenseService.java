import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExpenseService {
    private final List<Expense> expenses = new ArrayList<Expense>();

    public void add(Expense expense){
        expenses.add(expense);
    }

    public int count(){
        return expenses.size();

    }

    public BigDecimal total(){
        BigDecimal sum = BigDecimal.ZERO;
        for(Expense e:expenses){
            sum = sum.add(e.getAmount());
        }
        return sum;
    }

    public Map<String,BigDecimal> totalByCategory(){
        Map<String,BigDecimal> result  = new HashMap<>() ;
        for (Expense e: expenses){
            String category = e.getCategory();
            BigDecimal old = result.get(category);
            if (old == null){
                result.put(category,e.getAmount());

            }else {
                result.put(category,old.add(e.getAmount()));

            }
        }
        return result ;
    }
}
