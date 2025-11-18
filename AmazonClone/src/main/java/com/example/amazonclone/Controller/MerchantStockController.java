package com.example.amazonclone.Controller;

import com.example.amazonclone.ApiResponse.ApiResponse;
import com.example.amazonclone.Model.Merchant;
import com.example.amazonclone.Model.MerchantStock;
import com.example.amazonclone.Model.Product;
import com.example.amazonclone.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant-stock")
public class MerchantStockController {
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStock(){
        return ResponseEntity.ok().body(merchantStockService.getMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addMerchantStock(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }
        Integer add = merchantStockService.addMerchantStock(merchantStock);
        if(add == 1){
            return ResponseEntity.badRequest().body(new ApiResponse("Product not found, Product needed to add the Merchant stock"));
        }
        if(add == 2){
            return ResponseEntity.badRequest().body(new ApiResponse("Merchant not found, Merchant needed to add the Merchant stock"));
        }
        return ResponseEntity.ok().body(new ApiResponse("Merchant stock added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateMerchantStock(@PathVariable String id,@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }

        Integer update = merchantStockService.updateMerchantStock(id,merchantStock);

        if(update == 1){
            return ResponseEntity.badRequest().body(new ApiResponse("Product not found, Product needed to add the Merchant stock"));
        }
        if(update == 2){
            return ResponseEntity.badRequest().body(new ApiResponse("Merchant not found, Merchant needed to add the Merchant stock"));
        }
        if(update == 4){
            return ResponseEntity.badRequest().body(new ApiResponse("Merchant stock not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("Merchant stock added successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteMerchantStock(@PathVariable String id){

        boolean found = merchantStockService.deleteMerchantStock(id);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("merchant stock not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("merchant stock deleted successfully"));
    }

    // requirement 11
    @PutMapping("/increase-stock/{productid}/{merchantid}/{amount}")
    public ResponseEntity<?>increaseStock(@PathVariable String productid,@PathVariable String merchantid,@PathVariable Integer amount){
        boolean found = merchantStockService.increaseStock(productid,merchantid,amount);
        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("Merchant stock not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("Merchant stock has been updated with extra stock for this product"));
    }

    // 5th
    @GetMapping("/is-available/{productid}/{merchantid}")
    public ResponseEntity<?> isAvailable(@PathVariable String productid, @PathVariable String merchantid){

        String output = merchantStockService.isAvailable(productid,merchantid);

        if(output.contains("not found")){
            return ResponseEntity.badRequest().body(new ApiResponse(output));
        }

        return ResponseEntity.ok().body(new ApiResponse(output));
    }

    // 6th
    @PutMapping("/change-stocks/{productid}/{sourcemid}/{targetmid}/{quantity}")
    public ResponseEntity<?> transferProductsInStock(@PathVariable String productid, @PathVariable String sourcemid,
                                                     @PathVariable String targetmid, @PathVariable Integer quantity){
        String output = merchantStockService.transferProductsInStock(productid,sourcemid,targetmid,quantity);

        if(output.contains("successfully")){
            return ResponseEntity.ok().body(new ApiResponse(output));
        }
        return ResponseEntity.badRequest().body(new ApiResponse(output));
    }

    //7th
    @GetMapping("/get-merchant-has-product/{productid}")
    public ResponseEntity<?>merchantsHasProduct(@PathVariable String productid){

        ArrayList<Merchant>merchantsHasProduct = merchantStockService.merchantsHasProduct(productid);

        if(merchantsHasProduct.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("Merchant that has this product not found"));
        }

        return ResponseEntity.ok().body(merchantsHasProduct);
    }

    //8th
    @GetMapping("/get-products-by-merchant/{merchantid}")
    public ResponseEntity<?>ProductsByMerchant(@PathVariable String merchantid){
        ArrayList<Product>productsByMerchant = merchantStockService.productsByMerchant(merchantid);

        if(productsByMerchant.isEmpty()){
            return ResponseEntity.badRequest().body(new ApiResponse("this merchant has no product"));
        }

        return ResponseEntity.ok().body(productsByMerchant);
    }

    //9th
    public ResponseEntity<?> numberOfProductsInMerchant(String merchantId){
        Integer output = merchantStockService.numberOfProductsInMerchant(merchantId);
        if(output == 0){
            return ResponseEntity.badRequest().body(new ApiResponse("this merchant has no product"));
        }
        return ResponseEntity.ok().body(new ApiResponse(output.toString()));
    }

    }
