package com.example.point.mapper;

import java.util.List;

import com.example.point.dto.PointHistoryDTO;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PointHistoryMapper {
    List<PointHistoryDTO> findPointHistoryByMemberId(Long memberId);

}
