
package com.proj.human_resource_management_system.service;

import com.proj.human_resource_management_system.dto.CandidateRequest;
import com.proj.human_resource_management_system.dto.CandidateResponse;

import java.util.List;

public interface CandidateService {

    CandidateResponse createCandidate(CandidateRequest request);

    List<CandidateResponse> getAllCandidates();

    CandidateResponse getCandidateById(Long id);

    CandidateResponse updateCandidate(Long id, CandidateRequest request);

    void deleteCandidate(Long id);
}
