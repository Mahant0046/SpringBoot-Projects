package com.Mahant.SpringEcom.Controller;

import com.Mahant.SpringEcom.Model.Product;
import com.Mahant.SpringEcom.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;


    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity<>(productService.getAllproducts(),HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") int productId){
        Product p=productService.getProduct(productId);
        if (p==null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        else
            return new ResponseEntity<>(p,HttpStatus.OK);
    }


    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){

        try {
            return new ResponseEntity<>(productService.addOrUpdateProduct(product,imageFile),HttpStatus.ACCEPTED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int productId){
        Product product=productService.getProduct(productId);
        return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
    }

    @PutMapping("/product/{id}")
    public  ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product,@RequestPart MultipartFile imageFile){
        try {
            Product pr=productService.addOrUpdateProduct(product,imageFile);
            return new ResponseEntity<>("Updated",HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable("id") int productId){
        Product product=productService.getProduct(productId);
        if (product!=null) {
            productService.removeProduct(productId);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }
        else
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("products/search")
    public ResponseEntity<List<Product>> searchProductWithKeyword(@RequestParam String keyword){
        List<Product> products=productService.searchProducts(keyword);
        System.out.println("Searching with "+keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

}

