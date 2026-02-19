package com.lwankss.user.service.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Ratings {

    private String id;
    private String userId;
    private String hotelId;
    private int rating;
    private String remarks;
    private Hotel hotel;
}
