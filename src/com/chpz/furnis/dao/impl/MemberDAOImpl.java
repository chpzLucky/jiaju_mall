package com.chpz.furnis.dao.impl;

import com.chpz.furnis.dao.BasicDAO;
import com.chpz.furnis.dao.MemberDAO;
import com.chpz.furnis.entity.Member;

public class MemberDAOImpl extends BasicDAO<Member> implements MemberDAO {
    @Override
    public Member queryMemberByUsername(String username) {
        String sql = "select * from member where `username`=?";
        Member member = querySingle(sql, Member.class, username);
        return member;
    }

    @Override
    public int saveMember(Member member) {
//        return 0;
        String sql = "INSERT INTO `member`(`username`, `password`, `email`) VALUES(?,MD5(?), ?)";
        return update(sql, member.getUsername(), member.getPassword(), member.getEmail());
    }

    @Override
    public Member queryMemberByUsernameAndPassword(String username, String password) {
        String sql = "select * from member where `username`=? and `password`=MD5(?)";
        Member member = querySingle(sql, Member.class, username, password);
        return member;
    }
}
