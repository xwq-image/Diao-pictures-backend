package com.diao.diaopicturebacked.exception;

import lombok.Getter;

/**
 * @return
 */
@Getter
public class BusinessExcepion extends RuntimeException{
    private final int code;

    public BusinessExcepion(int code,String message){
        super(message);
        this.code = code;
    }

    public BusinessExcepion(ErrorCode errorCode){
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    public BusinessExcepion(ErrorCode errorCode,String message){
        super(message);
        this.code = errorCode.getCode();
    }
}
