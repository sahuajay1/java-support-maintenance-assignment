import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Prevent NullPointerException when accounts is null
        if (accounts == null) {
            return new ArrayList<>();
        }

        // FIX: Initialize result list properly
        List<LoanAccount> result = new ArrayList<>();

        for (LoanAccount account : accounts) {

            // FIX: dueDate can be null for restructured accounts
            if (account.getDueDate() != null &&
                    account.getDueDate().before(new Date())) {

                // FIX: Only overdue accounts with positive balance should be added
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }
}