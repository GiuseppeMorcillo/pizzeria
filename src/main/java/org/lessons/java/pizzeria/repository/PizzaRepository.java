package org.lessons.java.pizzeria.repository;

import java.util.List;

import org.lessons.java.pizzeria.Model.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaRepository extends JpaRepository<Pizza, Integer>{
    public List<Pizza> findByNomeContaining(String nome);
}