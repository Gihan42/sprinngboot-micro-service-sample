package com.springbootAcademy.employee_service.service.impl;

import com.springbootAcademy.employee_service.dto.DepartmentDTO;
import com.springbootAcademy.employee_service.dto.EmployeeDTO;
import com.springbootAcademy.employee_service.dto.OrganizationDTO;
import com.springbootAcademy.employee_service.entity.Employee;
import com.springbootAcademy.employee_service.repository.EmployeeRepository;
import com.springbootAcademy.employee_service.service.APIClient;
import com.springbootAcademy.employee_service.service.EmployeeService;
import com.springbootAcademy.employee_service.util.APIResponseDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final RestTemplate restTemplate;
    private final WebClient webClient;
    private final APIClient apiClient;
    private  static final Logger LOGGER = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) {
        Employee employee = new Employee(
                null,
                employeeDTO.getFirstName(),
                employeeDTO.getLastName(),
                employeeDTO.getEmail(),
                employeeDTO.getDepartmentCode(),
                employeeDTO.getOrganizationCode()
        );
        Employee save = employeeRepository.save(employee);
        return new EmployeeDTO(
                save.getId(),
                save.getFirstName(),
                save.getLastName(),
                save.getEmail(),
                save.getDepartmentCode(),
                save.getOrganizationCode()
        );
    }

    //USE OPEN FEIGN TO CALL DEPARTMENT SERVICE
/*    @Override
    public APIResponseDTO getEmployeeById(Long id) {
        Employee byEmployeeId = employeeRepository.findByEmployeeId(id);
        DepartmentDTO departmentByCode =
                apiClient.getDepartmentByCode(byEmployeeId.getDepartmentCode());
        EmployeeDTO employeeDTO = new EmployeeDTO(
                byEmployeeId.getId(),
                byEmployeeId.getFirstName(),
                byEmployeeId.getLastName(),
                byEmployeeId.getEmail(),
                byEmployeeId.getDepartmentCode()
        );

        return new APIResponseDTO(
                employeeDTO,
                departmentByCode
        );
    }*/

    //USE WEBCLIENT TO CALL DEPARTMENT SERVICE
   // @CircuitBreaker(name = "employee-service", fallbackMethod = "getDefaultDepartment")
    @Retry(name = "employee-service",fallbackMethod = "getDefaultDepartment" )
    @Override
    public APIResponseDTO getEmployeeById(Long id)  {
        LOGGER.info("Inside getEmployeeById method");
        Employee byEmployeeId = employeeRepository.findByEmployeeId(id);
        DepartmentDTO block = webClient.get()
                .uri("http://localhost:8080/api/departments/"
                        + byEmployeeId.getDepartmentCode())
                .retrieve()
                .bodyToMono(DepartmentDTO.class)//bodyToMono kiyanne ena response eka DepartmentDTO ekt dagnn tyan widiyak (mapping ekk)
                .block();//synchronous widiyata gannawa

        OrganizationDTO organizationDTO = webClient.get()
                .uri("http://localhost:8084/api/organization/"
                        + byEmployeeId.getOrganizationCode())
                .retrieve()
                .bodyToMono(OrganizationDTO.class)
                .block();

        EmployeeDTO employeeDTO = new EmployeeDTO(
                byEmployeeId.getId(),
                byEmployeeId.getFirstName(),
                byEmployeeId.getLastName(),
                byEmployeeId.getEmail(),
                byEmployeeId.getDepartmentCode(),
                byEmployeeId.getOrganizationCode()
        );

        return new APIResponseDTO(
                employeeDTO,
                block,
                organizationDTO
        );
    }

    public APIResponseDTO getDefaultDepartment(Long id ,Exception exception)  {

        LOGGER.info("Inside getDefaultDepartment method");

        Employee byEmployeeId = employeeRepository.findByEmployeeId(id);

        DepartmentDTO departmentDTO =new DepartmentDTO(
                0L,
                "Default department",
                "Default-001",
                "Development department"
        );

        OrganizationDTO organizationDTO = new OrganizationDTO(
                0L,
                "Default organization",
                "This is default organization",
                "Default-001",
                null
        );


        EmployeeDTO employeeDTO = new EmployeeDTO(
                byEmployeeId.getId(),
                byEmployeeId.getFirstName(),
                byEmployeeId.getLastName(),
                byEmployeeId.getEmail(),
                byEmployeeId.getDepartmentCode(),
                byEmployeeId.getOrganizationCode()
        );

        return new APIResponseDTO(
                employeeDTO,
                departmentDTO,
                organizationDTO
        );
    }


    //USE REST TEMPLATE TO CALL DEPARTMENT SERVICE
    /*    @Override
        public APIResponseDTO getEmployeeById(Long id) {
            Employee byEmployeeId = employeeRepository.findByEmployeeId(id);

            ResponseEntity<DepartmentDTO> forEntity = restTemplate.
                    getForEntity("http://localhost:8080/api/departments/"
                    + byEmployeeId.getDepartmentCode(), DepartmentDTO.class);

            DepartmentDTO body = forEntity.getBody();

            EmployeeDTO employeeDTO = new EmployeeDTO(
                    byEmployeeId.getId(),
                    byEmployeeId.getFirstName(),
                    byEmployeeId.getLastName(),
                    byEmployeeId.getEmail(),
                    byEmployeeId.getDepartmentCode()
            );

            return new APIResponseDTO(
                    employeeDTO,
                    body
            );
        }*/
}
