package com.springbootAcadamy.organization_service.service.impl;

import com.springbootAcadamy.organization_service.dto.OrganizationDTO;
import com.springbootAcadamy.organization_service.entity.Organization;
import com.springbootAcadamy.organization_service.mapper.OrganizationMapper;
import com.springbootAcadamy.organization_service.repository.OrganizationRepository;
import com.springbootAcadamy.organization_service.service.OrganizationService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final ModelMapper modelMapper;

    @Override
    public OrganizationDTO saveOrganization(OrganizationDTO organizationDTO) {
        /*Organization organization = OrganizationMapper.mapToOrganization(organizationDTO);
        Organization save = organizationRepository.save(organization);

        return OrganizationMapper.mapToOrganizationDTO(save);*/

        Organization map = modelMapper.map(organizationDTO, Organization.class);
        Organization savedOrganization = organizationRepository.save(map);
        return modelMapper.map(savedOrganization, OrganizationDTO.class);
    }

    @Override
    public OrganizationDTO getOrganizationByCode(String organizationCode) {
        Organization byOrganizationCode = organizationRepository.findByOrganizationCode(organizationCode);
        return modelMapper.map(byOrganizationCode, OrganizationDTO.class);
    }
}
