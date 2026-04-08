package com.valerie.voteproject.util.constant;

import lombok.Getter;

/**
 * @author Valerie
 * @date 2026/3/23 -17:11
 */
@Getter
public enum UserType {
    MANAGER(1,"普通管理员"),
    USER(2,"普通用户");

    private final Integer typeId;
    private final String typeName;

    UserType(Integer typeId, String typeName) {
        this.typeId = typeId;
        this.typeName = typeName;
    }
}
