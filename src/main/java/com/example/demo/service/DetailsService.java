package com.example.demo.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.DetailsRequest;
import com.example.demo.dto.DetailsResponse;
import com.example.demo.entity.User;
import com.example.demo.entity.UserDetails;
import com.example.demo.repository.DetailsRepository;
import com.example.demo.repository.UserRepository;

@Service
public class DetailsService {

	 @Autowired
	private DetailsRepository detailsRepo;
	 @Autowired
	private UserRepository userRepo;
	
	  @Value("${file.upload-dir")
	 private  String uploadDir;
	  
	  private  DetailsResponse toResponse(UserDetails d) {
		  return new DetailsResponse(
				  d.getId(), d.getName(), d.getEmail(),
				  d.getCountryCode(), d.getPhone(), d.getAddress(),
				  d.getPdfFilePath(), d.getVideoFilePath()
				  );
	  }
	  
	  public DetailsResponse create(DetailsRequest request, String userEmail) {
		  User user = userRepo.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found!"));
		  
		  UserDetails  details = new UserDetails();
		  details.setName(request.getName());
		  details.setEmail(request.getEmail());
		  details.setCountryCode(request.getCountryCode());
		  details.setPhone(request.getPhone());
		  details.setAddress(request.getAddress());
		  details.setUser(user);
		  
		  return toResponse(detailsRepo.save(details));
	  }
	  
	  public List<DetailsResponse> getAll(String userEmail) {
		  return detailsRepo.findByUserEmail(userEmail)
				  .stream()
				  .map(this::toResponse)
				  .collect(Collectors.toList());
	  }
	  
	  public DetailsResponse getById(Long id) {
		  UserDetails details = detailsRepo.findById(id).orElseThrow(() -> new RuntimeException("Details not found.."));
		  return toResponse(details);
	  }
	  
	  public DetailsResponse update(Long id, DetailsRequest request) {
		   UserDetails details = detailsRepo.findById(id).orElseThrow(() -> new RuntimeException("Detailsnot found"));
		   
		   details.setName(request.getName());
		   details.setEmail(request.getEmail());
		   details.setCountryCode(request.getCountryCode());
		   details.setPhone(request.getPhone());
		   details.setAddress(request.getAddress());
		   
		   return toResponse(detailsRepo.save(details));
	  }
	  
	  public String delete(Long id) {
		  UserDetails details = detailsRepo.findById(id).orElseThrow(() -> new RuntimeException("Details not found.."));
		  detailsRepo.delete(details);
		  return "Deleted SuccessFully";
		  
	  }
	  
	  public String uploadPdf(Long id, MultipartFile file) throws IOException {
		  UserDetails details = detailsRepo.findById(id).orElseThrow(()-> new RuntimeException("Details not found1"));
		  
		  String fileName = "pdf_ " + id +"_" + file.getOriginalFilename();
		  	String filePath = uploadDir + File.separator  + fileName;
		  	
		  	Files.createDirectories(Paths.get(uploadDir));
		  	file.transferTo(new File(filePath));
		  	
		  	details.setPdfFilePath(filePath);
		  	detailsRepo.save(details);
		  	return "PDF uploaded succesfully: " + fileName;
	  }
	  
	  public String uploadVideo(Long id, MultipartFile file) throws IOException {
		  
 UserDetails details = detailsRepo.findById(id).orElseThrow(()-> new RuntimeException("Details not found1"));
		  
		  String fileName = "video_ " + id +"_" + file.getOriginalFilename();
		  	String filePath = uploadDir + File.separator  + fileName;
		  	
		  	Files.createDirectories(Paths.get(uploadDir));
		  	file.transferTo(new File(filePath));
		  	
		  	details.setVideoFilePath(filePath);
		  	detailsRepo.save(details);
		  	return "Video uploaded succesfully: " + fileName;
	  }
}
