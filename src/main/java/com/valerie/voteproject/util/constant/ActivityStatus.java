package com.valerie.voteproject.util.constant;

import lombok.Getter;
import lombok.Setter;

/**
 * @author Valerie
 * @date 2026/4/7 -16:02
 */
@Getter
public enum ActivityStatus {
    CAOGAO(0,"草稿"),
    DAIFABU(1,"待发布"),
    JINXINGZHONG(1,"进行中"),
    YIJIESHU(1,"已结束");

    private final Integer statusId;
    private final String statusName;

    ActivityStatus(Integer statusId, String statusName) {
        this.statusId = statusId;
        this.statusName = statusName;
    }
}
