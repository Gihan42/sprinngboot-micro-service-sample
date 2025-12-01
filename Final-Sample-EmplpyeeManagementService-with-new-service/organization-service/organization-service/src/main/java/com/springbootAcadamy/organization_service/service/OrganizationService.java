package com.springbootAcadamy.organization_service.service;

import com.springbootAcadamy.organization_service.dto.OrganizationDTO;

public interface OrganizationService {
    OrganizationDTO saveOrganization(OrganizationDTO organizationDTO);
    OrganizationDTO getOrganizationByCode(String organizationCode);

}
