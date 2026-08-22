package com.example.Product.Service;

import com.example.Product.Dto.CatDto;
import com.example.Product.Entity.Category;
import com.example.Product.Repository.CatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatService {

    @Autowired
    private CatRepository repo;

//    post

    public Category addCat(CatDto catDto ){
        Category c1 = new Category();
        c1.setType(catDto.getType());
        c1.setCat(catDto.getCat());
      return repo.save(c1);
    }

//    get

    public List<Category> getCatAll(){
        return repo.findAll();
    }

//    get by id

    public  Category getCatId(int id){
        return repo.findById(id).orElse(null);
    }

//    delete
    public String deleteCat(int id){
        Category exist = repo.findById(id).orElse(null);
        if(exist != null){
            repo.deleteById(id);
            return "data is deleted of category";
        }
        return "user is not found";
    }

//    put
    public String putCat(CatDto catDto , int id){
        Category exist = repo.findById(id).orElse(null);
        if(exist != null){
            exist.setType(catDto.getType());
            exist.setCat(catDto.getCat());
            repo.save(exist);
            return "put is done of category";
        }
        return "category is not found  of put method";
    }

//patch
    public String patchCat(CatDto catDto , int id){
        Category exist = repo.findById(id).orElse(null);
        if(exist != null){
            if(catDto.getType() != null) {
                exist.setType(catDto.getType());
            }
            if(catDto.getCat() != null) {
                exist.setCat(catDto.getCat());
            }
            repo.save(exist);

            return "patch is done of category";
        }
        return "category is not found  of patch method";
    }

//    get mapping


}
