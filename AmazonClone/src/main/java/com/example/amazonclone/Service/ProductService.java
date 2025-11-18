package com.example.amazonclone.Service;

import com.example.amazonclone.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final CategoryService categoryService;

    ArrayList <Product> products = new ArrayList<>();

    public ArrayList<Product> getProducts(){
        return products;
    }

    public boolean addProduct(Product product){
        boolean categoryExist= categoryService.isExist(product.getCategoryID());
        if(!categoryExist){
            return false;
        }
        products.add(product);
        return true;
    }

    public Integer updateProduct(String id, Product product){

        boolean categoryExist= categoryService.isExist(product.getCategoryID());

        if(!categoryExist) {
            // category not found
            return 1;
        }

        for (int i = 0; i<products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.set(i,product);
                // Ok
                return 2;
            }
        }
        // product not found
        return 3;
    }

    public boolean deleteProduct(String id){
        for (int i = 0; i<products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    // mandatory 5 endpoints 3rd
    public ArrayList<Product> SameCategory(String categoryId){

        ArrayList<Product> sameCategory = new ArrayList<>();

        for (Product p:products){
            if(p.getCategoryID().equals(categoryId)){
                sameCategory.add(p);
            }
        }
        return sameCategory;
    }

    // 3rd
    // similar to the above but take a product not a category
    public ArrayList<Product> getSimilarProducts(String productId){

        Product product = getProduct(productId);

        ArrayList<Product> sameCategory = new ArrayList<>();

        for (Product p:products){
            if(p.getCategoryID().equals(product.getCategoryID())){
                sameCategory.add(p);
            }
        }

        return sameCategory;
    }

    // extra 4th
    public ArrayList<Product>getInRangePrice(Double minPrice,Double maxPrice){
        ArrayList<Product> inRange = new ArrayList<>();
        for (Product product:products){
            if(product.getPrice() <= maxPrice && product.getPrice() >=minPrice){
                inRange.add(product);
            }
        }
        return inRange;
    }

    // too simple but in every real e-commerce
    public Product searchByName(String name){
        for (Product product:products){
            if(product.getName().equals(name)){
                return product;
            }
        }
        return null;
    }

    public Product getProduct(String id){
        for (Product product:products){
            if(product.getId().equals(id)){
                return product;
            }
        }
        return null;
    }
}
