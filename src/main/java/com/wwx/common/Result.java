package com.wwx.common;

import lombok.Data;

@Data
public class Result {
    private Integer code;
    private String msg;
    private Object data;

    public static Result success(){
        Result r = new Result();
        r.code = 1;
        r.msg = "Success";
        return r;
    }

    public static Result success(Object datas){
        Result r = success();
        r.data = datas;
        return r;
    }

    public static Result error(String msg){
        Result r = new Result();
        r.code = 0;
        r.msg = msg;
        return r;
    }
}
