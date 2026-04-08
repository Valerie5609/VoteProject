package com.valerie.voteproject.service.impl;

import com.valerie.voteproject.domain.entity.VoteRecord;
import com.valerie.voteproject.mapper.VoteRecordMapper;
import com.valerie.voteproject.service.VoteRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 投票记录表 服务实现类
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Service
public class VoteRecordServiceImpl extends ServiceImpl<VoteRecordMapper, VoteRecord> implements VoteRecordService {

}
