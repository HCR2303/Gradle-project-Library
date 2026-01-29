package com.paquete;

import java.util.List;

//Oblicación para métodos comunes para Bases de datos
public interface CRUDMethods<T> {
    T save(T elemento);
    T getByID(int id);
    T update(T elemento);
    boolean delete(T elemento);
    List<T> getList(Class<T> type);

}
