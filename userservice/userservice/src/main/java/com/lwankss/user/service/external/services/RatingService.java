package com.lwankss.user.service.external.services;

import com.lwankss.user.service.entities.Ratings;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface RatingService {

    @GetMapping("/rating/user/{userId}")
    List<Ratings> getAllRatingsOfUser(@PathVariable String userId);
}
