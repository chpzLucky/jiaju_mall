package com.chpz.furnis.service;

import com.chpz.furnis.entity.Member;

public interface MemberService {

    public boolean registerMember(Member member);

    public boolean isExistMember(String username);

    //public boolean login(String username, String password);
    public Member login(String username, String password);
}
