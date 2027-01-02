package com.home.member;

public class MemberContrainer {
	
	final private MemberDao memberDao = new MemberDao();
	final private MemberService memberService = new MemberService();
	final private MemberController memberController = new MemberController();
	
	private static MemberContrainer memberContrainer = new MemberContrainer();
	
	private MemberContrainer() {
	}
	
	public static MemberContrainer getInstanc() {
		if (memberContrainer == null) {
			memberContrainer = new MemberContrainer();
		}
		
		return memberContrainer;
	}

	public MemberDao getMemberDao() {
		return memberDao;
	}

	public MemberService getMemberService() {
		return memberService;
	}

	public MemberController getMemberController() {
		return memberController;
	}
	
	
	
}
