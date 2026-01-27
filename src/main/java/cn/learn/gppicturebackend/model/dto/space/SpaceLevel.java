package cn.learn.gppicturebackend.model.dto.space;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @ClassName SpaceLevel
 * @Description TODO 空间级别
 * @Author HeGuoping He
 * @Date 2026/1/27
 * @Version JDK17
 */
@Data
@AllArgsConstructor
public class SpaceLevel {

    private int value;

    private String text;

    private long maxCount;

    private long maxSize;
}

