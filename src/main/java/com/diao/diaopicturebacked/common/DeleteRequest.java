package com.diao.diaopicturebacked.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @return
 */
@Data
public class DeleteRequest implements Serializable {

    private Long id;

    private static final long serialVersionUID = 1L;

}
