package com.example.Product.Service;


import com.example.Product.Dto.ProductDto;
import com.example.Product.Entity.Product;
import com.example.Product.Exception.NoSuchProductExistsException;
import com.example.Product.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepo repo;

//    post
    public Product add(ProductDto productDto){
        Product p = new Product();
        p.setName(productDto.getName());
        p.setPrice(productDto.getPrice());
        return repo.save(p);
    }

//    getAll
    public List<Product> getAll(){
        return repo.findAll();
    }

//    getId
    public Product getId(int id){
        return repo.findById(id).orElseThrow(
                () -> new NoSuchProductExistsException("no product present with id : "+id));
    }

//    delete
    public String delete(int id){
        Product exist = repo.findById(id).orElse(null);
        if(exist != null){
            repo.deleteById(id);
            return "data is deleted successfully ";
        }
        return "user is not found for delete api";
    }

//    put
    public String put(int id , ProductDto productDto){
        Product exist = repo.findById(id).orElse(null);
        if(exist == null){
            throw new NoSuchProductExistsException("no such product exist in put method");
        }else{
            exist.setName(productDto.getName());
            exist.setPrice(productDto.getPrice());
            repo.save(exist);
            return "data is put ";
        }
    }

//    patch
    public String patch(int id , ProductDto productDto){
        Product exist = repo.findById(id).orElse(null);
        if(exist == null){
           throw new NoSuchProductExistsException("nor such product exist in patch method");
        }else{
            if(productDto.getName() != null){
                exist.setName(productDto.getName());
            }
            if(productDto.getPrice() != 0){
                exist.setPrice(productDto.getPrice());
            }
            repo.save(exist);
            return "data is patched";
        }
    }

}
