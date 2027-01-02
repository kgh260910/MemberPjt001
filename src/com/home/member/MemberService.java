package com.home.member;

public class MemberService {
	
	MemberDao memberDao = new MemberDao();

	public void signUp(MemberDto memberDto) {
		
		// 아이디 중복 체크
		boolean isMember = memberDao.isMember(memberDto.getMemId());
		
		// 회원가입
		if (!isMember) {
			int result = memberDao.insertNewMember(memberDto);
			
			if (result == 0) {
				System.out.println("회원가입 실패입니다.");
			
			} else {
				System.out.println("회원가입 성공입니다.");
				
			}
			
		} else {
			System.out.println("이미 존재하는 ID입니다.");
			
		}
		
	}

	public void signIn(MemberDto memberDto) {
		
		MemberDto searchedMemberDto = 
				memberDao.searchMemberByMemIdAndMemPw(memberDto);
		
		if (searchedMemberDto != null) {
			System.out.println("로그인 성공!!");
			
		} else {
			System.out.println("로그인 실패!!");
		}
		
	}

	public void delete(MemberDto memberDto) {
		
		MemberDto deletedMemberDto = 
				memberDao.deleteMemberByMemIdAndMemPw(memberDto);
		
		if (deletedMemberDto != null) {
			System.out.println("탈퇴처리 완료되었습니다.");
		
		} else {
			System.out.println("탈퇴처리 실패했습니다.");
		
		}
		
	}

	public boolean doAuthenticationByMemIdandMemPw(MemberDto memberDto) {
		
		MemberDto dto = memberDao.searchMemberByMemIdAndMemPw(memberDto);
		// MemberDto를 반환하는데 => MemberDto or Null 을 반환한다.
		
		return dto != null ? true : false;
	}

	public void modify(MemberDto memberDto) {
		
		MemberDto updatedMemberDto = 
				memberDao.updateMemberByMemId(memberDto);
		
		if (updatedMemberDto != null) {
			System.out.println("Modify Success!!");
		
		} else {
			System.out.println("Modify Fail!!");
		}
	}

}
