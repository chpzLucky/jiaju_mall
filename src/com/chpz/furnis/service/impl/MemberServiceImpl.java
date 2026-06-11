package com.chpz.furnis.service.impl;

import com.chpz.furnis.dao.MemberDAO;
import com.chpz.furnis.dao.impl.MemberDAOImpl;
import com.chpz.furnis.entity.Member;
import com.chpz.furnis.service.MemberService;

public class MemberServiceImpl implements MemberService {

    private MemberDAO memberDAO = new MemberDAOImpl();

    @Override
    public boolean registerMember(Member member) {
        return memberDAO.saveMember(member) == 1 ? true : false;
    }

    @Override
    public boolean isExistMember(String username) {
        return memberDAO.queryMemberByUsername(username) == null ? false : true;
        // return false;
    }

    @Override
    public Member login(String username, String password) {
        Member member = memberDAO.queryMemberByUsernameAndPassword(username, password);
        return member;
    }

}
