package cn.learn.gppicturebackend.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName PictureReviewRequest
 * @Description TODO
 * @Author HeGuoping He
 * @Date 2026/1/25
 * @Version JDK17
 */
@Data
public class PictureReviewRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 状态：0-待审核, 1-通过, 2-拒绝
     */
    private Integer reviewStatus;

    /**
     * 审核信息
     */
    private String reviewMessage;


    private static final long serialVersionUID = 1L;
}

