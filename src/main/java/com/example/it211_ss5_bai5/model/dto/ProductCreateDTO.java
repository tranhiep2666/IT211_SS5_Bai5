package com.example.it211_ss5_bai5.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductCreateDTO {
    private String name;
    private String descrip;
    private Double price;;
    private Integer stock;
}
