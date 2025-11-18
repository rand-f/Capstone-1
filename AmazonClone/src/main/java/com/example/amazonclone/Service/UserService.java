package com.example.amazonclone.Service;

import com.example.amazonclone.Model.Merchant;
import com.example.amazonclone.Model.MerchantStock;
import com.example.amazonclone.Model.Product;
import com.example.amazonclone.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {

    ArrayList<User> users=new ArrayList<>();

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    public ArrayList<User>getUsers(){
        return users;
    }

    public void addUser(User user){
        users.add(user);
    }

    public boolean updateUser(String id, User user){
        for (int i = 0; i<users.size(); i++){
            if (users.get(i).getId().equals(id)){
                users.set(i,user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id){
        for (int i = 0; i<users.size(); i++){
            if (users.get(i).getId().equals(id)){
                users.remove(i);
                return true;
            }
        }
        return false;
    }

    public String increaseStock(String userid, String productID, String merchantID, Integer amount){

        User user = getUser(userid);

        if(user.getRole().equals("Customer")){
            return "only Admin can increase stock";
        }

        boolean found = merchantStockService.increaseStock(productID,merchantID,amount);

        if(!found){
            return "this stock has not been found";
        }

        return "this stock has been increase successfully";
    }

    // number 12 of the requirements
    public String buyProduct(String userID, String productID, String merchantID){
        User user = getUser(userID);
        if (user == null){
            return "user not found";
        }

        Product product = productService.getProduct(productID);

        if(product == null){
            return "product not fond";
        }

        Merchant Merchant = merchantService.getMerchant(merchantID);
        if(Merchant == null){
            return "merchant not found";
        }

        MerchantStock stock= merchantStockService.getStock(productID, merchantID);

        if(stock.getStock()<=0){
            return "merchant does not have the product in stock";
        }

        if(user.getBalance()< product.getPrice()){
            return "not enough balance";
        }


        stock.setStock(stock.getStock()-1);
        user.setBalance(user.getBalance() - product.getPrice());

        return "product has been bought successfully";

    }

    public ArrayList<Product>displayProducts(){
        return productService.getProducts();
    }

    // extra 1st
    public String buyMultiProducts(String userId, String productsId, String merchantId, Integer quantity){
        User user = getUser(userId);
        Product product = productService.getProduct(productsId);
        Merchant merchant = merchantService.getMerchant(merchantId);
        MerchantStock stock = merchantStockService.getStock(productsId,merchantId);
        if(product == null){
            return "product not found";
        }
        if(user == null){
            return "user not found";
        }
        if(merchant == null){
            return "merchant not found";
        }
        if(stock == null){
            return "this merchant does not have this product";
        }

        if(stock.getStock()<quantity){
            return "this merchant does not have enough of this product";
        }

        Double totalPrice = product.getPrice()*quantity;

        if(user.getBalance()<totalPrice){
            return "user do not have enough balance";
        }

        user.setBalance(user.getBalance()-totalPrice);
        stock.setStock(stock.getStock() - quantity);

        return "perches completed successfully";
    }

    // extra  2nd
    public boolean increaseBalance(String id, Double amount){
        User user = getUser(id);
        if(user == null){
            // user not found
            return false;
        }
        user.setBalance(user.getBalance()+amount);
        return true;
    }

    // 3rd
    public ArrayList<Product> checkSameCategoryProduct(String productId){
        return productService.getSimilarProducts(productId);
    }

    // 3rd
    public ArrayList<Product> SameCategory(String categoryId){
        return productService.SameCategory(categoryId);
    }

    // 4th
    public ArrayList<Product>getInPriceRang(Double minPrice, Double maxPrice){
        return productService.getInRangePrice(minPrice,maxPrice);
    }

    // 5th
    public String isAvailable(String productId, String merchantId){
        return merchantStockService.isAvailable(productId,merchantId);
    }

    // 6th
    public String transferProductsInStock( String userId, String productid, String sourceMerchantId, String targetMerchantId, Integer quantity){
        User user = getUser(userId);

        if(user == null){
            return "user not found";
        }

        if(user.getRole().equals("Customer")){
            return "only Admin can change stocks";
        }

        return merchantStockService.transferProductsInStock(productid,sourceMerchantId,targetMerchantId,quantity);
    }

    // 7th
    public ArrayList<Merchant> merchantsHasProduct(String productId){
        return merchantStockService.merchantsHasProduct(productId);
    }

    // 8th
    public ArrayList<Product>productsByMerchant(String merchantId){
        return merchantStockService.productsByMerchant(merchantId);
    }

    // 9th
    public Integer numberOfProductsInMerchant(String merchantId){
        return merchantStockService.numberOfProductsInMerchant(merchantId);
    }


    public User getUser(String id){
        for (User user: users){
            if(user.getId().equals(id)){
                return user;
            }
        }
        return null;
    }

}
