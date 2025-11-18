package com.example.amazonclone.Controller;

import com.example.amazonclone.ApiResponse.ApiResponse;
import com.example.amazonclone.Model.Category;
import com.example.amazonclone.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?>getCategories(){
        return ResponseEntity.ok().body(categoryService.getCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }
        categoryService.addCategory(category);
        return ResponseEntity.ok().body(new ApiResponse("category added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateCategory(@PathVariable String id,@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }

        boolean found = categoryService.updateCategory(id, category);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("category not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("category updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteCategory(@PathVariable String id){

        boolean found = categoryService.deleteCategory(id);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("category not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("category deleted successfully"));
    }
}
