package com.canonnew.model;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ExpensesListTech {

    @SerializedName("ExpensesList")
    @Expose
    private List<ExpensesList> expensesList = null;

    public List<ExpensesList> getExpensesList() {
        return expensesList;
    }

    public void setExpensesList(List<ExpensesList> expensesList) {
        this.expensesList = expensesList;
    }


    public class ExpensesList {

        @SerializedName("AdvExpId")
        @Expose
        private String advExpId;
        @SerializedName("AdvanceExpenses")
        @Expose
        private String advanceExpenses;

        public String getAdvExpId() {
            return advExpId;
        }

        public void setAdvExpId(String advExpId) {
            this.advExpId = advExpId;
        }

        public String getAdvanceExpenses() {
            return advanceExpenses;
        }

        public void setAdvanceExpenses(String advanceExpenses) {
            this.advanceExpenses = advanceExpenses;
        }

    }

}