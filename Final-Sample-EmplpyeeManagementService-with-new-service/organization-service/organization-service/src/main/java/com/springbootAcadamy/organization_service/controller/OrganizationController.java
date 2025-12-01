package com.springbootAcadamy.organization_service.controller;

import com.springbootAcadamy.organization_service.dto.OrganizationDTO;
import com.springbootAcadamy.organization_service.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/organization")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping
    public ResponseEntity<OrganizationDTO> saveOrganization(@RequestBody OrganizationDTO organizationDTO) {
        OrganizationDTO savedOrganization = organizationService.saveOrganization(organizationDTO);
        return new ResponseEntity<>(savedOrganization,HttpStatus.CREATED);
    }

    @GetMapping("{code}")
    public ResponseEntity<OrganizationDTO> getOrganizationByCode(@PathVariable("code") String organizationCode) {
        OrganizationDTO organizationDTO = organizationService.getOrganizationByCode(organizationCode);
        return ResponseEntity.ok(organizationDTO);
    }
}
