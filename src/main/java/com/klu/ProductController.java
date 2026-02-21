package com.klu;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.exception.ProductNotFoundException;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepo repo;

    // ---------------- EXISTING ----------------

    @GetMapping("/category/{category}")
    public List<Product> displaybycategory(@PathVariable String category){
        return repo.findByCategory(category);
    }

    @GetMapping("/category/{category}/price/{price}")
    public List<Product> displaybycategoryprice(@PathVariable String category,
                                                @PathVariable double price){
        return repo.findByCategoryAndPriceGreaterThan(category, price);
    }

    @GetMapping("/filter")
    public List<Product> priceminmax(@RequestParam long min,
                                     @RequestParam long max){
        return repo.findByPriceBetween(min, max);
    }

    // ---------------- NEW OPERATIONS ----------------

    // OR
    @GetMapping("/or")
    public List<Product> byCategoryOrName(@RequestParam String category,
                                          @RequestParam String name){
        return repo.findByCategoryOrName(category, name);
    }

    // LIKE
    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword){
        return repo.findByNameLike("%" + keyword + "%");
    }

    // GREATER THAN
    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price){
        return repo.findByPriceGreaterThan(price);
    }

    // COUNT
    @GetMapping("/count/{category}")
    public long count(@PathVariable String category){
        return repo.countByCategory(category);
    }

    // EXISTS
    @GetMapping("/exists/{name}")
    public boolean exists(@PathVariable String name){
        return repo.existsByName(name);
    }

    // DELETE BY NAME
    @DeleteMapping("/delete/{name}")
    public String delete(@PathVariable String name){
        repo.deleteByName(name);
        return "Product deleted successfully";
    }

    // JPQL SORT
    @GetMapping("/sorted")
    public List<Product> sorted(){
        return repo.sortByPrice();
        
    }
  //Add the following code to the existing program.

    @GetMapping("/name/{name}")
    public Product byName(@PathVariable String name) {
        return repo.findByName(name)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product with name '" + name + "' not found"));
    }
}
