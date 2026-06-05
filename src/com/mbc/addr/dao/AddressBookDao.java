package com.mbc.addr.dao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.mbc.addr.dto.AddressBookDto;


public class AddressBookDao {
	
	Scanner sc=new Scanner(System.in);
	
	private List<AddressBookDto> list =new ArrayList<AddressBookDto>();
	
	private final String file_path = "address_book.txt";
	
	public AddressBookDao() {
		loadFromFile();
	}
	
	// CRUD
	
	
	//TODO insert()
	public void insert() {	
		System.out.println("=====주소록에  추가====");	
		System.out.print("이름 = ");
		String name=sc.next();	
		System.out.print("나이 = ");
		int age=sc.nextInt();	
		System.out.print("전화번호 = ");
		String phnum=sc.next();
		
		sc.nextLine(); //엔터 버퍼 비워주기
		
		System.out.print("주소 = ");
		String add=sc.nextLine();
		System.out.print("메모사항 = ");
		String memo=sc.nextLine();

		
		AddressBookDto dto= new AddressBookDto(name, age, phnum, add, memo);
		list.add(dto);
		System.out.println(name+" 님의 정보가 주소록에 성공적으로 등록되었습니다");
		save_file();			
	}
	
	//TODO delete()
	public void delete() {
		int selectNum=1;
		
		System.out.print("누구의 주소를 지우시겠습니까? ");
	    String name = sc.next();
	    sc.nextLine(); // 엔터 버퍼 비우기
	    
	    List<Integer> searchedIndices = new ArrayList<>(); //삭제할 인덱스 리스트 케이스
	    
	    for (int i = 0; i < list.size(); i++) {
	        if (list.get(i).getName().equals(name)) {
	            searchedIndices.add(i); 
	        }
	    } 
	    // [케이스 1] 검색 결과가 아예 없는 경우
	    if (searchedIndices.isEmpty()) {
	        System.out.println("주소 정보가 없습니다.");
	        return;
	    }
	    
	    int targetIndex = -1; // 최종적으로 삭제할 리스트의 실제 인덱스 번호
	    
	    // [케이스 2] 동명이인 없이 딱 1명만 검색된 경우
	    if (searchedIndices.size() == 1) {
	        targetIndex = searchedIndices.get(0); // 바구니의 0번째에 들어있는 인덱스가 바로 타겟
	    } 
	    // [케이스 3]동명이인이 2명 이상 발견된 경우
	    else {
	        System.out.println(searchedIndices.size() + "명의 "+name+"님이 있습니다");
	        System.out.println("지우시려는 대상을 정확히 선택해주세요.");
	        System.out.println("----------------------------------");
	        
	        for (int i = 0; i < searchedIndices.size(); i++) {
	            int realIndex = searchedIndices.get(i); // 실제 원본 리스트에서의 인덱스
	            System.out.println("[" + (i + 1) + "번] " + list.get(realIndex).toString());
	        }
	        System.out.println("----------------------------------");
	        
	        System.out.print("삭제할 대상의 번호를 입력하세요 >> ");
	        selectNum = sc.nextInt();
	        sc.nextLine(); // 버퍼 비우기
	        
	        // 입력값 검증 (예: 2명 나왔는데 3번을 누르는 경우 방어)
	        if (selectNum > 0 && selectNum <= searchedIndices.size()) {
	            // 사용자가 고른 번호(selectNum - 1)로 바구니에서 실제 인덱스를 쏙 빼옵니다.
	            targetIndex = searchedIndices.get(selectNum - 1);
	        } else {
	            System.out.println("잘못된 번호를 선택하셨습니다. 삭제를 취소합니다.");
	            return; // 메소드 종료
	        }
	    }
	    
	    String selectText=(searchedIndices.size()>1)?selectNum+"번째 " : "";
	    
	    if (targetIndex != -1) {
	        AddressBookDto deletedDto = list.remove(targetIndex);
	        System.out.println(selectText+ deletedDto.getName() + "님의 주소 정보를 삭제했습니다.");
	        
	        save_file();
	    }
			
	}
	
	//TODO selectname()
	public void selectname() {
		System.out.print("주소 정보를 조회할 사람의 이름을 입력하세요");
		String name=sc.next();
		sc.nextLine();
		
		boolean isselect=false;
		
		for(int i=0;i<list.size();i++) {
			AddressBookDto dto=list.get(i);
			if(dto.getName().equals(name)) {
				System.out.println(dto.toString());
				isselect=true;
			}
			
		}
		
		
		if (!isselect) {
	        System.out.println("주소 정보가 없습니다");
	    }
		
	}
	
	//TODO selectetc()
	public void selectetc() {
		System.out.print("\n주소 정보를 조회할 대상을 선택하세요 (1: 주소, 2: 메모) >> ");
	    String memadd = sc.next();
	    sc.nextLine(); // 엔터 버퍼 비우기
	    
	    String add = "";
	    String memo = "";
	    int mode = 0;
	    
	    if(memadd.equals("주소") || memadd.equals("1")) {
	        System.out.print("검색할 주소를 입력하세요: ");
	        add = sc.nextLine();
	        mode = 1;
	    }
	    else if(memadd.equals("메모") || memadd.equals("2")) {
	        System.out.print("검색할 메모를 입력하세요: ");
	        memo = sc.nextLine();
	        mode = 2;
	    }
	    
	    System.out.println("조회 결과");
	    boolean isselect = false; // 검색 결과가 단 한 명이라도 있었는지 체크할 변수
	    
	    // 리스트를 처음부터 끝까지 돌면서 
	    for(int i = 0; i < list.size(); i++) {
	        AddressBookDto dto1 = list.get(i);
	        
	        // 1. 주소 모드일 때 사용자가 입력한 단어가 주소에 '포함'되어 있으면 무조건 출력
	        if(mode == 1 && dto1.getAdd().contains(add)) {
	            System.out.println(dto1.toString());
	            isselect = true; // 찾았다고 표시
	        } 
	        // 2. 메모 모드일 때 사용자가 입력한 단어가 메모에 '포함'되어 있으면 무조건 출력
	        else if(mode == 2 && dto1.getMemo().contains(memo)) {
	            System.out.println(dto1.toString());
	            isselect = true; // 찾았다고 표시
	        }
	    }
	    
	    // 리스트를 다 돌았는데도 단 한 명도 마주치지 못했다면 경고 메시지 출력
	    if (!isselect) {
	        System.out.println("조건에 일치하는 주소 정보가 없습니다.\n");
	    }
		
	}
	
	//TODO update()
	public void update() {
		System.out.print("주소 정보를 수정하고 싶은 사람을 입력하세요");
		String name=sc.next();
		sc.nextLine();
		
		List<Integer> searchedIndices = new ArrayList<>();
	    
	    for (int i = 0; i < list.size(); i++) {
	        if (list.get(i).getName().equals(name)) {
	            searchedIndices.add(i);
	        }
	    }
	    
	    // [케이스 1] 검색 결과가 아예 없는 경우
	    if (searchedIndices.isEmpty()) {
	        System.out.println("입력하신 이름의 주소 정보가 없습니다.\n");
	        return;
	    }
	    
	    int targetIndex = -1; // 최종적으로 수정할 리스트의 실제 인덱스 번호
	    int selectNum=1;
	    
	    // [케이스 2] 동명이인 없이 딱 1명만 검색된 경우
	    if (searchedIndices.size() == 1) {
	        targetIndex = searchedIndices.get(0); // 바구니의 0번째 인덱스가 타겟
	    } 
	    // [케이스 3] 동명이인이 2명 이상 발견된 경우!
	    else {
	        System.out.println( searchedIndices.size() + "명의 "+name+"님이 있습니다");
	        System.out.println("수정하려는 대상을 정확히 선택해주세요.");
	        System.out.println("----------------------------------");
	        
	        // 검색된 동명이인들만 화면에 리스팅 
	        for (int i = 0; i < searchedIndices.size(); i++) {
	            int realIndex = searchedIndices.get(i); // 실제 원본 리스트에서의 인덱스
	            System.out.println("[" + (i + 1) + "번] " + list.get(realIndex).toString());
	        }
	        System.out.println("----------------------------------");
	        
	        System.out.print("수정할 대상의 번호를 입력하세요 >> ");
	        selectNum = sc.nextInt();
	        sc.nextLine(); // 버퍼 비우기
	        
	        // 입력값 검증
	        if (selectNum > 0 && selectNum <= searchedIndices.size()) {
	            targetIndex = searchedIndices.get(selectNum - 1);
	        } else {
	            System.out.println("잘못된 번호를 선택하셨습니다. 수정을 취소합니다.");
	            return;
	        }
	    }
	    
	    // 2단계: 최종 확정된 targetIndex로 실제 객체를 꺼내와서 수정 진행
	    if (targetIndex != -1) {
	        AddressBookDto dto = list.get(targetIndex); // 수정을 진행할 단 하나의 타겟 객체
	        
	        System.out.println("\n [" + dto.getName() + "]님의 정보를 수정합니다.");
	        System.out.print("수정할 정보를 선택하세요 (1:이름, 2:나이, 3:전화번호, 4:주소, 5:메모) >> ");
	        int upcase = sc.nextInt();
	        sc.nextLine(); // 엔터 버퍼 비우기
	        
	        String selectText=(searchedIndices.size()>1)?selectNum+"번째 " : "";
	        
	        switch(upcase) {
	            case 1:{
	                System.out.print("수정할 이름 = ");
	                String rename = sc.next();
	                sc.nextLine();  	          
	                String oldname=dto.getName(); 
	                dto.setName(rename);
	                
	                System.out.println(selectText+oldname + "님을 " + rename + "님으로 수정했습니다.");
	                break;
	            }
	            case 2:{
	                System.out.print("나이 = ");
	                int age = sc.nextInt();
	                sc.nextLine();
	                int oldage=dto.getAge();
	                dto.setAge(age);
	                System.out.println(selectText+ dto.getName() + "님의 나이를 "+ oldage+"에서 "+age+"로 수정했습니다.");
	                break;
	            }
	            case 3:{
	                System.out.print("수정할 전화번호 = ");
	                String phnum = sc.nextLine();
	                String oldphnum=dto.getPhnum();
	                dto.setPhnum(phnum); 
	                System.out.println(selectText+ dto.getName() + "님의 전화번호를 "+ oldphnum+" 에서 "+phnum+"로 수정했습니다.");
	                break;
	            }
	            case 4:{
	                System.out.print("수정할 주소 = ");
	                String add = sc.nextLine();
	                String oldadd=dto.getAdd();
	                dto.setAdd(add);
	                System.out.println(selectText+ dto.getName() + "님의 주소를 "+ oldadd+"에서 "+add+"로 수정했습니다.");
	                break;
	            }
	            case 5:{
	                System.out.print("수정할 메모 = ");
	                String memo = sc.nextLine();
	                String oldmemo=dto.getMemo();
	                dto.setMemo(memo);                
	                System.out.println(selectText+ dto.getName() + "님의 메모를 "+ oldmemo+"에서 "+memo+"로 수정했습니다.");
	                break;
	            }				
	        }
	        save_file();
	    }
			
	}

	
	//TODO allprint()
	public void allprint() {
		if(list.isEmpty()) {
			System.out.println("주소 정보가 없습니다");
			return;
		}
		
		for (AddressBookDto dto : list) {
			System.out.println(dto.toString());
			
		}
		
	}
	
	//TODO save_file()
	public void save_file() {
		try (FileWriter fw=new FileWriter(file_path)) {
				for (AddressBookDto dto : list) {
					String line=dto.getName()+"|"+dto.getAge()+"|"+dto.getPhnum()+"|"+dto.getAdd()+"|"+dto.getMemo()+"\n";
					fw.write(line);
				}
				
				
			}
		 catch (IOException e) {
			 System.out.println("파일 저장중 문제가 발생했습니다");
			
		}
	}
	
	
	//TODO load_file
		public  void loadFromFile() {
			
			try (BufferedReader br=new BufferedReader(new FileReader(file_path))){
				String line;
				
				while ((line = br.readLine()) != null) {
					String[] data = line.split("\\|");
					
					if(data.length < 5) continue;
					
					// 배열 안의 조각들을 순서대로 매핑
					String name = data[0];
					int age = Integer.parseInt(data[1]); // 문자를 숫자로 변환
					String phnum = data[2];
					String add = data[3];
					String memo = data[4];
					
					// 복원한 조각들로 다시 Dto 객체를 만들어서 메모리 리스트에 주입합니다.
					AddressBookDto dto = new AddressBookDto(name, age, phnum, add, memo);
					list.add(dto);
				}
				
				
			} catch (Exception e) {
				
			}	
			
		}					
	}
		

	
	
	
	

