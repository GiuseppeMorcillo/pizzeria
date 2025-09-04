package org.lessons.java.pizzeria.Controller;

import java.util.List;

import org.lessons.java.pizzeria.Model.Pizza;
import org.lessons.java.pizzeria.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/pizze")
public class PizzaController {
    @Autowired
    private PizzaRepository repository;

    @GetMapping
    public String index(Model model) {
        List<Pizza> pizze = repository.findAll(); // Fa una select
        model.addAttribute("pizze", pizze);
        return "pizze/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") Integer id, Model model) {
        Pizza pizza = repository.findById(id).get();
        model.addAttribute("pizza", pizza);
        return "pizze/show";
    }

    @GetMapping("/searchbyNome")
    public String searchbyNome(@RequestParam(name = "nome") String nome, Model model) {
        List<Pizza> pizze = repository.findByNomeContaining(nome);
        model.addAttribute("pizze", pizze);
        return "pizze/index";
    }

    // CREATE (form di creazione)
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("pizza", new Pizza());
        return "pizze/create";
    }

    // STORE (salva nuova pizza)
    @PostMapping("/create")
    public String store(@Valid @ModelAttribute("pizza") Pizza formPizza,
            BindingResult bidingResult, Model model) {
        if (bidingResult.hasErrors()) {
            return "pizze/create";
        } else {
            repository.save(formPizza);
        }
        return "redirect:/pizze";
    }

    // Edit (form di creazione)
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("pizza", repository.findById(id).get());
        return "pizze/edit";
    }
    // Update
    @PostMapping("/edit/{id}")
    public String update(@PathVariable Integer id,
            @Valid @ModelAttribute("pizza") Pizza formPizza,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "pizze/edit";
        }

        // Carico l'entità gestita dal DB
        Pizza pizzaEsistente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pizza non trovata"));

        // Aggiorno solo i campi che voglio modificare
        pizzaEsistente.setNome(formPizza.getNome());
        pizzaEsistente.setDescrizione(formPizza.getDescrizione());
        pizzaEsistente.setFotoUrl(formPizza.getFotoUrl());
        pizzaEsistente.setPrezzo(formPizza.getPrezzo());

        repository.save(pizzaEsistente); // ora farà UPDATE

        return "redirect:/pizze";
    }
    @PostMapping("delete/{id}")
    public String delete(@PathVariable Integer id){
        repository.deleteById(id);
        return "redirect:/pizze";
    }
}
