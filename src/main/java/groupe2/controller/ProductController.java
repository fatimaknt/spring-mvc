package groupe2.controller;


import groupe2.entity.Product;
import groupe2.entity.Type;
import groupe2.service.ProductService;
import groupe2.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    //pour gerer les type il faut imperativemet appele son services
    @Autowired
    private TypeService  typeService;


    @GetMapping
    public String  getList(Model model){
        List<Product> list =  productService.findAll();
        model.addAttribute("products",list);
        return "product";
    }

    @GetMapping("/new")
    public String form(Model model){
        // Ajouter la liste des types pour le select
        List<Type> types = typeService.findAll();
        model.addAttribute("types", types);
        model.addAttribute("product", new Product());
        return "form-product";

    }

    @PostMapping
    public String save(@ModelAttribute Product product){
        productService.save(product);
        return "redirect:/product";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id){
        productService.delete(id);
        return "redirect:/product";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model){
        Product product = productService.findById(id);
        List<Type> types = typeService.findAll();
        model.addAttribute("product",product);
        model.addAttribute("types", types);
        return "form-product";
    }


}
