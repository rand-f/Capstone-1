package com.example.amazonclone.Controller;

import com.example.amazonclone.ApiResponse.ApiResponse;
import com.example.amazonclone.Model.Category;
import com.example.amazonclone.Model.Merchant;
import com.example.amazonclone.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchant")
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants(){
        return ResponseEntity.ok().body(merchantService.getMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }
        merchantService.addMerchant(merchant);
        return ResponseEntity.ok().body(new ApiResponse("merchant added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateMerchant(@PathVariable String id,@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.badRequest().body(errors.getFieldError().getDefaultMessage());
        }

        boolean found = merchantService.updateMerchant(id, merchant);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("merchant not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("merchant updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>deleteMerchant(@PathVariable String id){

        boolean found = merchantService.deleteMerchant(id);

        if(!found){
            return ResponseEntity.badRequest().body(new ApiResponse("merchant not found"));
        }
        return ResponseEntity.ok().body(new ApiResponse("merchant deleted successfully"));
    }

    // mandatory 5 endpoints 1st

}
