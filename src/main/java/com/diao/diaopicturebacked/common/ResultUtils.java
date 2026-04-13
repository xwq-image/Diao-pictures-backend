package com.diao.diaopicturebacked.common;

import com.diao.diaopicturebacked.exception.ErrorCode;

/**
 * @return
 */
public  class ResultUtils{
    public static <T> BaseResponse success(T data){
        return new BaseResponse(0,data);
    }

    public static <T> BaseResponse error(ErrorCode errorCode){
        return new BaseResponse(errorCode);
    }
    public static <T> BaseResponse error(ErrorCode errorCode,String message){
        return new BaseResponse(errorCode.getCode(),message,null);
    }
    public static <T> BaseResponse error(int code,String message){
        return new BaseResponse(code,message,null);
    }
}
