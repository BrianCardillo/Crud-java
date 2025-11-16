package com.ies9021.snr.service;

import com.ies9021.snr.model.Dictionary;
import java.util.List;

public interface IDictionaryDAO {
    
    // CREATE
    boolean add(Dictionary d);

    // READ
    List<Dictionary> listar();
    List<Dictionary> listarLast();

    // UPDATE
    boolean update(Dictionary d);

    // DELETE
    boolean delete(int id);

    // VALIDATION
    boolean existePalabra(String word);
}
