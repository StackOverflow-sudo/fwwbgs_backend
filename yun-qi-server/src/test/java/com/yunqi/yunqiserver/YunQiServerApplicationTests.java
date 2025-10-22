package com.yunqi.yunqiserver;

import com.yunqi.yunqiserver.domain.User;
import com.yunqi.yunqiserver.mapper.BqCommentMapper;
import com.yunqi.yunqiserver.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class YunQiServerApplicationTests {
	@Autowired
	private UserMapper userMapper;
	@Autowired
	BqCommentMapper bqCommentMapper;
	@Test
	void contextLoads() {
	}
	@Test public void findAll(){
		System.out.println(bqCommentMapper.selectDep("**"));
	}

}
