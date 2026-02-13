//package za.co.fnb.host2host.model;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import za.co.fnb.host2host.enums.AuthStatus;
//
//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@Table(name = "auth")
//public class Auth {
//
//    @Id
//    private String authId;
//
//    private String userId;
//
//    @Enumerated(EnumType.STRING)
//    private AuthStatus status;
//
//    private String statusMessage;
//
//    @Column(columnDefinition = "TEXT")
//    private String payload;
//}
