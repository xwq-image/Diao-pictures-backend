package com.diao.diaopicturebacked.common;

import lombok.Data;

/**
 * @return
 */
@Data
public class PageRequest {

    private int current = 1;
    private int pageSize = 10;
    private String sortField;
    private String sortOrder = "descend";
}
