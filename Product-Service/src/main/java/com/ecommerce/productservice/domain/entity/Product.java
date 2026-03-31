package com.ecommerce.productservice.domain.entity;

import com.ecommerce.productservice.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name="products")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@EqualsAndHashCode
public class Product extends BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_id",updatable = false)
    private Integer productId;

    @Column(name="product_name")
    private String productName;

    @Column(name="product_image_url", updatable = false)
    private String productImageUrl;

    @Column(name="sku")
    private String sku;

    @Column(name = "product_price", columnDefinition = "decimal")
    private Double price;

    @Column(name="product_quantity")
    private Integer quantity;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="category_id")
    private Category category;


}
