package com.springbootAcadamy.organization_service.mapper;

import com.springbootAcadamy.organization_service.dto.OrganizationDTO;
import com.springbootAcadamy.organization_service.entity.Organization;

public class OrganizationMapper {

    public static OrganizationDTO mapToOrganizationDTO(Organization organization) {
        OrganizationDTO organizationDTO = new OrganizationDTO(
                organization.getId(),
                organization.getOrganizationName(),
                organization.getOrganizationDescription(),
                organization.getOrganizationCode(),
                organization.getCreateDate()
        );
        return   organizationDTO;
    }

    public static Organization mapToOrganization(OrganizationDTO organizationDTO) {
        Organization organization = new Organization();
        organization.setId(organizationDTO.getId());
        organization.setOrganizationName(organizationDTO.getOrganizationName());
        organization.setOrganizationDescription(organizationDTO.getOrganizationDescription());
        organization.setOrganizationCode(organizationDTO.getOrganizationCode());
        organization.setCreateDate(organizationDTO.getCreateDate());
        return organization;
    }
}
