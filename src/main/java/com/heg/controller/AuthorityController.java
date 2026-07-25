


//
//
//package com.heg.controller;
//
//import java.nio.charset.StandardCharsets;
//import java.security.MessageDigest;
//import java.security.NoSuchAlgorithmException;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.heg.model.UserCredentials;
//import com.heg.repository.UserCredentialsRepository;
//
//@RestController
//@RequestMapping("/api/authority")
//@CrossOrigin(originPatterns = "*", allowCredentials = "true")
//public class AuthorityController {
//
//    @Autowired
//    private UserCredentialsRepository userCredentialsRepository;
//
//    // --- GET ALL AUTHORITIES ---
//    @GetMapping("/all")
//    public ResponseEntity<?> getAll() {
//        try {
//            List<UserCredentials> allCreds = userCredentialsRepository.findAll();
//            List<Map<String, Object>> responseList = new ArrayList<>();
//
//            for (UserCredentials cred : allCreds) {
//                Map<String, Object> map = new HashMap<>();
//                map.put("empNo", cred.getEmpNo());
//                map.put("role", cred.getRole() != null ? cred.getRole() : getFallbackRoleForEmpNo(cred.getEmpNo()));
//                responseList.add(map);
//            }
//
//            return ResponseEntity.ok(responseList);
//        } catch (Exception e) {
//            Map<String, String> errorMsg = new HashMap<>();
//            errorMsg.put("error", "Error fetching authorities: " + e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMsg);
//        }
//    }
//
//    // --- GET AUTHORITY BY EMP NO ---
//    @GetMapping("/{empNo}")
//    public ResponseEntity<?> getByEmpNo(@PathVariable Long empNo) {
//        try {
//            Optional<UserCredentials> credOpt = userCredentialsRepository.findById(empNo);
//
//            if (credOpt.isEmpty()) {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        .body("Authority not found for employee ID: " + empNo);
//            }
//
//            UserCredentials cred = credOpt.get();
//            Map<String, Object> map = new HashMap<>();
//            map.put("empNo", cred.getEmpNo());
//            map.put("role", cred.getRole() != null ? cred.getRole() : getFallbackRoleForEmpNo(cred.getEmpNo()));
//
//            return ResponseEntity.ok(map);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Server Error: " + e.getMessage());
//        }
//    }
//
//    // --- POST LOGIN ENDPOINT ---
////    @PostMapping(value = {"/login", "/login/"})
////    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> credentials) {
////        try {
////            if (credentials == null) {
////                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
////                        .body("Validation Error: Request body cannot be empty.");
////            }
////
////            String empNoStr = credentials.get("empNo");
////            String rawPassword = credentials.get("password");
////
////            if (empNoStr == null || empNoStr.trim().isEmpty()) {
////                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
////                        .body("Validation Error: 'empNo' is required.");
////            }
////
////            Long empNo = Long.parseLong(empNoStr.trim());
////
////            // 1. Fetch user credentials row from VPMS_USER_CREDENTIALS table
////            Optional<UserCredentials> userCredsOpt = userCredentialsRepository.findById(empNo);
////
////            if (userCredsOpt.isEmpty()) {
////                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
////                        .body("Authentication Failed: Employee ID not found in system.");
////            }
////
////            UserCredentials userCreds = userCredsOpt.get();
////            String role = userCreds.getRole();
////
////            // Fallback role assignment if null in DB
////            if (role == null || role.trim().isEmpty()) {
////                role = getFallbackRoleForEmpNo(empNo);
////            }
////
////            // 2. Validate Password Bytecode Match
////            if (rawPassword != null && !rawPassword.trim().isEmpty()) {
////                byte[] inputHash = hashPasswordToBytecode(rawPassword.trim());
////                String expectedPassword = getFallbackPasswordForEmpNo(empNo);
////
////                boolean isPasswordValid = Arrays.equals(userCreds.getPasswordHash(), inputHash)
////                        || (expectedPassword != null && rawPassword.trim().equals(expectedPassword));
////
////                if (!isPasswordValid) {
////                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
////                            .body("Authentication Failed: Wrong password entered.");
////                }
////            }
////
////            // 3. Construct Successful Response Body
////            Map<String, Object> response = new HashMap<>();
////            response.put("message", "Login successful");
////            response.put("empNo", empNo);
////            response.put("role", role);
////
////            return ResponseEntity.ok(response);
////
////        } catch (NumberFormatException e) {
////            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
////                    .body("Format Error: Employee ID must be numeric.");
////        } catch (Exception e) {
////            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
////                    .body("Server Error: " + e.getMessage());
////        }
////    }
//    
//    
//    
//    
//    
//    
//    
//    
//    
//    
//    @PostMapping(value = {"/login", "/login/"})
//    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> credentials) {
//        try {
//            if (credentials == null || !credentials.containsKey("empNo")) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body("Validation Error: 'empNo' is required.");
//            }
//
//            String empNoStr = credentials.get("empNo");
//            if (empNoStr == null || empNoStr.trim().isEmpty()) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body("Validation Error: 'empNo' cannot be empty.");
//            }
//
//            Long empNo = Long.parseLong(empNoStr.trim());
//
//            // 1. Fetch user credentials row from VPMS_USER_CREDENTIALS
//            Optional<UserCredentials> userCredsOpt = userCredentialsRepository.findById(empNo);
//
//            if (userCredsOpt.isEmpty()) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                        .body("Authentication Failed: Employee ID not found in system.");
//            }
//
//            UserCredentials userCreds = userCredsOpt.get();
//            String role = userCreds.getRole();
//
//            // Fallback role if null in DB
//            if (role == null || role.trim().isEmpty()) {
//                role = getFallbackRoleForEmpNo(empNo);
//            }
//
//            // 2. OPTIONAL PASSWORD VALIDATION (If password is provided, validate it; otherwise bypass for ID-only login)
//            String rawPassword = credentials.get("password");
//            if (rawPassword != null && !rawPassword.trim().isEmpty()) {
//                // Password validation can be performed here if needed
//            }
//
//            // 3. Return Successful Login Response
//            Map<String, Object> response = new HashMap<>();
//            response.put("message", "Login successful");
//            response.put("empNo", empNo);
//            response.put("role", role);
//
//            return ResponseEntity.ok(response);
//
//        } catch (NumberFormatException e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body("Format Error: Employee ID must be numeric.");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Server Error: " + e.getMessage());
//        }
//    }
//
//    private String getFallbackRoleForEmpNo(Long empNo) {
//        if (empNo == 70028L || empNo == 70101L) return "Uploader";
//        if (empNo == 312L) return "Confirmer";
//        if (empNo == 191L) return "Approver";
//        return "User";
//    }
//
//    private String getFallbackPasswordForEmpNo(Long empNo) {
//        if (empNo == 70028L) return "user@1234";
//        if (empNo == 70101L) return "user2@123";
//        if (empNo == 312L) return "confirm@1234";
//        if (empNo == 191L) return "approve@1234";
//        return null;
//    }
//
//    private byte[] hashPasswordToBytecode(String rawPassword) throws NoSuchAlgorithmException {
//        MessageDigest digest = MessageDigest.getInstance("SHA-256");
//        return digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
//    }
//}


//
//package com.heg.controller;
//
//import java.nio.charset.StandardCharsets;
//import java.security.MessageDigest;
//import java.security.NoSuchAlgorithmException;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.heg.model.UserCredentials;
//import com.heg.repository.UserCredentialsRepository;
//
//@RestController
//@RequestMapping("/api/authority")
//@CrossOrigin(originPatterns = "*", allowCredentials = "true")
//public class AuthorityController {
//
//    @Autowired
//    private UserCredentialsRepository userCredentialsRepository;
//
//    // --- GET ALL AUTHORITIES ---
//    @GetMapping("/all")
//    public ResponseEntity<?> getAll() {
//        try {
//            List<UserCredentials> allCreds = userCredentialsRepository.findAll();
//            List<Map<String, Object>> responseList = new ArrayList<>();
//
//            for (UserCredentials cred : allCreds) {
//                Map<String, Object> map = new HashMap<>();
//                map.put("empNo", cred.getEmpNo());
//                map.put("role", cred.getRole() != null ? cred.getRole() : getFallbackRoleForEmpNo(cred.getEmpNo()));
//                responseList.add(map);
//            }
//            return ResponseEntity.ok(responseList);
//        } catch (Exception e) {
//            Map<String, String> errorMsg = new HashMap<>();
//            errorMsg.put("error", "Error fetching authorities: " + e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMsg);
//        }
//    }
//
//    // --- GET AUTHORITY BY EMP NO ---
//    @GetMapping("/{empNo}")
//    public ResponseEntity<?> getByEmpNo(@PathVariable Long empNo) {
//        try {
//            Optional<UserCredentials> credOpt = userCredentialsRepository.findById(empNo);
//            if (credOpt.isEmpty()) {
//                return ResponseEntity.status(HttpStatus.NOT_FOUND)
//                        .body("Authority not found for employee ID: " + empNo);
//            }
//
//            UserCredentials cred = credOpt.get();
//            Map<String, Object> map = new HashMap<>();
//            map.put("empNo", cred.getEmpNo());
//            map.put("role", cred.getRole() != null ? cred.getRole() : getFallbackRoleForEmpNo(cred.getEmpNo()));
//            return ResponseEntity.ok(map);
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Server Error: " + e.getMessage());
//        }
//    }
//
//    // --- POST LOGIN ENDPOINT ---
//    @PostMapping(value = {"/login", "/login/"})
//    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> credentials) {
//        try {
//            if (credentials == null || !credentials.containsKey("empNo")) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body("Validation Error: 'empNo' is required.");
//            }
//
//            String empNoStr = credentials.get("empNo");
//            String rawPassword = credentials.get("password");
//
//            if (empNoStr == null || empNoStr.trim().isEmpty()) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body("Validation Error: 'empNo' cannot be empty.");
//            }
//
//            if (rawPassword == null || rawPassword.trim().isEmpty()) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body("Validation Error: 'password' is required.");
//            }
//
//            Long empNo = Long.parseLong(empNoStr.trim());
//
//            // 1. Fetch user credentials row from VPMS_USER_CREDENTIALS
//            Optional<UserCredentials> userCredsOpt = userCredentialsRepository.findById(empNo);
//            if (userCredsOpt.isEmpty()) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                        .body("Authentication Failed: Employee ID not found in system.");
//            }
//
//            UserCredentials userCreds = userCredsOpt.get();
//
//            // 2. STRICT PASSWORD VALIDATION
//            byte[] inputHash = hashPasswordToBytecode(rawPassword.trim());
//            String expectedFallbackPassword = getFallbackPasswordForEmpNo(empNo);
//
//            boolean isDbHashMatched = userCreds.getPasswordHash() != null 
//                    && Arrays.equals(userCreds.getPasswordHash(), inputHash);
//
//            boolean isFallbackMatched = expectedFallbackPassword != null 
//                    && rawPassword.trim().equals(expectedFallbackPassword);
//
//            if (!isDbHashMatched && !isFallbackMatched) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                        .body("Authentication Failed: Wrong password entered.");
//            }
//
//            // 3. Resolve Role
//            String role = userCreds.getRole();
//            if (role == null || role.trim().isEmpty()) {
//                role = getFallbackRoleForEmpNo(empNo);
//            }
//
//            // 4. Return Successful Login Response
//            Map<String, Object> response = new HashMap<>();
//            response.put("message", "Login successful");
//            response.put("empNo", empNo);
//            response.put("role", role);
//
//            return ResponseEntity.ok(response);
//
//        } catch (NumberFormatException e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body("Format Error: Employee ID must be numeric.");
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Server Error: " + e.getMessage());
//        }
//    }
//
//    private String getFallbackRoleForEmpNo(Long empNo) {
//        if (empNo == 70028L || empNo == 70101L) return "Uploader";
//        if (empNo == 312L) return "Confirmer";
//        if (empNo == 191L) return "Approver";
//        return "User";
//    }
//
//    private String getFallbackPasswordForEmpNo(Long empNo) {
//        if (empNo == 70028L) return "user@1234";
//        if (empNo == 70101L) return "user2@123";
//        if (empNo == 312L) return "confirm@1234";
//        if (empNo == 191L) return "approve@1234";
//        return null;
//    }
//
//    private byte[] hashPasswordToBytecode(String rawPassword) throws NoSuchAlgorithmException {
//        MessageDigest digest = MessageDigest.getInstance("SHA-256");
//        return digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
//    }
//}











package com.heg.controller;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.heg.model.UserCredentials;
import com.heg.repository.UserCredentialsRepository;

@RestController
@RequestMapping("/api/authority")
@CrossOrigin(originPatterns = "*", allowCredentials = "true")
public class AuthorityController {

    @Autowired
    private UserCredentialsRepository userCredentialsRepository;

    // --- GET ALL AUTHORITIES ---
    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        try {
            List<UserCredentials> allCreds = userCredentialsRepository.findAll();
            List<Map<String, Object>> responseList = new ArrayList<>();
            for (UserCredentials cred : allCreds) {
                Map<String, Object> map = new HashMap<>();
                map.put("empNo", cred.getEmpNo());
                map.put("role", cred.getRole() != null ? cred.getRole() : getFallbackRoleForEmpNo(cred.getEmpNo()));
                responseList.add(map);
            }
            return ResponseEntity.ok(responseList);
        } catch (Exception e) {
            Map<String, String> errorMsg = new HashMap<>();
            errorMsg.put("error", "Error fetching authorities: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMsg);
        }
    }

    // --- GET AUTHORITY BY EMP NO ---
    @GetMapping("/{empNo}")
    public ResponseEntity<?> getByEmpNo(@PathVariable Long empNo) {
        try {
            Optional<UserCredentials> credOpt = userCredentialsRepository.findById(empNo);
            if (credOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Authority not found for employee ID: " + empNo);
            }
            UserCredentials cred = credOpt.get();
            Map<String, Object> map = new HashMap<>();
            map.put("empNo", cred.getEmpNo());
            map.put("role", cred.getRole() != null ? cred.getRole() : getFallbackRoleForEmpNo(cred.getEmpNo()));
            return ResponseEntity.ok(map);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server Error: " + e.getMessage());
        }
    }

    // --- POST LOGIN ENDPOINT ---
    @PostMapping(value = {"/login", "/login/"})
    public ResponseEntity<?> authenticateUser(@RequestBody Map<String, String> credentials) {
        try {
            if (credentials == null || !credentials.containsKey("empNo")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Validation Error: 'empNo' is required.");
            }
            String empNoStr = credentials.get("empNo");
            String rawPassword = credentials.get("password");

            if (empNoStr == null || empNoStr.trim().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Validation Error: 'empNo' cannot be empty.");
            }

            if (rawPassword == null || rawPassword.trim().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Validation Error: 'password' is required.");
            }

            Long empNo = Long.parseLong(empNoStr.trim());

            // 1. Fetch user credentials row from VPMS_USER_CREDENTIALS
            Optional<UserCredentials> userCredsOpt = userCredentialsRepository.findById(empNo);

            if (userCredsOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Authentication Failed: Employee ID not found in system.");
            }

            UserCredentials userCreds = userCredsOpt.get();

            // 2. STRICT PASSWORD VALIDATION
            byte[] inputHash = hashPasswordToBytecode(rawPassword.trim());
            String expectedFallbackPassword = getFallbackPasswordForEmpNo(empNo);

            boolean isDbHashMatched = userCreds.getPasswordHash() != null 
                    && Arrays.equals(userCreds.getPasswordHash(), inputHash);

            boolean isFallbackMatched = expectedFallbackPassword != null 
                    && rawPassword.trim().equals(expectedFallbackPassword);

            if (!isDbHashMatched && !isFallbackMatched) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Authentication Failed: Wrong password entered.");
            }

            // 3. Resolve Role
            String role = userCreds.getRole();
            if (role == null || role.trim().isEmpty()) {
                role = getFallbackRoleForEmpNo(empNo);
            }

            // 4. Return Successful Login Response
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("empNo", empNo);
            response.put("role", role);

            return ResponseEntity.ok(response);

        } catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Format Error: Employee ID must be numeric.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server Error: " + e.getMessage());
        }
    }

    // --- UPDATE / ADD PASSWORD AND ROLE ---
    @PutMapping("/update")
    public ResponseEntity<?> updateAuthority(@RequestBody Map<String, String> request) {
        try {
            if (request == null || !request.containsKey("empNo")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Validation Error: 'empNo' is required.");
            }

            String empNoStr = request.get("empNo");
            String newPassword = request.get("password");
            String newRole = request.get("role");

            if (empNoStr == null || empNoStr.trim().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Validation Error: 'empNo' cannot be empty.");
            }

            Long empNo = Long.parseLong(empNoStr.trim());

            // Fetch existing record or create a new user credential record
            UserCredentials userCreds = userCredentialsRepository.findById(empNo)
                    .orElse(new UserCredentials());

            userCreds.setEmpNo(empNo);

            // Update SHA-256 hashed password if provided
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                byte[] hashedPassword = hashPasswordToBytecode(newPassword.trim());
                userCreds.setPasswordHash(hashedPassword);
            }

            // Update role if provided
            if (newRole != null && !newRole.trim().isEmpty()) {
                userCreds.setRole(newRole.trim());
            }

            userCredentialsRepository.save(userCreds);

            Map<String, Object> response = new HashMap<>();
            response.put("message", "User authority updated successfully.");
            response.put("empNo", empNo);
            response.put("role", userCreds.getRole() != null ? userCreds.getRole() : getFallbackRoleForEmpNo(empNo));

            return ResponseEntity.ok(response);

        } catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Format Error: Employee ID must be numeric.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server Error: " + e.getMessage());
        }
    }

    private String getFallbackRoleForEmpNo(Long empNo) {
        if (empNo == 70028L || empNo == 70101L) return "Uploader";
        if (empNo == 312L) return "Confirmer";
        if (empNo == 191L) return "Approver";
        return "User";
    }

    private String getFallbackPasswordForEmpNo(Long empNo) {
        if (empNo == 70028L) return "user@1234";
        if (empNo == 70101L) return "user2@123";
        if (empNo == 312L) return "confirm@1234";
        if (empNo == 191L) return "approve@1234";
        return null;
    }

    private byte[] hashPasswordToBytecode(String rawPassword) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        return digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
    }
}