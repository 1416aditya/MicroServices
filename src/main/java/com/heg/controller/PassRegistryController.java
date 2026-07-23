package com.heg.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.heg.dto.PassRegistryRequestDTO;
import com.heg.dto.PassRegistryResponseDTO;

import com.heg.dto.StatusUpdateRequestDTO;
import com.heg.service.IPassRegistryService;

@RestController
@RequestMapping("/api/passes")

public class PassRegistryController {

    @Autowired
    private IPassRegistryService service;

    // Secure API Key token string
    private static final String API_KEY = "VPMS_SECRET_KEY_2026";

   
    @GetMapping("/test")
	public ResponseEntity<String> test(){
		return ResponseEntity.ok("Hii VPMS");
	}
    
    @PostMapping(
    	    value = "/save",
    	    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    	)
    	public ResponseEntity<PassRegistryResponseDTO> save(
    	        @RequestPart("request") PassRegistryRequestDTO request,
    	        MultipartHttpServletRequest multipartRequest)
    	        throws IOException {

    	System.out.println(request);
    	System.out.println("Status : " + request.getStatus());
    	System.out.println("Contractor Code : " + request.getContractorCode());
    	    Map<String, MultipartFile> files = multipartRequest.getFileMap();

    	    System.out.println("Files received : " + files.keySet());

    	    return ResponseEntity.ok(service.save(request, files));
    	}
    
        
    @PutMapping(value = "/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PassRegistryResponseDTO> update(
            @PathVariable Long id,
            @RequestPart("request") PassRegistryRequestDTO request,
            @RequestPart(required = false) Map<String, MultipartFile> files)
            throws IOException {
    	System.out.println("Status = " + request.getStatus());

        return ResponseEntity.ok(service.update(id, request, files));
    }
    
    
    @GetMapping("/list")
    public ResponseEntity<?> getAllPasses(
            @RequestHeader(value = "x-api-key", required = false) String apiKey) {

        if (!API_KEY.equals(apiKey)) {
            return ResponseEntity.status(401)
                    .body("Invalid API Key");
        }

        List<PassRegistryResponseDTO> passes = service.getAll();

        return ResponseEntity.ok(passes);
    }
    
    
    @PutMapping("/status/{id}")
	public ResponseEntity<?> updateStatus(
	        @PathVariable Long id,
	        @RequestBody StatusUpdateRequestDTO request) {

	    return ResponseEntity.ok(
	            service.updateStatus(id, request)
	    );
	}
    
    
    
}