package com.home.member;

import java.util.Scanner;

public class MemberController implements MemberConfig {

	public void excute() {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		MemberService memberService = new MemberService();
		
		String memId;
		String memPw;
		String memMail;
		String memPhone;
		MemberDto memberDto;
	
		while (systemFlag) {
			System.out.println("1.SIGN-UP   2.SIGN-IN    3.MODIFY    4.DELETE    99.SYSTEM-OUT");
			int selectedMenuNum = scanner.nextInt();
			
			switch (selectedMenuNum) {
			case SIGN_UP:
				
				System.out.println("Input new Member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new Member PW!!");
				memPw = scanner.next();
				
				System.out.println("Input new Member MAIL!!");
				memMail = scanner.next();
				
				System.out.println("Input new Member PHONE!!");
				memPhone = scanner.next();
				
				memberDto = new MemberDto(memId, memPw, memMail, memPhone);
				
				memberService.signUp(memberDto);
				
				break;
				
			case SIGN_IN:
				
				System.out.println("Input member ID!!");
				memId = scanner.next();
				 
				System.out.println("Input member PW!!");
				memPw = scanner.next();
				 
				memberDto = new MemberDto(memId, memPw, null, null);
				 
				memberService.signIn(memberDto);
				
				break;
				
			case MODIFY:
				break;
				
			case DELETE:
				/*
				 * ID , PW 인증 후 삭제
				 */
				System.out.println("Input member ID!!");
				memId = scanner.next();
				 
				System.out.println("Input member PW!!");
				memPw = scanner.next();
				
				memberDto = new MemberDto(memId, memPw, null, null);
				
				memberService.delete(memberDto);
				break;
				
			case SYSTEM_OUT:
				break;
				
				
			}
			
		}
		
	}

}
