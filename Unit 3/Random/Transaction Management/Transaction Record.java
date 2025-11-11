package com.example.bank;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TransactionRecord")
public class TransactionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "from_account")
    private int fromAccount;
    @Column(name = "to_account")
    private int toAccount;
    @Column(name = "amount")
    private double amount;
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;

    public TransactionRecord() {}
    public TransactionRecord(int fromAccount, int toAccount, double amount, Date date) {
        this.fromAccount = fromAccount; this.toAccount = toAccount;
        this.amount = amount; this.date = date;
    }
}
