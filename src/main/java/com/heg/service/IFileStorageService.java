package com.heg.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface IFileStorageService {
	String upload(MultipartFile file) throws IOException;
}
