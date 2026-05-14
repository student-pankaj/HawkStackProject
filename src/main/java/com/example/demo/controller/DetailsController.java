package com.example.demo.controller;

import java.io.IOException;
import java.net.ResponseCache;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;

import com.example.demo.dto.DetailsRequest;
import com.example.demo.dto.DetailsResponse;
import com.example.demo.service.DetailsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/details")
public class DetailsController {
    
	
	@Autowired
	private DetailsService detailsService;
	
	private String getLoggedInEmail() {
		return SecurityContextHolder.getContext().getAuthentication().getName();
	}
	
	@PostMapping
	public ResponseEntity<DetailsResponse> create(@Valid @RequestBody DetailsRequest request) {
		return ResponseEntity.ok(detailsService.create(request, getLoggedInEmail()));
	}
	
	@GetMapping
	public ResponseEntity<List<DetailsResponse>> getAll() {
		return ResponseEntity.ok(detailsService.getAll(getLoggedInEmail()));
		
		
	}
	 @GetMapping("/{id}")
	public ResponseEntity<DetailsResponse> getById(@PathVariable Long id) {
		return ResponseEntity.ok(detailsService.getById(id));
	}
	 @PutMapping("/{id}")
	 public ResponseEntity<DetailsResponse> update(@PathVariable Long id, @Valid @RequestBody DetailsRequest request) {
		 return ResponseEntity.ok(detailsService.update(id, request));
	 }
	 
	 @DeleteMapping("{id}")
	 public ResponseEntity<String> delete(@PathVariable Long id) {
		 return ResponseEntity.ok(detailsService.delete(id));
	 }
	 
	 @PostMapping("{id}/upload-pdf")
	 public ResponseEntity<String> uploadPdf(@PathVariable Long id,  @RequestParam("file")MultipartFile file ) throws IOException {
		 return ResponseEntity.ok(detailsService.uploadPdf(id, file));
	 }
	 
	 @PostMapping("/{id}/upload-video")
	 public ResponseEntity<String> uploadVideo(@PathVariable Long id,  @RequestParam("file")MultipartFile file ) throws IOException {
		 return ResponseEntity.ok(detailsService.uploadVideo(id, file));
	 }
	 
	
	
}
