package cn.learn.gppicturebackend.mapper;

import cn.learn.gppicturebackend.model.entity.Space;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

/**
* @author HeGuoping
* @description 针对表【space(空间)】的数据库操作Mapper
* @createDate 2026-01-26 22:19:23
* @Entity cn.learn.gppicturebackend.model.entity.Space
*/
public interface SpaceMapper extends BaseMapper<Space> {

    @Select("select spaceType from space where `id` = #{userId};")
    Integer getTeamSpaceType(Long userId);
}




