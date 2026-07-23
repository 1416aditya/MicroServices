package com.heg.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.heg.dto.AuthorityDTO;
import com.heg.service.AuthorityService;

@RestController
@RequestMapping("/api/authority")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthorityController {

   @Autowired
    private AuthorityService authorityService;

    private static final String API_KEY = "VPMS_SECRET_KEY_2026";

    // ── Helper: Builds a standard error map that Angular catchError blocks understand ──
    private Map<String, String> errorJson(String status, String message, String empCode) {
        Map<String, String> body = new HashMap<>();
        body.put("status",  status);
        body.put("message", message);
        if (empCode != null) body.put("empCode", empCode);
        return body;
    }

  
    @GetMapping("/{empCode}")
    public ResponseEntity<?> getAuthorityByEmployee(
            @RequestHeader(value = "x-api-key", required = false) String headerApiKey,
            @PathVariable("empCode") String empCode) {
    	
    	System.out.println("getAuthorityByEmployee call :: " +empCode);

        // ── 1. Validate Security Key ──
        if (headerApiKey == null || !headerApiKey.equals(API_KEY)) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(errorJson(
                        "UNAUTHORIZED",
                        "Access Denied: Invalid or missing security token header (x-api-key).",
                        null
                    ));
        }

        // ── 2. Validate Input ──
        if (empCode == null || empCode.trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorJson(
                        "BAD_REQUEST",
                        "Validation Failure: Employee code cannot be blank.",
                        null
                    ));
        }

        try {
            // ── 3. Flat property lookup in Oracle 10g ──
        	List<AuthorityDTO> authorityDetails =
        	        authorityService.findByEmpCode(empCode.trim());

            // ── 4. Not Found Scenario ──
            if (authorityDetails.isEmpty()) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(errorJson(
                            "NOT_FOUND",
                            "Invalid Login Credentials: No active authority mappings matched Employee ID: " + empCode.trim(),
                            empCode.trim()
                        ));
            }

            // ── 5. Active User Found ──
            return ResponseEntity.ok(authorityDetails);

        } catch (Exception e) {
            // ── 6. Database Level Error ──
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorJson(
                        "INTERNAL_SERVER_ERROR",
                        "Database connection error: Unable to verify authority. Trace: " + e.getMessage(),
                        empCode.trim()
                    ));
        }
    }

    


}