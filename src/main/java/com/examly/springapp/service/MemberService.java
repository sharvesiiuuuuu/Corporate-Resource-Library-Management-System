package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberService {

    private final MemberRepo repo;

    public MemberService(MemberRepo repo) {
        this.repo = repo;
    }

    public Member save(Member member) {
        return repo.save(member);
    }

    public List<Member> getAll() {
        return repo.findAll();
    }

    public Optional<Member> getById(Long id) {
        return repo.findById(id);
    }

    public List<Member> getByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    public List<Member> getByEmail(String email) {
        return repo.findByEmail(email);
    }
}