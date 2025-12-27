package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Member> add(@RequestBody Member member) {
        return new ResponseEntity<>(service.save(member), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Member> member = service.getById(id);
        return member.isPresent()
                ? ResponseEntity.ok(member.get())
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Member member) {
        Optional<Member> existing = service.getById(id);
        if (!existing.isPresent()) return ResponseEntity.notFound().build();
        member.setMemberId(id);
        return ResponseEntity.ok(service.save(member));
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getByPhone(@PathVariable String phone) {
        List<Member> members = service.getByPhone(phone);
        if (members.isEmpty())
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No member found with phone: " + phone);
        return ResponseEntity.ok(members);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Member>> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(service.getByEmail(email));
    }
}   