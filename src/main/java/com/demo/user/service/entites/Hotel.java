package com.demo.user.service.entites;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hotel {

    private String hotelId;

    @Column(name="hotel_name")
    private String hotelName;

    @Column(name = "hotel_address")
    private String hotelAddress;
    private String about;
}
