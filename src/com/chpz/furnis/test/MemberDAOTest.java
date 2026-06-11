package com.chpz.furnis.test;

import com.chpz.furnis.dao.MemberDAO;
import com.chpz.furnis.dao.impl.MemberDAOImpl;
import com.chpz.furnis.entity.Member;
import org.junit.jupiter.api.Test;

public class MemberDAOTest {
    private MemberDAO memberDAO = new MemberDAOImpl();

    @Test
    public void queryMemberByUsername() {
        if (memberDAO.queryMemberByUsername("jack") == null) {
            System.out.println("该用户名不存在");
        } else {
            System.out.println("该用户名已存在");
        }
    }

    @Test
    public void saveMemberTest() {
        Member member = new Member(null, "king", "king", "king@sohu.com");
        if (memberDAO.saveMember(member) == 1) {
            System.out.println("添加成功");
        } else {
            System.out.println("添加失败");
        }
//        member.setUsername("jack");
    }

    @Test
    public void queryMemberByUsernameAndPassword() {
        if (memberDAO.queryMemberByUsernameAndPassword("milan1223", "milan1223") == null) {
            System.out.println("该用户不存在");
        } else {
            System.out.println("该用户已经存在");
        }
    }
}
