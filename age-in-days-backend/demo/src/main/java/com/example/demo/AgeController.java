package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AgeController {

    @GetMapping("/age")
    public AgeResponse calculateAge(
        @RequestParam int day,
        @RequestParam int month,
        @RequestParam int year
    ) {
        int totalDays   = AgeInDays.ageInDays(day, month, year);
        int totalMonths = AgeInDays.ageInMonths(day, month, year);
        int totalYears  = AgeInDays.ageInYears(day, month, year);

        return new AgeResponse(totalDays, totalMonths, totalYears);
    }
}
