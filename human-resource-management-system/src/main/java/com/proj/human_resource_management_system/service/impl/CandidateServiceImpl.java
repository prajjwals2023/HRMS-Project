
package com.proj.human_resource_management_system.service.impl;

import com.proj.human_resource_management_system.dto.CandidateRequest;
import com.proj.human_resource_management_system.dto.CandidateResponse;
import com.proj.human_resource_management_system.entity.Candidate;
import com.proj.human_resource_management_system.repository.CandidateRepository;
import com.proj.human_resource_management_system.service.CandidateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CandidateServiceImpl implements CandidateService {

    private final CandidateRepository candidateRepository;

    @Override
    public CandidateResponse createCandidate(CandidateRequest request) {

        if (candidateRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Candidate email already exists");
        }

        Candidate candidate = new Candidate();
        mapRequest(candidate, request);

        return mapResponse(candidateRepository.save(candidate));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CandidateResponse> getAllCandidates() {
        return candidateRepository.findAll()
                .stream()
                .map(this::mapResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CandidateResponse getCandidateById(Long id) {
        return mapResponse(findCandidate(id));
    }

    @Override
    public CandidateResponse updateCandidate(Long id, CandidateRequest request) {

        Candidate candidate = findCandidate(id);

        candidateRepository.findByEmail(request.getEmail())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new RuntimeException("Email already used by another candidate");
                });

        mapRequest(candidate, request);

        return mapResponse(candidateRepository.save(candidate));
    }

    @Override
    public void deleteCandidate(Long id) {
        candidateRepository.delete(findCandidate(id));
    }

    private Candidate findCandidate(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found with id: " + id));
    }

    private void mapRequest(Candidate candidate, CandidateRequest request) {
        candidate.setFullName(request.getFullName());
        candidate.setEmail(request.getEmail());
        candidate.setPhone(request.getPhone());
        candidate.setResumeUrl(request.getResumeUrl());
        candidate.setSkills(request.getSkills());
        candidate.setExperienceYears(request.getExperienceYears());
        candidate.setCurrentCompany(request.getCurrentCompany());
        candidate.setHighestQualification(request.getHighestQualification());
    }

    private CandidateResponse mapResponse(Candidate candidate) {
        return CandidateResponse.builder()
                .id(candidate.getId())
                .fullName(candidate.getFullName())
                .email(candidate.getEmail())
                .phone(candidate.getPhone())
                .resumeUrl(candidate.getResumeUrl())
                .skills(candidate.getSkills())
                .experienceYears(candidate.getExperienceYears())
                .currentCompany(candidate.getCurrentCompany())
                .highestQualification(candidate.getHighestQualification())
                .createdAt(candidate.getCreatedAt())
                .build();
    }
}
