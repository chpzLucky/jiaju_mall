package com.chpz.furnis.test;

import com.chpz.furnis.entity.Member;
import com.chpz.furnis.service.MemberService;
import com.chpz.furnis.service.impl.MemberServiceImpl;
import org.junit.jupiter.api.Test;

public class MemberServiceTest {
    private MemberService memberService = new MemberServiceImpl();

    @Test
    public void testRegisterMember() {
        Member member = new Member(null, "marry", "marry", "marry@sohu.com");
        if (memberService.registerMember(member)) {
            System.out.println("添加成功");
        } else {
            System.out.println("添加失败");
        }
    }

    @Test
    public void testIsExistMember() {
        if (memberService.isExistMember("admin ")) {
            System.out.println("用户名存在");
        } else {
            System.out.println("用户名不存在");
        }
    }

    @Test
    public void testLoginMember() {
        if (memberService.login("milan1231", "milan1231")!=null) {
            System.out.println("该用户存在,可以登录");
        } else {
            System.out.println("该用户不存在，请注册");
        }
    }
}
