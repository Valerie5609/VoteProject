package com.valerie.voteproject.mapper;

import com.valerie.voteproject.domain.entity.Activity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import lombok.Setter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * <p>
 * 活动表 Mapper 接口
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Mapper
public interface ActivityMapper extends BaseMapper<Activity> {
    @Select("<script>SELECT count(*) FROM SYS_GROUP WHERE IS_DELETE !=1 " +
            "AND ACTIVITY_ID = #{activityId}</script>")
    Integer getApplicantsNum(Integer activityId);

    @Select("<script>SELECT count(*) FROM SYS_ACTIVITY WHERE IS_DELETE !=1 " +
            "AND ACTIVITY_ID = #{activityId} " +
            "AND USER_ID = #{userId}</script>")
    Integer getUserNum(Integer activityId,Integer userId);
}
