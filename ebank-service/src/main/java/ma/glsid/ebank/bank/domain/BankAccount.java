package ma.glsid.ebank.bank.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class BankAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal balance;
    @Enumerated(EnumType.STRING)
    private AccountType type;
    private String currency;
    private Long customerId;

    protected BankAccount() { }

    public BankAccount(Long id, BigDecimal balance, AccountType type, String currency, Long customerId) {
        this.id = id;
        this.balance = balance;
        this.type = type;
        this.currency = currency;
        this.customerId = customerId;
    }

    public Long getId() { return id; }
    public BigDecimal getBalance() { return balance; }
    public AccountType getType() { return type; }
    public String getCurrency() { return currency; }
    public Long getCustomerId() { return customerId; }
    public void setId(Long id) { this.id = id; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public void setType(AccountType type) { this.type = type; }
    public void setCurrency(String currency) { this.currency = currency; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
}
