package com.diao.diaopicturebacked.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.diao.diaopicturebacked.model.dto.picture.PictureQueryRequest;
import com.diao.diaopicturebacked.model.dto.picture.PictureReviewRequest;
import com.diao.diaopicturebacked.model.dto.picture.PictureUploadByBatchRequest;
import com.diao.diaopicturebacked.model.dto.picture.PictureUploadRequest;
import com.diao.diaopicturebacked.model.entitty.Picture;
import com.baomidou.mybatisplus.extension.service.IService;
import com.diao.diaopicturebacked.model.entitty.User;
import com.diao.diaopicturebacked.model.vo.PictureVO;

import javax.servlet.http.HttpServletRequest;

public interface PictureService extends IService<Picture> {

    PictureVO uploadPicture(Object inputSource, PictureUploadRequest pictureUploadRequest, User loginUser);

    QueryWrapper<Picture> getQueryWrapper(PictureQueryRequest pictureQueryRequest);

    PictureVO getPictureVO(Picture picture, HttpServletRequest request);

    Page<PictureVO> getPictureVOPage(Page<Picture> picturePage, HttpServletRequest request);

    void validPicture(Picture picture);

    void doPictureReview(PictureReviewRequest pictureReviewRequest, User loginUser);

    void fillReviewParams(Picture picture, User loginUser);

    Integer uploadPictureByBatch(PictureUploadByBatchRequest pictureUploadByBatchRequest, User loginUser);

    void deletePicture(long pictureId, User loginUser);

    void editPicture(com.diao.diaopicturebacked.model.dto.picture.PictureEditRequest pictureEditRequest, User loginUser);

    void checkPictureAuth(User loginUser, Picture picture);

    void clearPictureFile(Picture oldPicture);
}
