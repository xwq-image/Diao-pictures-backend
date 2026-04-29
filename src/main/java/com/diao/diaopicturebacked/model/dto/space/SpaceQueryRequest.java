package com.diao.diaopicturebacked.model.dto.space;

import com.diao.diaopicturebacked.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@EqualsAndHashCode(callSuper = true)
@Data
public class SpaceQueryRequest extends PageRequest implements Serializable {

    private Long id;

    private Long userId;

    private String spaceName;

    private Integer spaceLevel;

    private static final long serialVersionUID = 1L;
}
