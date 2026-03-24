package com.example.demo.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 200, message = "Tên sản phẩm không được quá 200 ký tự")
    private String name;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 1, message = "Giá phải từ 1 đến 9.999.999")
    @Max(value = 9999999, message = "Giá phải từ 1 đến 9.999.999")
    private Double price;

    @NotBlank(message = "Vui lòng chọn danh mục")
    private String category;

    private String image;   // lưu đường dẫn ảnh (sau này có thể upload file)
}