package com.demo.user.service.payload;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse {


    private String message;
    private String status;
    private boolean success;

}
