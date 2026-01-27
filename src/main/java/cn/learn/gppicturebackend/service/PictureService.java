package cn.learn.gppicturebackend.service;

import cn.learn.gppicturebackend.model.dto.picture.*;
import cn.learn.gppicturebackend.model.entity.Picture;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.vo.PictureVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

/**
* @author HeGuoping
* @description 针对表【picture(图片)】的数据库操作Service
* @createDate 2026-01-25 14:39:08
*/
public interface PictureService extends IService<Picture> {

    /**
     * @Param multipartFile
     * @Param pictureUploadRequest
     * @Param loginUser
     * @Return cn.learn.gppicturebackend.model.vo.PictureVO
     * @Description 上传图片
     * @Author He Guoping
     * @Date 2026/1/25 15:33
     */
    PictureVO uploadPicture(Object inputSource,
                            PictureUploadRequest pictureUploadRequest,
                            User loginUser);

    /**
     * @Param pictureQueryRequest
     * @Return com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<cn.learn.gppicturebackend.model.entity.Picture>
     * @Description 获取图片查询对象
     * @Author He Guoping
     * @Date 2026/1/25 16:03
     */
    QueryWrapper<Picture> getQueryWrapper(PictureQueryRequest pictureQueryRequest);

    PictureVO getPictureVO(Picture picture, HttpServletRequest request);

    /**
     * @Param picturePage
     * @Param request
     * @Return com.baomidou.mybatisplus.extension.plugins.pagination.Page<cn.learn.gppicturebackend.model.vo.PictureVO>
     * @Description 获取图片包装类
     * @Author He Guoping
     * @Date 2026/1/25 16:10
     */
    Page<PictureVO> getPictureVOPage(Page<Picture> picturePage, HttpServletRequest request);


    void validPicture(Picture picture);

    /**
     * @Param pictureReviewRequest
     * @Param loginUser
     * @Return void
     * @Description 图片审核
     * @Author He Guoping
     * @Date 2026/1/25 21:00
     */
    void doPictureReview(PictureReviewRequest pictureReviewRequest, User loginUser);

    void fillReviewParams(Picture picture, User loginUser);

    /**
     * @Param pictureUploadByBatchRequest
     * @Param loginUser
     * @Return java.lang.Integer 创建成功的图片数量
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/26 16:32
     */
    Integer uploadPictureByBatch(PictureUploadByBatchRequest pictureUploadByBatchRequest, User loginUser);


    /**
     * @Param oldPicture
     * @Return void
     * @Description TODO 清理图片文件
     * @Author He Guoping
     * @Date 2026/1/26 21:44
     */
    void clearPictureFile(Picture oldPicture);

    /**
     * @Param loginUser
     * @Param picture
     * @Return void
     * @Description 检验空间图片权限
     * @Author He Guoping
     * @Date 2026/1/26 23:45
     */
    void checkPictureAuth(User loginUser, Picture picture);

    /**
     * @Param pictureId
     * @Param loginUser
     * @Return void
     * @Description TODO 删除图片
     * @Author He Guoping
     * @Date 2026/1/26 23:48
     */
    void deletePicture(long pictureId, User loginUser);

    /**
     * @Param pictureEditRequest
     * @Param loginUser
     * @Return void
     * @Description TODO 编辑图片
     * @Author He Guoping
     * @Date 2026/1/26 23:54
     */
    void editPicture(PictureEditRequest pictureEditRequest, User loginUser);
}
