package com.valerie.voteproject.service.impl;

import com.valerie.voteproject.domain.entity.Candidate;
import com.valerie.voteproject.mapper.CandidateMapper;
import com.valerie.voteproject.service.CandidateService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 候选人表 服务实现类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Service
public class CandidateServiceImpl extends ServiceImpl<CandidateMapper, Candidate> implements CandidateService {

}
