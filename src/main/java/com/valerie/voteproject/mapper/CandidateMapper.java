package com.valerie.voteproject.mapper;

import com.valerie.voteproject.domain.entity.Candidate;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 候选人表 Mapper 接口
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Mapper
public interface CandidateMapper extends BaseMapper<Candidate> {
    @Select("<script>SELECT count(*) FROM SYS_VOTE_RECORD WHERE ACTIVITY_ID = #{activityId} " +
            "AND CID = #{cid}</script>")
    Integer getApplicantsNum(Integer activityId,Integer cid);
}
