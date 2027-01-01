package com.home.member;

import java.util.HashMap;
import java.util.Map;

public class MemberDao {
	
	Map<String, MemberDto> db = new HashMap<String, MemberDto>();

	public boolean isMember(String memId) {
		
		MemberDto memberDto = db.get(memId);
		
		return memberDto != null ? true : false;

	}

	public int insertNewMember(MemberDto memberDto) {
		
		db.put(memberDto.getMemId(), memberDto);
		
		return db.get(memberDto.getMemId()) != null ? 1 : 0;
	}
	
	

}
