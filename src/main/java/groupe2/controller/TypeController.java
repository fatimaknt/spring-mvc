package groupe2.controller;


import groupe2.entity.Type;
import groupe2.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/type") //le chemin
public class TypeController {

    @Autowired
    private TypeService typeService;

    @GetMapping
    public String getList(Model model) { //pk utuliser model model
        List<Type> types = typeService.findAll();
        model.addAttribute("types", types);
        return "type-list";
    }

    @GetMapping("/new")
    public String form(Model model) {
        model.addAttribute("type", new Type()); //le addAtribute viens d'ou ?
        return "type-form";
    }

    @PostMapping
    public String save(@ModelAttribute Type type) {
        typeService.save(type);
        return "redirect:/type";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        typeService.delete(id);
        return "redirect:/type";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        Type type = typeService.findById(id);
        model.addAttribute("type", type);
        return "type-form";
    }

}
