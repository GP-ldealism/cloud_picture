package cn.learn.gppicturebackend.service;

import cn.learn.gppicturebackend.model.dto.user.UserQueryRequest;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.vo.LoginUserVO;
import cn.learn.gppicturebackend.model.vo.UserVO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* @author HeGuoping
* @description 针对表【user(用户)】的数据库操作Service
* @createDate 2026-01-01 20:43:41
*/
public interface UserService extends IService<User> {
    /**
     * @Param userAccount
     * @Param userPassword
     * @Param checkPassword
     * @Return long
     * @Description 用户注册
     * @Author He Guoping
     * @Date 2026/1/1 21:13
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);


    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * @Param userPassword
     * @Return java.lang.String
     * @Description 密码加密
     * @Author He Guoping
     * @Date 2026/1/1 21:48
     */
    String getEncryptedPassword(String userPassword);

    /**
     * @Param request
     * @Return cn.learn.gppicturebackend.model.entity.User
     * @Description 获取当前登录用户
     * @Author He Guoping
     * @Date 2026/1/24 22:57
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * @Param user
     * @Return cn.learn.gppicturebackend.model.vo.LoginUserVO
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/24 22:57
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * @Param request
     * @Return cn.learn.gppicturebackend.model.entity.User
     * @Description 用户注销
     * @Author He Guoping
     * @Date 2026/1/24 23:06
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * @Param user
     * @Return cn.learn.gppicturebackend.model.vo.UserVO
     * @Description 获取脱敏后的用户信息
     * @Author He Guoping
     * @Date 2026/1/24 23:44
     */
    UserVO getUserVO(User user);

    /**
     * @Param userList
     * @Return java.util.List<cn.learn.gppicturebackend.model.vo.UserVO>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/24 23:45
     */
    List<UserVO> getUserVOList(List<User> userList);
    /**
     * @Param userQueryRequest
     * @Return com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<cn.learn.gppicturebackend.model.entity.User>
     * @Description 获取查询条件
     * @Author He Guoping
     * @Date 2026/1/24 23:51
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

    /**
     * @Param user
     * @Return boolean
     * @Description 是否为管理员
     * @Author He Guoping
     * @Date 2026/1/25 15:57
     */
    boolean isAdmin(User user);
}
