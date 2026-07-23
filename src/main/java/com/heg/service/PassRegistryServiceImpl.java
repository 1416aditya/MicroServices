package com.heg.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import com.heg.dto.DocumentRequestDTO;
import com.heg.dto.PassRegistryRequestDTO;
import com.heg.dto.PassRegistryResponseDTO;
import com.heg.dto.StatusUpdateRequestDTO;
import com.heg.mapper.PassRegistryMapper;
import com.heg.model.Document;
import com.heg.model.PassRegistry;
import com.heg.repository.PassRegistryRepository;

@Service
public class PassRegistryServiceImpl  implements IPassRegistryService{

	 private final PassRegistryRepository repository;
	    private final IFileStorageService fileStorageService;
	    private final PassRegistryMapper mapper;
	    private final IPassHistoryService historyService;
	    
	    public PassRegistryServiceImpl(
	            PassRegistryRepository repository,
	            PassRegistryMapper mapper,
	            IPassHistoryService historyService,
	            IFileStorageService fileStorageService) {

	        this.repository = repository;
	        this.mapper = mapper;
	        this.historyService = historyService;
	        this.fileStorageService = fileStorageService;
	    }
	

	@Override
	public PassRegistryResponseDTO  save(PassRegistryRequestDTO request, 
			Map<String, MultipartFile> files) throws IOException {
		
		 PassRegistry entity = mapper.toEntity(request);
		 
		 List<Document> documents =
	                mapper.toDocumentEntityList(request.getDocuments(), entity);

		 for (int i = 0; i < documents.size(); i++) {

	            Document document = documents.get(i);

	            DocumentRequestDTO dto = request.getDocuments().get(i);

	            MultipartFile file = files.get(dto.getFileKey());

	            if (file != null && !file.isEmpty()) {

	                String generatedName =
	                        fileStorageService.upload(file);

	                document.setFileName(generatedName);
	            }
	        }
		 
		 entity.setDocuments(documents);
		 
		 PassRegistry saved = repository.save(entity);
		 
		 historyService.saveHistory(
			        saved,
			        request.getStatus(),
			        "Pass created successfully",
			        saved.getEmployeeNo());

		// mapping

		 System.out.println(entity);
		 
	    return mapper.toResponseDTO(saved);
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public List<PassRegistryResponseDTO> getAll() {

	    List<PassRegistry> entities = repository.findAll();

	    List<PassRegistryResponseDTO> response = new ArrayList<>();

	    for (PassRegistry entity : entities) {

	        response.add(mapper.toResponseDTO(entity));

	    }

	    return response;
	}


	private boolean isEditableStatus(String status) {

	    if(status == null) {
	        return false;
	    }

	    return status.equalsIgnoreCase("DRAFT")
	            || status.equalsIgnoreCase("SAVE")
	            || status.equalsIgnoreCase("SAVED")
	            || status.equalsIgnoreCase("SUBMITTED");
	}
	
	@Override
	@Transactional
	public PassRegistryResponseDTO update(
	        Long id,
	        PassRegistryRequestDTO request,
	        Map<String, MultipartFile> files)
	        throws IOException {


	    PassRegistry entity = repository.findById(id)
	            .orElseThrow(() ->
	                    new RuntimeException("Pass Registry not found"));


	   

	        mapper.updateEntity(entity, request);


	        entity.getDocuments().clear();


	        if(request.getDocuments()!=null) {

	            for (DocumentRequestDTO dto : request.getDocuments()) {


	                Document document = new Document();

	                document.setDocumentType(dto.getDocumentType());

	                document.setDocumentNo(dto.getDocumentNo());

	                document.setExpiryDate(dto.getExpiryDate());


	                MultipartFile file = files != null
	                        ? files.get(dto.getFileKey())
	                        : null;


	                if(file != null && !file.isEmpty()) {

	                    String generatedName =
	                            fileStorageService.upload(file);

	                    document.setFileName(generatedName);
	                }


	                document.setPassRegistry(entity);

	                entity.getDocuments().add(document);
	            }
	        }


	  
	    


	    PassRegistry saved = repository.save(entity);



	    /*
	     * ALWAYS SAVE HISTORY
	     */
	    historyService.saveHistory(
	            saved,
	            request.getStatus(),
	            request.getRemark()!=null
	                    ? request.getRemark()
	                    : "Request Updated Successfully",
	            saved.getEmployeeNo()
	    );


	    return mapper.toResponseDTO(saved);
	}
	
	
	@Override	
	@Transactional
	public PassRegistryResponseDTO updateStatus(
	        Long id,
	        StatusUpdateRequestDTO request) {


	    PassRegistry entity =
	            repository.findById(id)
	            .orElseThrow(() ->
	                new RuntimeException(
	                    "Pass Registry not found"
	                ));

	    entity.setReqStatus(
	            request.getStatus()
	    );


	    PassRegistry saved =
	            repository.save(entity);



	    historyService.saveHistory(
	            saved,
	            request.getStatus(),
	            request.getRemark(),
	            request.getEnterBy()
	    );


	    return mapper.toResponseDTO(saved);
	}

}
