package com.example.amazonclone.Service;

import com.example.amazonclone.Model.Merchant;
import com.example.amazonclone.Model.MerchantStock;
import com.example.amazonclone.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    ArrayList<MerchantStock>merchantStocks=new ArrayList<>();

    private final ProductService productService;
    private final MerchantService merchantService;

    ArrayList <Product> products = new ArrayList<>();

    public ArrayList<MerchantStock> getMerchantStocks(){
        return merchantStocks;
    }

    public Integer addMerchantStock(MerchantStock merchantStock){

        Product productExist= productService.getProduct(merchantStock.getProductId());
        if(productExist == null){
            // product not found
            return 1;
        }

        Merchant MerchantExist= merchantService.getMerchant(merchantStock.getMerchantId());
        if(MerchantExist== null){
            // merchant not found
            return 2;
        }

        merchantStocks.add(merchantStock);
        // ok
        return 3;
    }

    public Integer updateMerchantStock(String id, MerchantStock merchantStock){

        Product productExist= productService.getProduct(merchantStock.getProductId());
        if(productExist == null){
            // product not found
            return 1;
        }

        Merchant MerchantExist= merchantService.getMerchant(merchantStock.getMerchantId());
        if(MerchantExist==null){
            // merchant not found
            return 2;
        }


        for (int i = 0; i<merchantStocks.size(); i++){
            if (merchantStocks.get(i).getId().equals(id)){
                merchantStocks.set(i,merchantStock);
                // Ok
                return 3;
            }
        }
        // merchant stock not found
        return 4;
    }

    public boolean deleteMerchantStock(String id){
        for (int i = 0; i<merchantStocks.size(); i++){
            if (merchantStocks.get(i).getId().equals(id)){
                merchantStocks.remove(i);
                return true;
            }
        }
        return false;
    }

    // number 11 of requirements
    public boolean increaseStock(String productID, String merchantID, Integer amount){
        for(MerchantStock m:merchantStocks){
            if(m.getProductId().equals(productID) && m.getMerchantId().equals(merchantID)){
                m.setStock(m.getStock()+amount);
                return true;
            }
        }
        // merchant stock not found
        return false;
    }

    // mandatory 5 extra 5th
    public String isAvailable(String productID, String merchantID){
        for(MerchantStock m:merchantStocks){
            if(m.getMerchantId().equals(merchantID) && productID.equals(m.getProductId())){
                return "this merchant has "+m.getStock()+" of this product available in stock";
            }
        }
        return "merchant stock not found";
    }

    // extra 6th
    public String transferProductsInStock(String productid, String sourceMerchantId, String targetMerchantId, Integer quantity){
        Product product = productService.getProduct(productid);
        Merchant source = merchantService.getMerchant(sourceMerchantId);
        Merchant target = merchantService.getMerchant(targetMerchantId);

        if(product == null){
            return "product not found";
        }
        if(source == null){
            return "source merchant not found";
        }
        if(target == null){
            return "target merchant not found";
        }
        MerchantStock sourceStock = getStock(productid,sourceMerchantId);
        MerchantStock targetStock = getStock(productid,targetMerchantId);

        if (sourceStock == null){
            return "source merchant do not have this product in stock";
        }
        if(targetStock == null){
            return "target merchant do not have this product in stock";
        }

        if(sourceStock.getStock()<quantity){
            return "not enough stock in the source merchant";
        }

        sourceStock.setStock(sourceStock.getStock() - quantity);
        targetStock.setStock(targetStock.getStock() + quantity);

        return "stock transferred successfully";
    }

    //7th extra
    public ArrayList<Merchant> merchantsHasProduct(String productId){

        ArrayList<Merchant>hasProducts = new ArrayList<>();

        for(MerchantStock m:merchantStocks){
            if(m.getProductId().equals(productId)){
                hasProducts.add(merchantService.getMerchant(m.getMerchantId()));
            }
        }
        return hasProducts;
    }

    // 8th extra
    public ArrayList<Product> productsByMerchant(String merchantId){
        ArrayList<Product> merchantProducts=new ArrayList<>();
        for(MerchantStock m:merchantStocks){
            if(m.getMerchantId().equals(merchantId)){
                merchantProducts.add(productService.getProduct(m.getProductId()));
            }
        }
        return merchantProducts;
    }

    //9th
    public Integer numberOfProductsInMerchant(String merchantId){
        Integer numberOfProducts = 0;

        for(MerchantStock m:merchantStocks){
            if(m.getMerchantId().equals(merchantId)){
                numberOfProducts++;
            }
        }

        return numberOfProducts;
    }

    public MerchantStock getStock(String productId, String merchantId){
        for (MerchantStock merchantStock:merchantStocks){
            if(merchantStock.getProductId().equals(productId) && merchantStock.getMerchantId().equals(merchantId)){
                return merchantStock;
            }
        }
        return null;
    }
}
