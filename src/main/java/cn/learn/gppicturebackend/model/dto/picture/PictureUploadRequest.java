package cn.learn.gppicturebackend.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName PictureUploadRequest
 * @Description TODO
 * @Author HeGuoping He
 * @Date 2026/1/25
 * @Version JDK17
 */
@Data
public class PictureUploadRequest implements Serializable {

    private static final long serialVersionUID = -252964872981278048L;
    // 图片id
    private Long id;

}
