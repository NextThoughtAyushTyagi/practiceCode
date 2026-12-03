package com.practice;

import com.practice.problems.arrays.TwoSum;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Map;

/**
 * Optional: expose solutions over HTTP so you can practice Spring Boot too.
 * Try: http://localhost:8080/two-sum?nums=2,7,11,15&target=9
 */
@RestController
public class PracticeController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/two-sum")
    public Map<String, Object> twoSum(@RequestParam int[] nums, @RequestParam int target) {
        return Map.of("input", Arrays.toString(nums), "target", target,
                "result", Arrays.toString(new TwoSum().twoSum(nums, target)));
    }
}
