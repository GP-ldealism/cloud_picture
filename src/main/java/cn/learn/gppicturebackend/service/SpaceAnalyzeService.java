package cn.learn.gppicturebackend.service;

import cn.learn.gppicturebackend.model.dto.space.analyze.*;
import cn.learn.gppicturebackend.model.entity.Space;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.vo.space.analyze.*;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @ClassName SpaceAnalyzeService
 * @Description TODO
 * @Author Guoping He
 * @Date 2026/1/29
 * @Version JDK17
 */
public interface SpaceAnalyzeService extends IService<Space> {
    /**
     * @Param spaceUsageAnalyzeRequest
     * @Param loginUser
     * @Return cn.learn.gppicturebackend.model.vo.space.analyze.SpaceUsageAnalyzeResponse
     * @Description 获取空间使用情况分析
     * @Author He Guoping
     * @Date 2026/1/29 17:27
     */
    SpaceUsageAnalyzeResponse getSpaceUsageAnalyze(SpaceUsageAnalyzeRequest spaceUsageAnalyzeRequest,
                                                   User loginUser);

    /**
     * @Param spaceCategoryAnalyzeRequest
     * @Param loginUser
     * @Return java.util.List<SpaceCategoryAnalyzeResponse>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:39
     */
    List<SpaceCategoryAnalyzeResponse> getSpaceCategoryAnalyze(SpaceCategoryAnalyzeRequest spaceCategoryAnalyzeRequest,
                                                               User loginUser);

    /**
     * @Param spaceTagAnalyzeRequest
     * @Param loginUser
     * @Return java.util.List<cn.learn.gppicturebackend.model.vo.space.analyze.SpaceTagAnalyzeResponse>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:44
     */
    List<SpaceTagAnalyzeResponse> getSpaceTagAnalyze(SpaceTagAnalyzeRequest spaceTagAnalyzeRequest,
                                                     User loginUser);

    /**
     * @Param spaceSizeAnalyzeRequest
     * @Param loginUser
     * @Return java.util.List<cn.learn.gppicturebackend.model.vo.space.analyze.SpaceSizeAnalyzeResponse>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:48
     */
    List<SpaceSizeAnalyzeResponse> getSpaceSizeAnalyze(SpaceSizeAnalyzeRequest spaceSizeAnalyzeRequest,
                                                       User loginUser);

    /**
     * @Param spaceUserAnalyzeRequest
     * @Param loginUser
     * @Return java.util.List<cn.learn.gppicturebackend.model.vo.space.analyze.SpaceUserAnalyzeResponse>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:52
     */
    List<SpaceUserAnalyzeResponse> getSpaceUserAnalyze(SpaceUserAnalyzeRequest spaceUserAnalyzeRequest,
                                                       User loginUser);

    /**
     * @Param spaceRankAnalyzeRequest
     * @Param loginUser
     * @Return java.util.List<cn.learn.gppicturebackend.model.entity.Space>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/29 17:53
     */
    List<Space> getSpaceRankAnalyze(SpaceRankAnalyzeRequest spaceRankAnalyzeRequest, User loginUser);
}
