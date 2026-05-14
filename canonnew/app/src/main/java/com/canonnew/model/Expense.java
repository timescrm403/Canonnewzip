package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Expense {

    @SerializedName("Ledgers")
    @Expose
    private List<Ledger> ledgers = null;
    @SerializedName("UnderLedgers")
    @Expose
    private List<UnderLedger> underLedgers = null;

    public List<Ledger> getLedgers() {
        return ledgers;
    }

    public void setLedgers(List<Ledger> ledgers) {
        this.ledgers = ledgers;
    }

    public List<UnderLedger> getUnderLedgers() {
        return underLedgers;
    }

    public void setUnderLedgers(List<UnderLedger> underLedgers) {
        this.underLedgers = underLedgers;
    }

    public class Ledger {

        @SerializedName("LedgerId")
        @Expose
        private String ledgerId;
        @SerializedName("LedgerName")
        @Expose
        private String ledgerName;
        @SerializedName("OpeningBalance")
        @Expose
        private String openingBalance;
        @SerializedName("OpeningDate")
        @Expose
        private String openingDate;
        @SerializedName("Updated")
        @Expose
        private String updated;
        @SerializedName("AccountType")
        @Expose
        private String accountType;

        public String getLedgerId() {
            return ledgerId;
        }

        public void setLedgerId(String ledgerId) {
            this.ledgerId = ledgerId;
        }

        public String getLedgerName() {
            return ledgerName;
        }

        public void setLedgerName(String ledgerName) {
            this.ledgerName = ledgerName;
        }

        public String getOpeningBalance() {
            return openingBalance;
        }

        public void setOpeningBalance(String openingBalance) {
            this.openingBalance = openingBalance;
        }

        public String getOpeningDate() {
            return openingDate;
        }

        public void setOpeningDate(String openingDate) {
            this.openingDate = openingDate;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

        public String getAccountType() {
            return accountType;
        }

        public void setAccountType(String accountType) {
            this.accountType = accountType;
        }

    }

    public class UnderLedger {

        @SerializedName("UnderLedgerId")
        @Expose
        private String underLedgerId;
        @SerializedName("UnderLedger")
        @Expose
        private String underLedger;

        public String getUnderLedgerId() {
            return underLedgerId;
        }

        public void setUnderLedgerId(String underLedgerId) {
            this.underLedgerId = underLedgerId;
        }

        public String getUnderLedger() {
            return underLedger;
        }

        public void setUnderLedger(String underLedger) {
            this.underLedger = underLedger;
        }

    }

}
