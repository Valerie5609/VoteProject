package com.valerie.voteproject;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author Valerie
 * @date 2025/11/11 -16:18
 */
//统一类型的返回响应类
@Data
//T---泛型类:任何引用类型（如 String、Integer、自定义对象等）
public class Result<T> {
    @Schema(description = "响应码")
    private int code;
    @Schema(description = "相应错误")
    private String msg;
    @Schema(description = "相应数据")
    private T data;

    public Result() {
    }

    public Result(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static <T>Result<T> ok(){
        return new Result<>(200,"success!");
    }

    public static <T>Result<T> ok(T data){
        return new Result<>(200,"success!",data);
    }

    public static <T>Result<T> warn(String msg){
        return new Result<>(201,msg);
    }

    public static <T>Result<T> fail(){
        return new Result<>(500,"failed");
    }

    public static <T>Result<T> fail(String msg){
        return new Result<>(500,msg);
    }

    public static <T> Result<T> error(int code, String msg,T t) {
        return new Result<>(code, msg, t);
    }

    public static <T>Result<T> exception(){
        return new Result<>(700,"服务器异常");
    }

    public static <T>Result<T> exception(String msg){
        return new Result<>(700,msg);
    }

    public static Result noLogin(){
        return new Result<>(501,"身份信息失效，请重新登录");
    }
}

