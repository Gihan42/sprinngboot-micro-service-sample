package com.springbootAcadamy.organization_service.repository;

import com.springbootAcadamy.organization_service.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization,Long> {

    @Query(value = "SELECT * FROM organizations WHERE organization_code =:code",nativeQuery = true)
    Organization findByOrganizationCode(String code);
}
