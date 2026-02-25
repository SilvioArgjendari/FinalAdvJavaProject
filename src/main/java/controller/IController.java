package controller;

import java.util.List;

public interface IController<T> {

    List<T> index();

    T show(Object key);

    void store(T entity);

    void update(T entity);

    void destroy(T entity);
}
