package com.example.Product.Controller;

import com.example.Product.Dto.ProductDto;
import com.example.Product.Entity.Product;
import com.example.Product.Exception.NoSuchProductExistsException;
import com.example.Product.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;

//    post mapping
    @PostMapping
    public Product add(@RequestBody ProductDto productDto){
        return productService.add(productDto);
    }

//    get mapping
    @GetMapping
    public List<Product> getAll(){
        return productService.getAll();
    }

//    get mapping
    @GetMapping("/{id}")
    public Product getId(@PathVariable int id){
        return productService.getId(id);
    }

//    delete mapping
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        return productService.delete(id);
    }

//    put mapping
    @PutMapping("/{id}")
    public  String put(@RequestBody ProductDto productDto, @PathVariable int id){
        return productService.put(id , productDto);
    }

//    patch
    @PatchMapping("/{id}")
    public  String patch(@RequestBody ProductDto productDto , @PathVariable int id){
        return productService.patch(id , productDto);
    }

//    paging
    @GetMapping
        public Page<Product> getAllProduct(
                @RequestParam(defaultValue = "0") int page,
                @RequestParam(defaultValue = "5") int size,
                @RequestParam(defaultValue = "id") String sortBy,
                @RequestParam(defaultValue = "true") boolean ascending){

        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page , size , sort);
        return productService.findAll(pageable);
    }

}
