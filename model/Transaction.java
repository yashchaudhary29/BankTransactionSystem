package model;

import java.math.BigDecimal;
import java.security.Timestamp;

public class Transaction {
    public String from_acc, to_acc, type;
    public BigDecimal amount;
    public Timestamp txn_date;
}
