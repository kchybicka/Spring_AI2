package org.example.lab9.controller;

import org.example.lab9.model.Person;
import org.example.lab9.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping("")
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "list";
    }

    @GetMapping("person/{id}")
    public String getPerson(@PathVariable int id, Model model) {
        Person person = personService.getPerson(id);
        if (person != null) {
            model.addAttribute("person", person);
            model.addAttribute("id", id);
            return "person-detail";
        }
        return "redirect:/";
    }

    @GetMapping("add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    @PostMapping("add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/";
    }
}