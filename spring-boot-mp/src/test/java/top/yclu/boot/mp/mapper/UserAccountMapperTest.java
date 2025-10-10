package top.yclu.boot.mp.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import top.yclu.boot.mp.entity.UserAccount;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class UserAccountMapperTest
{
    @Resource
    private UserAccountMapper userAccountMapper;

    @Test
    void testSelectById() {
        UserAccount userAccount = userAccountMapper.selectById(1);
        assertEquals("zhang_san", userAccount.getUsername());
    }

    @Test
    void testSelectCount() {
        Wrapper<UserAccount> wrapper = new QueryWrapper<>();
        Long count = userAccountMapper.selectCount(wrapper);
        assertEquals(51, count);
    }

    @Test
    void testInsert() {
        UserAccount userAccount = new UserAccount();
        userAccount.setUsername("lyc");
        userAccount.setNickname("lyc");
        userAccount.setEmail("1527095504@qq.com");
        userAccount.setPhone("12345678901");
//        userAccount.setStatus(true);
//        userAccount.setDeleted(false);
        userAccount.setCreateTime(LocalDateTime.now());
        userAccount.setUpdateTime(LocalDateTime.now());
        int row = userAccountMapper.insert(userAccount);
        assertEquals(1, row);
    }
}