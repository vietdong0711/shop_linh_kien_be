package com.shop.shop_linh_kien_be.service.impl;

import com.shop.shop_linh_kien_be.entity.Brand;
import com.shop.shop_linh_kien_be.entity.Category;
import com.shop.shop_linh_kien_be.entity.DeletedStatus;
import com.shop.shop_linh_kien_be.entity.FeaturedStatus;
import com.shop.shop_linh_kien_be.entity.Order;
import com.shop.shop_linh_kien_be.entity.Product;
import com.shop.shop_linh_kien_be.repository.IBrandRepository;
import com.shop.shop_linh_kien_be.repository.ICategoryRepository;
import com.shop.shop_linh_kien_be.repository.IProductRepository;
import com.shop.shop_linh_kien_be.request.ProductRequest;
import com.shop.shop_linh_kien_be.response.BrandResponse;
import com.shop.shop_linh_kien_be.response.CategoryResponse;
import com.shop.shop_linh_kien_be.response.PreProductResponse;
import com.shop.shop_linh_kien_be.response.ProductDetailResponse;
import com.shop.shop_linh_kien_be.response.ProductResponse;
import com.shop.shop_linh_kien_be.service.IProductService;
import com.shop.shop_linh_kien_be.utils.DateUtils;
import com.shop.shop_linh_kien_be.utils.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements IProductService {

    @Value("${upload.dir}")
    private String uploadDirName;

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private ICategoryRepository categoryRepository;

    @Autowired
    private IBrandRepository brandRepository;

    @Override
    public PreProductResponse initPre() {
        return new PreProductResponse(categoryRepository.findAll().stream().map(CategoryResponse::new).toList(),
                brandRepository.findAll().stream().map(BrandResponse::new).toList());
    }

    @Override
    public Page<ProductResponse> findAll(int page, String name, Integer categoryId, Integer brandId) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("id").descending());

        Specification<Product> spec = (root, query, cb) -> cb.conjunction();
        spec = spec.and((root, query, cb) ->
                cb.like(root.get("deleted"), "NOT_DELETED"));

        if (StringUtils.isNotEmpty(name)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }

        if (Objects.nonNull(categoryId)) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category").get("id"), categoryId));
        }

        if (Objects.nonNull(brandId)) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("brand").get("id"), brandId));
        }

        Page<Product> productPage = productRepository.findAll(spec, pageable);
        return productPage.map(ProductResponse::new);
    }

    @Override
    public void deleteById(Integer id) {
        Optional<Product> oProduct = productRepository.findById(id);
        if (oProduct.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        Product product = oProduct.get();
        product.setDeleted(DeletedStatus.DELETED);
        productRepository.save(product);
    }

    @Override
    public void createOrUpdate(ProductRequest request, MultipartFile file) {
        Product product = new Product();
        if (Objects.nonNull(request.getId())) {
            Optional<Product> oProduct = productRepository.findById(request.getId());
            if (oProduct.isEmpty()) {
                throw new RuntimeException("Product not found");
            }
            product = oProduct.get();
        }
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setDeleted(DeletedStatus.NOT_DELETED);
        product.setFeatured(FeaturedStatus.NOT_FEATURED);
        if (Objects.nonNull(file)) {
            product.setImageUrl(FileUtils.saveImageToFolder("product", uploadDirName, file));
        }

        Optional<Category> oCategory = categoryRepository.findById(request.getCategoryID());
        if (oCategory.isEmpty()) {
            throw new RuntimeException("Category not found");
        }
        product.setCategory(oCategory.get());

        Optional<Brand> oBrand = brandRepository.findById(request.getBrandID());
        if (oBrand.isEmpty()) {
            throw new RuntimeException("Brand not found");
        }
        product.setBrand(oBrand.get());

        productRepository.save(product);
    }

    @Override
    public ProductDetailResponse getProductDetail(int id) {
        Optional<Product> oProduct = productRepository.findById(id);
        if (oProduct.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        Product product = oProduct.get();
        ProductResponse productResponse = new ProductResponse(product);
        List<ProductResponse> productResponseList = productRepository.findByCategoryId(product.getCategory().getId())
                .stream().map(ProductResponse::new).toList();


        return new ProductDetailResponse(productResponse, productResponseList);
    }

    @Override
    public Page<ProductResponse> getProductsInShop(int page, String name, String categoryCode, List<String> brandCodes, Integer minPrice, Integer maxPrice) {
        Pageable pageable = PageRequest.of(page, 12, Sort.by("id").descending());

        Specification<Product> spec = (root, query, cb) -> cb.conjunction();
        spec = spec.and((root, query, cb) ->
                cb.like(root.get("deleted"), "NOT_DELETED"));

        if (StringUtils.isNotEmpty(name)) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }

        if (StringUtils.isNotEmpty(categoryCode)) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category").get("code"), categoryCode));
        }

        if (Objects.nonNull(brandCodes) && !brandCodes.isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    root.get("brand").get("code").in(brandCodes));
        }

        if (Objects.nonNull(minPrice) && minPrice > 0) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("price"), minPrice));
        }

        if (Objects.nonNull(maxPrice) && maxPrice > 0) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("price"), maxPrice));
        }

        Page<Product> productPage = productRepository.findAll(spec, pageable);
        return productPage.map(ProductResponse::new);
    }

    @Override
    public List<ProductResponse> lowStock() {
        return productRepository.findByQuantityLessThan(10).stream().map(ProductResponse::new).toList();
    }

    @Override
    public ProductResponse findByID(int id) {
        Optional<Product> oProduct = productRepository.findById(id);
        if (oProduct.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        return new ProductResponse(oProduct.get());
    }
}
