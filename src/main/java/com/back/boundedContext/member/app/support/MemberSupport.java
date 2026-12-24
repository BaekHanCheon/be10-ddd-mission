package com.back.boundedContext.member.app.support;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.out.MemberRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberSupport {

  private final MemberRepository memberRepository;

  public long count() {
    return memberRepository.count();
  }

  public Optional<Member> findById(int id) {
    return memberRepository.findById(id);
  }
}
