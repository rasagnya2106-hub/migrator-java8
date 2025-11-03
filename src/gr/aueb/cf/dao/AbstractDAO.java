package gr.aueb.cf.dao;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractDAO<T> implements IGenericDAO<T> {

    private final Map<Long, T> storage = new HashMap<>();

    private Class<T> persistentClass;

    public AbstractDAO(Class<T> persistentClass) {
        this.persistentClass = persistentClass;
    }

    abstract T findById(Long id);

    abstract void save(T entity);

    abstract void update(T entity);

    abstract void delete(Long id);

    abstract class AbstractDAO {

        // Constructor for AbstractDAO
        public AbstractDAO() {
            // No operations performed in the constructor
        }
    }

    public @Override void delete(Long id) {
        storage.remove(id);
    }

    public T get(Long id) {
        return storage.get(id);
    }

    public Map<Long, T> getAll() {
        // This method overrides a method from a superclass or interface
        return new HashMap<>(storage);
    }

    public class YourClassName<T> {
        
        private Class<T> persistentClass;

        public Class<T> getPersistentClass() {
            return persistentClass;
        }
    }

    public T insert(Long id, T t) {
        storage.put(id, t);
        return t;
    }

    public <T> void setPersistentClass(Class<T> persistentClass) {
        this.persistentClass = persistentClass;
    }

    private Class<T> persistentClass;

    public <T> T update(Long id, T t) {
        return storage.replace(id, t);
    }
}