package com.example.shop.controller;

import com.example.shop.entity.Member;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.shop.repository.MemberRepository;



@RestController
@RequestMapping("/api/members")
public class MemberController {

  private MemberRepository memberRepo;

  public MemberController(MemberRepository memberRepo){
    this.memberRepo=memberRepo;
  }

  @GetMapping
  public List<Member> getAll() {
      return memberRepo.findAll();
  }


  @GetMapping("/{id}")
  public Member getMethodName(@PathVariable Long id) {
      return memberRepo.findById(id)
        .orElseThrow(()->new ResponseStatusException(
          HttpStatus.NOT_FOUND,"找不到商品"
        ));
  }
  
  
  
}
