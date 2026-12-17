package com.wfhsecurity;

import java.util.Collections;
import java.util.Map;

import com.wfhsecurity.enums.ReturnCodeEnum;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Collections.singletonMap("status", "UP");
    }

    @GetMapping("/api/test")
    public String testPrint(){
        return "hello world";
    }

}
