package com.ridehub.config;

import com.ridehub.model.Bike;
import com.ridehub.repository.BikeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedBikes(BikeRepository bikeRepository) {
        return args -> {
            if (bikeRepository.count() > 0) {
                return;
            }

            Bike cityCruiser = new Bike();
            cityCruiser.setName("City Cruiser");
            cityCruiser.setLocation("Hyderabad");
            cityCruiser.setPrice(120.0);
            cityCruiser.setDescription("Comfortable bike for city rides and short commutes.");
            cityCruiser.setAvailable(true);
            cityCruiser.setImageUrl("https://images.unsplash.com/photo-1485965120184-e220f721d03e");

            Bike mountainRider = new Bike();
            mountainRider.setName("Mountain Rider");
            mountainRider.setLocation("Bangalore");
            mountainRider.setPrice(180.0);
            mountainRider.setDescription("Sturdy bike for trails, rough roads, and weekend rides.");
            mountainRider.setAvailable(true);
            mountainRider.setImageUrl("https://images.unsplash.com/photo-1571068316344-75bc76f77890");

            Bike electricGlide = new Bike();
            electricGlide.setName("Electric Glide");
            electricGlide.setLocation("Chennai");
            electricGlide.setPrice(250.0);
            electricGlide.setDescription("Electric bike with smooth assist for longer trips.");
            electricGlide.setAvailable(false);
            electricGlide.setImageUrl("https://images.unsplash.com/photo-1576435728678-68d0fbf94e91");

            bikeRepository.saveAll(List.of(cityCruiser, mountainRider, electricGlide));
        };
    }
}
