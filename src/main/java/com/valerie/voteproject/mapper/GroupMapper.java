package com.valerie.voteproject.mapper;

import com.valerie.voteproject.domain.entity.Group;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 分组表 Mapper 接口
 * </p>
 *
 * @author Valerie
 * @since 2026-3-22
 */
@Mapper
public interface GroupMapper extends BaseMapper<Group> {

}
