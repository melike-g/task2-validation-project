package com.example.task2validation.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter // Lombok ile getter metodlarını otomatik oluşturur
@Setter // Lombok ile setter metodlarını otomatik oluşturur
public class ProductDTO {

    @NotBlank(message = "Ürün adı boş olamaz") // Alanın boş olmamasını sağlar
    @Size(min = 3, max = 50, message = "Ürün adı 3 ile 50 karakter arasında olmalıdır")
    private String name;

    @NotNull(message = "Fiyat alanı boş olamaz")
    @DecimalMin(value = "0.01", message = "Fiyat 0'dan büyük olmalıdır")
    private Double price;
}