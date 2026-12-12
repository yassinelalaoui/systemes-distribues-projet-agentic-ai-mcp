package ma.glsid.ebank.bank.service;

import ma.glsid.ebank.bank.client.Customer;
import ma.glsid.ebank.bank.client.CustomerRestClient;
import ma.glsid.ebank.bank.domain.BankAccount;
import ma.glsid.ebank.bank.repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BankAccountService {
    private final BankAccountRepository repository;
    private final CustomerRestClient customers;

    public BankAccountService(BankAccountRepository repository, CustomerRestClient customers) {
        this.repository = repository;
        this.customers = customers;
    }

    public List<BankAccount> findAll() { return repository.findAll(); }

    public BankAccount findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new BankAccountNotFoundException(id));
    }

    public List<BankAccount> findByCustomerId(Long customerId) {
        customers.findCustomerById(customerId);
        return repository.findByCustomerId(customerId);
    }

    public BankAccount save(BankAccount account) {
        customers.findCustomerById(account.getCustomerId());
        account.setId(null);
        return repository.save(account);
    }
}
