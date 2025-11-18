package com.example.amazonclone.Controller;

import com.example.amazonclone.ApiResponse.ApiResponse;
import com.example.amazonclone.Model.Category;
import com.example.amazonclone.Model.Product;
import com.example.amazonclone.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.ok().body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addProduct(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }
        boolean found = productService.addProduct(product);
        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("category not found, category needed to add the product"));
        }
        return ResponseEntity.ok().body(new ApiResponse("product added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateProduct(@PathVariable String id,@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }

        Integer update = productService.updateProduct(id,product);

        if(update == 1){
            return ResponseEntity.badRequest().body(new ApiResponse("category not found, category needed to update project"));
        }
        if (update == 3){
            return ResponseEntity.badRequest().body(new ApiResponse("product not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("product updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteProduct(@PathVariable String id){

        boolean found = productService.deleteProduct(id);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("product not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("product deleted successfully"));
    }

    //  extra endpoints 3rd
    @GetMapping("/get-by-category/{categoryid}")
    public ResponseEntity<?>getByCategory(@PathVariable String categoryid){

        ArrayList<Product>sameCategoryProducts = productService.SameCategory(categoryid);

        if(sameCategoryProducts.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("no product with this category"));
        }

        return ResponseEntity.ok().body(sameCategoryProducts);
    }

    // extra 3rd
    @GetMapping("/get-similar-products/{productid}")
    public ResponseEntity<?>getSimilarProducts(@PathVariable String productid){
        ArrayList<Product> sameCategoryProducts = productService.getSimilarProducts(productid);

        if(sameCategoryProducts.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("no product with this category"));
        }

        return ResponseEntity.ok().body(sameCategoryProducts);
    }

    // extra 4th
    @GetMapping("/get-price-range/{min}/{max}")
    public ResponseEntity<?>getInRangePrice(@PathVariable Double min, @PathVariable Double max){
     ArrayList<Product> productsInRange = productService.getInRangePrice(min,max);
     if(productsInRange.isEmpty()){
         return ResponseEntity.badRequest().body(new ApiResponse("no products in this price range"));
     }
        return ResponseEntity.ok().body(productsInRange);
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> searchByName(@PathVariable String name){
        Product product=productService.searchByName(name);
        if(product == null){
            return ResponseEntity.badRequest().body(new ApiResponse("no product with this name found"));
        }
        return ResponseEntity.ok().body(product);
    }
}
