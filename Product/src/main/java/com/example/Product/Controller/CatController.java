package com.example.Product.Controller;


import com.example.Product.Dto.CatDto;
import com.example.Product.Entity.Category;
import com.example.Product.Service.CatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ca")
public class CatController {

    @Autowired
    private CatService catService;


    @PostMapping
    public Category addCat(@RequestBody CatDto catDto){
        return catService.addCat(catDto);
    }

    @GetMapping
    public List<Category> getAllCat(){
        return catService.getCatAll();
    }

    @GetMapping("/{id}")
    public Category getCatId(@PathVariable  int id){
        return catService.getCatId(id);
    }

    @DeleteMapping("/{id}")
    public String deleteCat(@PathVariable int id){
        return catService.deleteCat(id);
    }

    @PatchMapping("/{id}")
    public String putCat(@PathVariable int id , @RequestBody CatDto catDto){
        return catService.putCat(catDto , id);
    }

    @PutMapping("/{id}")
    public String patchCat(@PathVariable int id , @RequestBody CatDto catDto){
        return catService.patchCat(catDto , id);
    }
}
