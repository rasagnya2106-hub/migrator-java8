package gr.aueb.cf.dao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

public interface IAccountDAO extends IGenericDAO<Account> {
}

public interface IGenericDAO<T> {
    void save(T entity);
    
    void update(T entity);
    
    void delete(T entity);
    
    T findById(ID id);
    
    List<T> findAll();
}

public class Account {
    // Fields and methods defining properties and behaviors of an account
}

public class AccountDAOImpl extends AbstractDAO<Account> implements IAccountDAO {
    
    AccountDAOImpl() {
        super(Account.class);
    }
    
    public void createAccount(Account account) {
        // Logic to save the account to the data source
    }
    
    public Account readAccount(int accountId) {
        // Logic to retrieve the account from the data source using accountId
        return account;
    }
    
    public void updateAccount(Account account) {
        // Logic to update the account in the data source
    }
    
    public void deleteAccount(int accountId) {
        // Logic to delete the account from the data source using accountId
    }
}