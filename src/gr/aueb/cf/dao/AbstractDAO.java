package gr.aueb.cf.dao;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractDAO<T> implements IGenericDAO<T> {

    private final Map<Long, T> storage = new HashMap<>();

    private Class<T> persistentClass;

    public AbstractDAO(Class<T> persistentClass) {
        this.persistentClass = persistentClass;
    }

    public abstract void save(T entity);

    public abstract T getById(Long id);

    public abstract void update(T entity);

    public abstract void delete(Long id);

    public abstract List<T> getAll();

    abstract class AbstractDAO {

        public AbstractDAO() {
        }
    }

    public class YourClassName extends AbstractDAO {

        @Override
        public void delete(Long id) {
            if (!storage.containsKey(id)) {
                System.out.println("Item with id " + id + " does not exist.");
            } else {
                storage.remove(id);
            }
        }
    }

    @Override
    public T get(Long id) {
        return storage.get(id);
    }

    @Override
    public Map<Long, T> getAll() {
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

    public <T> T update(Long id, T t) {
        return storage.replace(id, t);
    }
}