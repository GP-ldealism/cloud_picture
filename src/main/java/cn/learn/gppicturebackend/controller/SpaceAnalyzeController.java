package cn.learn.gppicturebackend.controller;

import cn.learn.gppicturebackend.common.BaseResponse;
import cn.learn.gppicturebackend.common.ResultUtils;
import cn.learn.gppicturebackend.exception.ErrorCode;
import cn.learn.gppicturebackend.exception.ThrowUtils;
import cn.learn.gppicturebackend.model.dto.space.analyze.*;
import cn.learn.gppicturebackend.model.entity.Space;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.vo.space.analyze.*;
import cn.learn.gppicturebackend.service.SpaceAnalyzeService;
import cn.learn.gppicturebackend.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/space/analyze")
public class SpaceAnalyzeController {

    @Resource
    private SpaceAnalyzeService spaceAnalyzeService;

    @Resource
    private UserService userService;

    /**
     * @Param spaceUsageAnalyzeRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<cn.learn.gppicturebackend.model.vo.space.analyze.SpaceUsageAnalyzeResponse>
     * @Description 获取空间使用状态
     * @Author He Guoping
     * @Date 2026/1/29 17:33
     */
    @PostMapping("/usage")
    public BaseResponse<SpaceUsageAnalyzeResponse> getSpaceUsageAnalyze(
            @RequestBody SpaceUsageAnalyzeRequest spaceUsageAnalyzeRequest,
            HttpServletRequest request
    ) {
        ThrowUtils.throwIf(spaceUsageAnalyzeRequest == null, ErrorCode.PARAMS_ERROR);
        User loginUser = userService.getLoginUser(request);
        SpaceUsageAnalyzeResponse spaceUsageAnalyze = spaceAnalyzeService.getSpaceUsageAnalyze(spaceUsageAnalyzeRequest, loginUser);
        return ResultUtils.success(spaceUsageAnalyze);
    }

    /**
     * @Param spaceCategoryAnalyzeRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.util.List < cn.learn.gppicturebackend.model.vo.space.analyze.SpaceCategoryAnalyzeResponse>>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:43
     */
    @PostMapping("/category")
    public BaseResponse<List<SpaceCategoryAnalyzeResponse>> getSpaceCategoryAnalyze(@RequestBody SpaceCategoryAnalyzeRequest spaceCategoryAnalyzeRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(spaceCategoryAnalyzeRequest == null, ErrorCode.PARAMS_ERROR);
        User loginUser = userService.getLoginUser(request);
        List<SpaceCategoryAnalyzeResponse> resultList = spaceAnalyzeService.getSpaceCategoryAnalyze(spaceCategoryAnalyzeRequest, loginUser);
        return ResultUtils.success(resultList);
    }

    /**
     * @Param spaceTagAnalyzeRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.util.List < SpaceTagAnalyzeResponse>>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:45
     */
    @PostMapping("/tag")
    public BaseResponse<List<SpaceTagAnalyzeResponse>> getSpaceTagAnalyze(@RequestBody SpaceTagAnalyzeRequest spaceTagAnalyzeRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(spaceTagAnalyzeRequest == null, ErrorCode.PARAMS_ERROR);
        User loginUser = userService.getLoginUser(request);
        List<SpaceTagAnalyzeResponse> resultList = spaceAnalyzeService.getSpaceTagAnalyze(spaceTagAnalyzeRequest, loginUser);
        return ResultUtils.success(resultList);
    }

    /**
     * @Param spaceSizeAnalyzeRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.util.List < SpaceSizeAnalyzeResponse>>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:48
     */
    @PostMapping("/size")
    public BaseResponse<List<SpaceSizeAnalyzeResponse>> getSpaceSizeAnalyze(@RequestBody SpaceSizeAnalyzeRequest spaceSizeAnalyzeRequest,
                                                                            HttpServletRequest request) {
        ThrowUtils.throwIf(spaceSizeAnalyzeRequest == null, ErrorCode.PARAMS_ERROR);
        User loginUser = userService.getLoginUser(request);
        List<SpaceSizeAnalyzeResponse> resultList = spaceAnalyzeService.getSpaceSizeAnalyze(spaceSizeAnalyzeRequest, loginUser);
        return ResultUtils.success(resultList);
    }

    /**
     * @Param spaceUserAnalyzeRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.util.List < SpaceUserAnalyzeResponse>>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:52
     */
    @PostMapping("/user")
    public BaseResponse<List<SpaceUserAnalyzeResponse>> getSpaceUserAnalyze(@RequestBody SpaceUserAnalyzeRequest spaceUserAnalyzeRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(spaceUserAnalyzeRequest == null, ErrorCode.PARAMS_ERROR);
        User loginUser = userService.getLoginUser(request);
        List<SpaceUserAnalyzeResponse> resultList = spaceAnalyzeService.getSpaceUserAnalyze(spaceUserAnalyzeRequest, loginUser);
        return ResultUtils.success(resultList);
    }

    /**
     * @Param spaceRankAnalyzeRequest
     * @Param request
     * @Return cn.learn.gppicturebackend.common.BaseResponse<java.util.List < Space>>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:54
     */
    @PostMapping("/rank")
    public BaseResponse<List<Space>> getSpaceRankAnalyze(@RequestBody SpaceRankAnalyzeRequest spaceRankAnalyzeRequest, HttpServletRequest request) {
        ThrowUtils.throwIf(spaceRankAnalyzeRequest == null, ErrorCode.PARAMS_ERROR);
        User loginUser = userService.getLoginUser(request);
        List<Space> resultList = spaceAnalyzeService.getSpaceRankAnalyze(spaceRankAnalyzeRequest, loginUser);
        return ResultUtils.success(resultList);
    }


}
