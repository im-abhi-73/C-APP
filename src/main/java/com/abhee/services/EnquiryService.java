package com.abhee.services;

import java.util.List;

import com.abhee.dto.DashboardDto;
import com.abhee.dto.EnquiryDto;

public interface EnquiryService {

	public DashboardDto getDashboardInfo(Integer counsellorId);

	public boolean upsertEnquiry(EnquiryDto enqDto, Integer counsellorId);

	public List<EnquiryDto> getEnquiries(Integer counsellorId);

	public List<EnquiryDto> filterEnqs(EnquiryDto filterDto, Integer counsellorId);

	public EnquiryDto getEnquiry(Integer enqId);
}