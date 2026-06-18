package com.voting.service;

import com.voting.model.Candidate;
import com.voting.model.User;
import com.voting.repository.CandidateRepository;
import com.voting.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VoteService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    @Transactional
    public void castVote(Long userId, Long candidateId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.isVoted()) {
            throw new RuntimeException("User has already voted");
        }

        Candidate candidate = candidateRepository.findById(candidateId)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        candidate.setVotes(candidate.getVotes() + 1);
        user.setVoted(true);

        candidateRepository.save(candidate);
        userRepository.save(user);
    }

    public List<Candidate> getResults() {
        return candidateRepository.findAll();
    }

    public void addCandidate(Candidate candidate) {
        candidateRepository.save(candidate);
    }

    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}
