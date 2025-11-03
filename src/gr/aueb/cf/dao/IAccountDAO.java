package gr.aueb.cf.dao;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

public interface IAccountDAO extends IGenericDAO<Account> {
}

public interface IGenericDAO<T> {
    void create(T entity);
    
    T read(int id);
    
    void update(T entity);
    
    void delete(int id);
}

public class Account {
}

public class AccountDAO implements IAccountDAO {
    public void create(Account entity) {
    }
    
    public Account read(int id) {
        return null;
    }
    
    public void update(Account entity) {
    }
    
    public void delete(int id) {
    }
}