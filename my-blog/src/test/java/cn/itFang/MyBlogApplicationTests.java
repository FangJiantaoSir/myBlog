package cn.itFang;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.beans.factory.annotation.Autowired;
import cn.itFang.mapper.user.SysUserMapper;
import pojo.system.SysUser;
import java.util.List;

@SpringBootTest
class MyBlogApplicationTests {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Test
    void contextLoads() {
        List<SysUser> users = sysUserMapper.findByKeyword("");
        System.out.println("=== USER DATABASE START ===");
        if (users != null) {
            for (SysUser u : users) {
                System.out.println("ID: " + u.getId() + ", Username: " + u.getUserName() + ", Name: " + u.getName() + ", Password: " + u.getPassword() + ", Status: " + u.getStatus());
            }
        }
        System.out.println("=== USER DATABASE END ===");
    }

}
