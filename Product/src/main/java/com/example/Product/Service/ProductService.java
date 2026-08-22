package com.example.Product.Service;


import com.example.Product.Dto.ProductDto;
import com.example.Product.Entity.Product;
import com.example.Product.Exception.NoSuchProductExistsException;
import com.example.Product.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
        return repo.findById(id).orElse(null);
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
        if(exist != null){
            exist.setName(productDto.getName());
            exist.setPrice(productDto.getPrice());
            repo.save(exist);
            return "data is put ";
        }else{
            return "user is not found in put method";
        }

    }

//    patch
    public String patch(int id , ProductDto productDto){
        Product exist = repo.findById(id).orElse(null);
        if(exist != null){
            if(productDto.getName() != null){
                exist.setName(productDto.getName());
            }
            if(productDto.getPrice() != 0){
                exist.setPrice(productDto.getPrice());
            }
            repo.save(exist);
            return "data is patched";
        }
        return "user is not found in patch method";
    }

//    paging

    public Page<Product> findAll(Pageable pageable){
        return repo.findAll(pageable);
    }

}
