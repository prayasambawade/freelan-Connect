package com.FreeLanConnect.FreeLanConnect;

import lombok.Data;
import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;

@Data
@com.FreeLanConnect.FreeLanConnect.Document(collection = "users")
public class User {
    @Id
    private String id;
    private String email;
    private String password;
    private String role;
}
