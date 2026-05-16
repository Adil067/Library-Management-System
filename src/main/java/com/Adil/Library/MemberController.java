package com.Adil.Library;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberRepository memberRepo;

    // Get all members
    @GetMapping
    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }

    // Add a member
    @PostMapping
    public Member addMember(@RequestBody Member member) {
        if (memberRepo.existsById(member.getId() != null ? member.getId() : -1L)) {
            throw new RuntimeException("Member already exists!");
        }
        return memberRepo.save(member);
    }

    // Delete a member
    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable Long id) {
        if (memberRepo.existsById(id)) {
            memberRepo.deleteById(id);
            return "Member deleted successfully!";
        }
        return "Member not found!";
    }

    // Update member details
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable Long id, @RequestBody Member updatedMember) {
        if (memberRepo.existsById(id)) {
            updatedMember.setId(id);
            return memberRepo.save(updatedMember);
        }
        throw new RuntimeException("Member not found!");
    }
}