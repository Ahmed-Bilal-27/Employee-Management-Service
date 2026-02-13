package com.ems.department_service.dto;

import java.io.Serializable;

public record DepartmentDTO(
	    Long id,
	    String departmentName,
	    String departmentDescription,
	    String departmentCode
	) implements Serializable {}
