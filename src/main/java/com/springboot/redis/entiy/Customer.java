package com.springboot.redis.entiy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RedisHash(value = "Customer")
public class Customer {
    @Id
    private Integer id;
    private String name;
    private long phone;
    private String email;
}
