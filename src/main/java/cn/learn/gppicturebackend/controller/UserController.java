package cn.learn.gppicturebackend.controller;

import cn.learn.gppicturebackend.annotation.AuthCheck;
import cn.learn.gppicturebackend.common.BaseResponse;
import cn.learn.gppicturebackend.common.DeleteRequest;
import cn.learn.gppicturebackend.common.ResultUtils;
import cn.learn.gppicturebackend.constant.UserConstant;
import cn.learn.gppicturebackend.exception.BusinessException;
import cn.learn.gppicturebackend.exception.ErrorCode;
import cn.learn.gppicturebackend.exception.ThrowUtils;
import cn.learn.gppicturebackend.model.dto.picture.SearchPictureByColorRequest;
import cn.learn.gppicturebackend.model.dto.user.*;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.vo.LoginUserVO;
import cn.learn.gppicturebackend.model.vo.PictureVO;
import cn.learn.gppicturebackend.model.vo.UserVO;
import cn.learn.gppicturebackend.service.UserService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @ClassName UserController
 * @Description TODO
 * @Author He Guoping
 * @Date 2026/1/1 21:37
 * @Version JDK17
 */
@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Resource
    private UserService userService;

    /**
     * @Param userRegisterRequest
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.lang.Long>
     * @Description 用户注册
     * @Author He Guoping
     * @Date 2026/1/24 23:29
     */
    @PostMapping("register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        ThrowUtils.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR);
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        long result = userService.userRegister(userAccount, userPassword, checkPassword);
        return ResultUtils.success(result);
    }

    /**
     * @Param userLoginRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<LoginUserVO>
     * @Description 用户登录
     * @Author He Guoping
     * @Date 2026/1/1 22:30
     */
    @PostMapping("/login")
    public BaseResponse<LoginUserVO> userLogin(@RequestBody UserLoginRequest userLoginRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(userLoginRequest == null, ErrorCode.PARAMS_ERROR);
        String userAccount = userLoginRequest.getUserAccount();
        String userPassword = userLoginRequest.getUserPassword();
        LoginUserVO loginUserVO = userService.userLogin(userAccount, userPassword, request);
//        log.info("---------" + userAccount);
        return ResultUtils.success(loginUserVO);
    }

    /**
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<cn.learn.gppicturebackend.model.vo.LoginUserVO>
     * @Description 获取当前用户
     * @Author He Guoping
     * @Date 2026/1/24 23:04
     */
    @GetMapping("/get/login")
    public BaseResponse<LoginUserVO> getLoginUser(HttpServletRequest request) {
        User loginUser = userService.getLoginUser(request);
        return ResultUtils.success(userService.getLoginUserVO(loginUser));
    }

    /**
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.lang.Boolean>
     * @Description 用户注销
     * @Author He Guoping
     * @Date 2026/1/24 23:12
     */
    @PostMapping("/logout")
    public BaseResponse<Boolean> userLogout(HttpServletRequest request) {
        ThrowUtils.throwIf(request == null, ErrorCode.PARAMS_ERROR);
        boolean result = userService.userLogout(request);
        return ResultUtils.success(true);
    }

    /**
     * @Param userAddRequest
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.lang.Long>
     * @Description 创建用户
     * @Author He Guoping
     * @Date 2026/1/25 0:00
     */
    @PostMapping("/add")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Long> addUser(@RequestBody UserAddRequest userAddRequest) {
        ThrowUtils.throwIf(userAddRequest == null, ErrorCode.PARAMS_ERROR);
        User user = new User();
        BeanUtils.copyProperties(userAddRequest, user);
        // 填充默认值
        final String DEFAULT_PASSWORD = "12345678";
        String encryptedPassword = userService.getEncryptedPassword(DEFAULT_PASSWORD);
        user.setUserPassword(encryptedPassword);
        // 插入数据库
        boolean result = userService.save(user);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(user.getId());
    }

    /**
     * @Param id
     * @Return cn.learn.gppicturebackend.common.BaseResponse<cn.learn.gppicturebackend.model.entity.User>
     * @Description 仅管理员权限，根据id获取用户
     * @Author He Guoping
     * @Date 2026/1/25 0:07
     */
    @GetMapping("/get")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<User> getUserById(long id) {
        ThrowUtils.throwIf(id <= 0, ErrorCode.PARAMS_ERROR);
        User user = userService.getById(id);
        ThrowUtils.throwIf(user == null, ErrorCode.NOT_FOUND_ERROR);
        return ResultUtils.success(user);
    }

    /**
     * @Param id
     * @Return cn.learn.gppicturebackend.common.BaseResponse<cn.learn.gppicturebackend.model.vo.UserVO>
     * @Description 根据id获取用户视图
     * @Author He Guoping
     * @Date 2026/1/25 0:09
     */
    @GetMapping("/get/vo")
    public BaseResponse<UserVO> getUserVOById(long id) {
        BaseResponse<User> response = getUserById(id);
        User user = response.getData();
        return ResultUtils.success(userService.getUserVO(user));
    }



    /**
     * @Param deleteRequest
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.lang.Boolean>
     * @Description 删除用户
     * @Author He Guoping
     * @Date 2026/1/25 0:12
     */
    @PostMapping("/delete")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> deleteUser(@RequestBody DeleteRequest deleteRequest) {
        if (deleteRequest == null || deleteRequest.getId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        boolean b = userService.removeById(deleteRequest.getId());
        return ResultUtils.success(b);
    }

    /**
     * @Param userUpdateRequest
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.lang.Boolean>
     * @Description 更新用户
     * @Author He Guoping
     * @Date 2026/1/25 0:12
     */
    @PostMapping("/update")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Boolean> updateUser(@RequestBody UserUpdateRequest userUpdateRequest) {
        if (userUpdateRequest == null || userUpdateRequest.getId() == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User user = new User();
        BeanUtils.copyProperties(userUpdateRequest, user);
        boolean result = userService.updateById(user);
        ThrowUtils.throwIf(!result, ErrorCode.OPERATION_ERROR);
        return ResultUtils.success(true);
    }

    /**
     * @Param userQueryRequest
     * @Return cn.learn.gppicturebackend.common.BaseResponse<Page < UserVO>>
     * @Description 分页获取用户封装列表（仅管理员）
     * @Author He Guoping
     * @Date 2026/1/25 0:12
     */
    @PostMapping("/list/page/vo")
    @AuthCheck(mustRole = UserConstant.ADMIN_ROLE)
    public BaseResponse<Page<UserVO>> listUserVOByPage(@RequestBody UserQueryRequest userQueryRequest) {
        ThrowUtils.throwIf(userQueryRequest == null, ErrorCode.PARAMS_ERROR);
        int current = userQueryRequest.getCurrent();
        int pageSize = userQueryRequest.getPageSize();
        Page<User> userPage = userService.page(new Page<>(current, pageSize),
                userService.getQueryWrapper(userQueryRequest));
        Page<UserVO> userVOPage = new Page<>(current, pageSize, userPage.getTotal());
        List<UserVO> userVOList = userService.getUserVOList(userPage.getRecords());
        userVOPage.setRecords(userVOList);
        return ResultUtils.success(userVOPage);
    }

}
