package com.ecommerce.ECommerceApp.ProductService;

import com.ecommerce.ECommerceApp.DTO.ProductDTO;
import com.ecommerce.ECommerceApp.Entity.ProductEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    //temporary database
    private List<ProductEntity> productList = new ArrayList<>();

    public ProductDTO addProduct(ProductDTO dto) {
        ProductEntity entity = new ProductEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setPrice(dto.getPrice());
        entity.setQuantity(dto.getQuantity());

        productList.add(entity);
        return dto;
    }

    public List<ProductDTO> getAllProduct() {
//        List<ProductDTO> productList = new ArrayList<>();
        List<ProductDTO> dtoList = new ArrayList<>();

        for (ProductEntity entity: productList) {
            ProductDTO pdto = new ProductDTO();
            pdto.setId(entity.getId());
            pdto.setName(entity.getName());
            pdto.setQuantity(entity.getQuantity());
            pdto.setPrice(entity.getPrice());

            dtoList.add(pdto);
        };

        return dtoList;
    }

    public ProductDTO getProductById(int id) {

        for (ProductEntity entity : productList) {
            if (entity.getId() == id) {
                ProductDTO pdto = new ProductDTO();
                pdto.setId(entity.getId());
                pdto.setName(entity.getName());
                pdto.setQuantity(entity.getQuantity());
                pdto.setPrice(entity.getPrice());

                return pdto;
            }
        }

        return null;

    }

    public ProductDTO updateProduct(int id, ProductDTO dto) {
        for (ProductEntity entity: productList) {
            if (entity.getId() == id) {
                entity.setName(dto.getName());
                entity.setPrice(dto.getPrice());
                entity.setQuantity(dto.getQuantity());

                return dto;
            }
        };

        return null;
    };

    public String deleteProduct(int id) {
        for (ProductEntity entity : productList) {
            if (entity.getId() == id) {
                productList.remove(entity);
                return "Product Deleted";
            }
        };

        return "Product Not Found";
    }



}
