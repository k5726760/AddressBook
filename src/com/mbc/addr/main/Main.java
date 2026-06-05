package com.mbc.addr.main;

import java.util.Scanner;

import com.mbc.addr.dao.AddressBookDao;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);	
		AddressBookDao dao=new AddressBookDao();
		
		//menu
				while(true) {
					System.out.println("============☎주소록☎==========");
					System.out.println("1. 주소록에 추가");
					System.out.println("2. 대상인원 주소록 삭제");
					System.out.println("3. 대상인원 주소록 조회(이름)");
					System.out.println("4. 대상인원 주소록 조회(주소 or 메모)");
					System.out.println("5. 대상인원 주소록 정보 수정");  
					System.out.println("6. 주소록 모두 출력");   //확인용
					System.out.println("7. 프로그램 종료"); 
					
					
					
					System.out.print("작업 >> ");
					int work=sc.nextInt();
					sc.nextLine();
					
					switch (work) {
						case 1:
							dao.insert();
							break;
						case 2:
							dao.delete();
							break;
						case 3:
							dao.selectname();
							break;
						case 4:
							dao.selectetc();
							break;
						case 5:
							dao.update();
							break;
						case 6:
							dao.allprint();
							break;
						case 7:
							System.out.println("주소록 프로그램을 종료합니다");
							System.exit(0);
							break;
						default:
							System.out.println("잘못된 번호 입니다. 1번부터 7번 사이의 번호를 입력해 주세요");
							break;
							
					}
					
				}
				
	}

}
