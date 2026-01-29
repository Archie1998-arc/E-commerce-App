package com.ecommerce.userservice.service.serviceImpl;

import com.ecommerce.userservice.domain.dto.CredentialDTO;
import com.ecommerce.userservice.domain.entity.Credential;
import com.ecommerce.userservice.exceptions.CredentialNotFoundException;
import com.ecommerce.userservice.mapper.CredentialMapping;
import com.ecommerce.userservice.repository.CredentialRepository;
import com.ecommerce.userservice.service.CredentialService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
@RequiredArgsConstructor
public class CredentialServiceImpl implements CredentialService {

    @Autowired
    private CredentialRepository credentialRepository;

    @Override
    public List<CredentialDTO> findAll() {
        log.info("CredentialsDTO, find all the credentials");
        return this.credentialRepository.findAll().stream().map(CredentialMapping::map).collect(Collectors.toUnmodifiableList());
    }

    @Override
    public CredentialDTO findById(Integer credentialId) {
        log.info("Credentials, Find the Credentials by Id");

        return this.credentialRepository.findById(credentialId).map(CredentialMapping::map).orElseThrow(() ->new CredentialNotFoundException(String.format("Credentials not found of this %d",credentialId)));
    }

    @Override
    public CredentialDTO save(CredentialDTO credentialDto) {
        log.info("*** CredentialDto, service; save credential *");

        return CredentialMapping.map(this.credentialRepository.save(CredentialMapping.map(credentialDto)));
    }

    @Override
    public CredentialDTO update(CredentialDTO credentialDto) {
        log.info("*** CredentialDto, service; update credential *");
        return CredentialMapping.map(this.credentialRepository.save(CredentialMapping.map(credentialDto)));
    }

    @Override
    public CredentialDTO update(Integer credentialId, CredentialDTO credentialDto) {
        log.info("CredentialDTO, Update the Credentials by using Id");

        return CredentialMapping.map(this.credentialRepository.save(CredentialMapping.map(this.findById(credentialId))));
    }

    @Override
    public void deleteById(Integer credentialId) {
        log.info("CredentialDTO, Delete the Credentials");
        credentialRepository.deleteById(credentialId);
    }

    @Override
    public CredentialDTO findByUsername(String username) {
        return CredentialMapping.map(this.credentialRepository.findByUsername(username).orElseThrow(() -> new CredentialNotFoundException(String.format("#### Credential with username: %s not found! ####", username))));
    }
}
