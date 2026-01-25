package cn.learn.gppicturebackend;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RandomUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest(properties = {"spring.profiles.active=local"})
//@RunWith(SpringRunner.class)
@Slf4j
class GpPictureBackendApplicationTests {

    @Test
    public void contextLoads() {
    }

    @Test
    public void testFileDate() {
        log.debug("filename: " + String.format("%s_%s.", DateUtil.formatDate(new Date()), RandomUtil.randomString(16)));
        System.out.println("filename: " + String.format("%s_%s.", DateUtil.formatDate(new Date()), RandomUtil.randomString(16)));
    }


}
