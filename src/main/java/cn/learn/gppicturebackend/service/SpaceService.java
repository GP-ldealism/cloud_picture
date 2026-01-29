package cn.learn.gpspacebackend.service;


import cn.learn.gppicturebackend.model.dto.space.SpaceAddRequest;
import cn.learn.gppicturebackend.model.dto.space.SpaceQueryRequest;
import cn.learn.gppicturebackend.model.entity.Space;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.vo.SpaceVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;

/**
* @author HeGuoping
* @description 针对表【space(空间)】的数据库操作Service
* @createDate 2026-01-26 22:19:23
*/
public interface SpaceService extends IService<Space> {

    /**
     * @Param space
     * @Param add
     * @Return void
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/26 22:28
     */
    void validSpace(Space space, boolean add);

    /**
     * @Param space
     * @Return void
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/26 22:29
     */
    void fillSpaceBySpaceLevel(Space space);
    

    /**
     * @Param spaceQueryRequest
     * @Return com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<cn.learn.gpspacebackend.model.entity.space>
     * @Description 获取空间查询对象
     * @Author He Guoping
     * @Date 2026/1/25 16:03
     */
    QueryWrapper<Space> getQueryWrapper(SpaceQueryRequest spaceQueryRequest);

    /**
     * @Param space
     * @Param request
     * @Return cn.learn.gppicturebackend.model.vo.SpaceVO
     * @Description 获取空间VO
     * @Author He Guoping
     * @Date 2026/1/26 22:44
     */
    SpaceVO getSpaceVO(Space space, HttpServletRequest request);

    /**
     * @Param spacePage
     * @Param request
     * @Return com.baomidou.mybatisplus.extension.plugins.pagination.Page<cn.learn.gpspacebackend.model.vo.spaceVO>
     * @Description 获取空间包装类分页
     * @Author He Guoping
     * @Date 2026/1/25 16:10
     */
    Page<SpaceVO> getSpaceVOPage(Page<Space> spacePage, HttpServletRequest request);

    /**
     * @Param spaceAddRequest
     * @Param loginUser
     * @Return long
     * @Description 创建空间
     * @Author He Guoping
     * @Date 2026/1/26 23:15
     */
    long addSpace(SpaceAddRequest spaceAddRequest, User loginUser);

    void checkSpaceAuth(User loginUser, Space space);

}
