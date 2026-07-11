package com.his.hisbackend.service;

import com.his.hisbackend.model.Download;
import com.his.hisbackend.repository.DownloadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DownloadService {
    
    private final DownloadRepository downloadRepository;
    
    public DownloadService(DownloadRepository downloadRepository) {
        this.downloadRepository = downloadRepository;
    }
    
    public List<Download> getAllDownloads() {
        return downloadRepository.findAll();
    }
    
    public List<Download> getActiveDownloads() {
        return downloadRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }
    
    public Download getDownloadById(Long id) {
        return downloadRepository.findById(id).orElse(null);
    }
    
    public Download createDownload(Download download) {
        return downloadRepository.save(download);
    }
    
    public Download updateDownload(Long id, Download downloadDetails) {
        Download download = downloadRepository.findById(id).orElse(null);
        if (download != null) {
            download.setTitle(downloadDetails.getTitle());
            download.setDescription(downloadDetails.getDescription());
            download.setFileUrl(downloadDetails.getFileUrl());
            download.setFileType(downloadDetails.getFileType());
            download.setFileSize(downloadDetails.getFileSize());
            download.setCategory(downloadDetails.getCategory());
            download.setDisplayOrder(downloadDetails.getDisplayOrder());
            download.setIsActive(downloadDetails.getIsActive());
            return downloadRepository.save(download);
        }
        return null;
    }
    
    public void deleteDownload(Long id) {
        downloadRepository.deleteById(id);
    }
    
    public Download incrementDownloadCount(Long id) {
        Download download = downloadRepository.findById(id).orElse(null);
        if (download != null) {
            download.setDownloadCount(download.getDownloadCount() + 1);
            return downloadRepository.save(download);
        }
        return null;
    }
}
