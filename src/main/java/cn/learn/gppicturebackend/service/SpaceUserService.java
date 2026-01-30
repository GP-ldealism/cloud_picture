package cn.learn.gppicturebackend.service;

import cn.learn.gppicturebackend.model.dto.spaceuser.SpaceUserAddRequest;
import cn.learn.gppicturebackend.model.dto.spaceuser.SpaceUserQueryRequest;
import cn.learn.gppicturebackend.model.entity.SpaceUser;
import cn.learn.gppicturebackend.model.vo.SpaceUserVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @ClassName SpaceUserService
 * @Description TODO
 * @Author Guoping He
 * @Date 2026/1/29
 * @Version JDK17
 */
public interface SpaceUserService extends IService<SpaceUser> {

    /**
     * @Param spaceUser
     * @Param add
     * @Return void
     * @Description 检验空间用户
     * @Author He Guoping
     * @Date 2026/1/29 21:14
     */
    void validSpaceUser(SpaceUser spaceUser, boolean add);

    /**
     * @Param spaceUserAddRequest
     * @Return long
     * @Description 添加空间成员
     * @Author He Guoping
     * @Date 2026/1/29 21:14
     */
    long addSpaceUser(SpaceUserAddRequest spaceUserAddRequest);

    /**
     * @Param spaceUserQueryRequest
     * @Return com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<cn.learn.gppicturebackend.model.entity.SpaceUser>
     * @Description todo
     * @Author He Guoping
     * @Date 2026/1/29 21:14
     */
    QueryWrapper<SpaceUser> getQueryWrapper(SpaceUserQueryRequest spaceUserQueryRequest);

    /**
     * @Param spaceUser
     * @Param request
     * @Return cn.learn.gppicturebackend.model.vo.SpaceUserVO
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 21:15
     */
    SpaceUserVO getSpaceUserVO(SpaceUser spaceUser, HttpServletRequest request);

    /**
     * @Param spaceUserList
     * @Return java.util.List<cn.learn.gppicturebackend.model.vo.SpaceUserVO>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 21:15
     */
    List<SpaceUserVO> getSpaceUserVOList(List<SpaceUser> spaceUserList);

}
