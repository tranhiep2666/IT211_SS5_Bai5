package com.example.it211_ss5_bai5.service;

import com.example.it211_ss5_bai5.model.dto.ProductCreateDTO;
import com.example.it211_ss5_bai5.model.entity.Product;
import com.example.it211_ss5_bai5.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll(){
        return productRepository.findAll();
    }

    public Product createProduct(ProductCreateDTO productCreateDTO){
        Product newProduct = Product
                .builder()
                .name(productCreateDTO.getName())
                .descrip(productCreateDTO.getDescrip())
                .price(productCreateDTO.getPrice())
                .stock(productCreateDTO.getStock())
                .build();
        return productRepository.save(newProduct);
    }

    public ResponseEntity<?> getProductById(Long id){
        Product product = productRepository.findById(id).orElse(null);
        if(product == null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    public Product updateProductById(Long id, ProductCreateDTO productCreateDTO){

        Product product = productRepository.findById(id).orElse(null);

        if(product == null){
            return null;
        }

        if(productCreateDTO.getName() != null){
            product.setName(productCreateDTO.getName());
        }

        if(productCreateDTO.getDescrip() != null){
            product.setDescrip(productCreateDTO.getDescrip());
        }

        if(productCreateDTO.getPrice() != null){
            product.setPrice(productCreateDTO.getPrice());
        }

        if(productCreateDTO.getStock() != null){
            product.setStock(productCreateDTO.getStock());
        }

        return productRepository.save(product);
    }
}
