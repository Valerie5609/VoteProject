package com.valerie.voteproject.mapper;

import com.valerie.voteproject.domain.entity.VoteRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * <p>
 * 投票记录表 Mapper 接口
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Mapper
public interface VoteRecordMapper extends BaseMapper<VoteRecord> {

    @Select("SELECT COUNT(DISTINCT USER_ID) FROM SYS_VOTE_RECORD WHERE ACTIVITY_ID = #{activityId}")
    Long selectCountDistinctUserIdByActivityId(Integer activityId);

    /**
     * 查询活动【已投票的去重用户数】
     */
    Integer selectVotedUserCount(@Param("activityId") Integer activityId);
}
