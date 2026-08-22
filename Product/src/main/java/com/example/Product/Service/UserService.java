package com.example.Product.Service;


import com.example.Product.Dto.UserDto;
import com.example.Product.Entity.User;
import com.example.Product.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

//    add

    public User addUser(UserDto userDto){
        User u1 = new User();
        u1.setName(userDto.getName());
        u1.setEmail(userDto.getEmail());
       return repo.save(u1);

    }

//    get

    public List<User> getAllUser(){
        return repo.findAll();
    }

//    get by id

    public User getUserId(int id){
        return repo.findById(id).orElse(null);
    }

//    delete

    public String deleteUser(int id){
        User exist = repo.findById(id).orElse(null);
        if(exist != null){
            repo.deleteById(id);
            return "data is deleted of user";
        }else{
            return "user is not found";
        }
    }

//    put

    public String putUser(UserDto userDto , int id){
        User exist = repo.findById(id).orElse(null);
        if(exist != null){
            exist.setName(userDto.getName());
            exist.setEmail(userDto.getName());
            repo.save(exist);
            return "put method is run in user";
        }
        else{
            return "user is nit found of put method";
        }
    }

//    patch

    public String patchUser(UserDto userDto , int id){
        User exist = repo.findById(id).orElse(null);
        if(exist != null){
            if(userDto.getName() != null){
                exist.setName(userDto.getName());
            }
            if(userDto.getEmail() != null) {
                exist.setEmail(userDto.getEmail());
            }
            repo.save(exist);
            return "data is patched of user";
        }
        return "method is not found of user in patch";
    }
}
