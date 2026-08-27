package com.example.welfare.service;

import com.example.member.entity.Member;
import com.example.member.repository.MemberRepository;
import com.example.point.dto.PointHistoryDTO;
import com.example.point.mapper.PointHistoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor // 생성자를 안전하게 주입을 할수 있도록 사용하는 것 Null이면 안되는 필수 파이널 필드를 사용할 때 사용하는 것.
public class WelfareService {
  private final MemberRepository memberRepository; // 생성자 주입
  private final PointHistoryMapper pointHistoryMapper; // 생성자 주입

  @Transactional(readOnly = true)
  public Member getMemberInfo(Long memberId) {
    return memberRepository.findById(memberId)
        .orElseThrow(() -> new RuntimeException("회원을 찾을 수 없음"));
  }

  @Transactional(readOnly = true)
  public List<PointHistoryDTO> getPointHistory(Long memberId) {
    return pointHistoryMapper.findPointHistoryByMemberId(memberId);
  }
}