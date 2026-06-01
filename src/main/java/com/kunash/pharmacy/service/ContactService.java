package com.kunash.pharmacy.service;

import com.kunash.pharmacy.dto.request.ContactRequestDTO;
import com.kunash.pharmacy.dto.response.ContactResponseDTO;

import java.util.List;

public interface ContactService {
    ContactResponseDTO saveContact(ContactRequestDTO contactRequestDTO);
    List<ContactResponseDTO> getAllContacts();

    ContactResponseDTO getContactById(Long formId);
    void deleteContact(Long formId);
}
