package com.example.Product.Controller;

import com.example.Product.Dto.ProductDto;
import com.example.Product.Entity.Product;
import com.example.Product.Exception.NoSuchProductExistsException;
import com.example.Product.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

//    @ExceptionHandler(value = NoSuchProductExistsException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//public ErrorResponse handleNoSuchProductExistException(NoSuchProductExistsException ex){
//        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage())
//
//}

    @ExceptionHandler(NoSuchProductExistsException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNoSuchProductExistsException(NoSuchProductExistsException ex) {

        Map<String, String> response = new HashMap<>();

        response.put("error", ex.getMessage());

        return response;
    }
    }

