package com.example.amazonclone.Controller;

import com.example.amazonclone.ApiResponse.ApiResponse;
import com.example.amazonclone.Model.Merchant;
import com.example.amazonclone.Model.Product;
import com.example.amazonclone.Model.User;
import com.example.amazonclone.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.ok().body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.ok().body(new ApiResponse("user added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateUser(@PathVariable String id,@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }

        boolean found = userService.updateUser(id, user);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("user not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("user updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteUser(@PathVariable String id){

        boolean found = userService.deleteUser(id);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("user not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("user deleted successfully"));
    }

    // requirement 11
    @PutMapping("/increase-stock/{userid}/{productid}/{merchantid}/{amount}")
    public ResponseEntity<?>increaseStock(@PathVariable String userid, @PathVariable String productid,
                                          @PathVariable String merchantid,@PathVariable Integer amount){
        String output = userService.increaseStock(userid,productid,merchantid,amount);
        if(output.contains("successfully")){
            return ResponseEntity.ok().body(new ApiResponse(output));
        }
        return ResponseEntity.badRequest().body(new ApiResponse(output));
    }

    // requirement 12
    @PutMapping("/buy-product/{userid}/{productid}/{merchantid}")
    public ResponseEntity<?>buyProduct(@PathVariable String userid, @PathVariable String productid, @PathVariable String merchantid){
        String output = userService.buyProduct(userid,productid,merchantid);

        if(output.contains("successfully")){
            return ResponseEntity.ok().body(new ApiResponse(output));
        }

        return ResponseEntity.badRequest().body(new ApiResponse(output));
    }

    @GetMapping("/display-products")
    public ResponseEntity<?>displayProducts(){
        return ResponseEntity.ok().body(userService.displayProducts());
    }

    //1st
    @PutMapping("/buy-multi-products/{userid}/{productid}/{merchantid}/{quantity}")
    public ResponseEntity<?> buyMultiProducts(@PathVariable String userid, @PathVariable String productid, @PathVariable String merchantid, @PathVariable Integer quantity){
        String output = userService.buyMultiProducts(userid,productid,merchantid,quantity);

        if(output.contains("successfully")){
            return ResponseEntity.ok().body(new ApiResponse(output));
        }

        return ResponseEntity.badRequest().body(new ApiResponse(output));
    }

    //2nd
    @PutMapping("/increase-balance/{id}/{amount}")
    public ResponseEntity<?>increaseBalance(@PathVariable String id, @PathVariable Double amount){

        boolean found = userService.increaseBalance(id,amount);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("user not found"));
        }

        return ResponseEntity.ok().body(new ApiResponse("user balance increased successfully"));
    }

    // 3rd
    @GetMapping("/get-by-category/{categoryid}")
    public ResponseEntity<?>getByCategory(@PathVariable String categoryid){

        ArrayList<Product> sameCategoryProducts = userService.SameCategory(categoryid);

        if(sameCategoryProducts.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("no product with this category"));
        }

        return ResponseEntity.ok().body(sameCategoryProducts);
    }

    // 3rd
    @GetMapping("/get-similar-products/{productid}")
    public ResponseEntity<?>getSimilarProducts(@PathVariable String productid){

        ArrayList<Product> sameCategoryProducts = userService.checkSameCategoryProduct(productid);

        if(sameCategoryProducts.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("no product with this category"));
        }

        return ResponseEntity.ok().body(sameCategoryProducts);
    }

    // extra 4th
    @GetMapping("/get-price-range/{min}/{max}")
    public ResponseEntity<?>getInRangePrice(@PathVariable Double min, @PathVariable Double max){
        ArrayList<Product> productsInRange = userService.getInPriceRang(min,max);
        if(productsInRange.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("no products in this price range"));
        }
        return ResponseEntity.ok().body(productsInRange);
    }

    // 5th
    @GetMapping("/is-available/{productid}/{merchantid}")
    public ResponseEntity<?> isAvailable(@PathVariable String productid, @PathVariable String merchantid){

        String output = userService.isAvailable(productid,merchantid);

        if(output.contains("not found")){
            return ResponseEntity.badRequest().body(new ApiResponse(output));
        }

        return ResponseEntity.ok().body(new ApiResponse(output));
    }

    // 6th
    @PutMapping("/change-stocks/{userid}/{productid}/{sourcemid}/{targetmid}/{quantity}")
    public ResponseEntity<?> transferProductsInStock(@PathVariable String userid, @PathVariable String productid, @PathVariable String sourcemid,
                                                     @PathVariable String targetmid, @PathVariable Integer quantity){
        String output = userService.transferProductsInStock(userid, productid,sourcemid,targetmid,quantity);

        if(output.contains("successfully")){
            return ResponseEntity.ok().body(new ApiResponse(output));
        }
        return ResponseEntity.badRequest().body(new ApiResponse(output));
    }

    //7th
    @GetMapping("/get-merchant-has-product/{productid}")
    public ResponseEntity<?>merchantsHasProduct(@PathVariable String productid){

        ArrayList<Merchant>merchantsHasProduct = userService.merchantsHasProduct(productid);

        if(merchantsHasProduct.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("Merchant that has this product not found"));
        }

        return ResponseEntity.ok().body(merchantsHasProduct);
    }

    //8th
    @GetMapping("/get-products-by-merchant/{merchantid}")
    public ResponseEntity<?>ProductsByMerchant(@PathVariable String merchantid){
        ArrayList<Product>productsByMerchant = userService.productsByMerchant(merchantid);

        if(productsByMerchant.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("this merchant has no product"));
        }

        return ResponseEntity.ok().body(productsByMerchant);
    }

    //9th
    public ResponseEntity<?> numberOfProductsInMerchant(String merchantId){
        Integer output = userService.numberOfProductsInMerchant(merchantId);
        if(output == 0){
            return ResponseEntity.badRequest().body(new ApiResponse("this merchant has no product"));
        }
        return ResponseEntity.ok().body(new ApiResponse(output.toString()));
    }
}
