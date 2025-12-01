package dao;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import dto.AcountDto;
import file.Fileproc;
import single.Singleton;


public class Acountdaoimple implements Acountdao{
	
	String filename =null;
	public Fileproc fr=new Fileproc( filename) ;	
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	Scanner sc= new Scanner(System.in);
	
//	Singleton s = Singleton.getInstance();	리스트 쓸때마다 선언 여기다적어둠
	 int same1 =0 ;
	
	public void insert1() throws IOException {
		System.out.println("언제구매하신 거를입력하시나요");
		System.out.println("형식에 맞게 작성해주세요 (예시 2024.12.11");
		String day =sc.next();
		System.out.println(" 수입을 기입하세요");
		int suib =sc.nextInt();
		System.out.println(" 지불한 금액을 입력하세요");
		int jibul =sc.nextInt();
		System.out.println(" 지불한 목록을 입력하세요");
		String whatbye =sc.next();
		System.out.println(" 지불한 내용의 상새 내용을 적어주세요");
		String memo =br.readLine();
		Singleton s = Singleton.getInstance();
		AcountDto dto = new AcountDto(day,suib,jibul,whatbye,memo);
		s.list.add(dto);
		System.out.println("등록된정보:"+dto.toString());
	}
	
	//delete
	public void delete() {
	System.out.println("제거할 정보의 달을 입력하세요");
	Singleton s = Singleton.getInstance();
	
	int month= sc.nextInt();
	s.list = manysearch(month);
	if (s.result == null) {
		System.out.println("맞는 정보가 없습니다.");
		
	}else {
	
	 
	 System.out.println("찾은 내역:");
	
	 for (int i = 0; i < s.result.size() ; i++) {
		 if (month == s.list.get(i).getMonth()) {
			 same1 ++;
		 }
		
	}
	 int manny[] =new int [same1];
	 int count =0;
	    for (int i = 0; i < s.list.size(); i++) {
	      if (month == s.list.get(i).getMonth()) {
	    	  manny[count] = i;
	    	  count++;
	      }
	    }
	    for (int i = 0; i < manny.length; i++) {
		System.out.println((i+1)+"번"+ s.list.get(manny[i]));
				 
		}
	    	
	    // 수정할 항목 선택
	    System.out.println("제거할 데이터 번호를 선택하세요:");
	    int idx = sc.nextInt() - 1;

	    if(idx < 0 || idx >= s.result.size()) {
	        System.out.println("잘못된 번호입니다.");
	        AcountDto dto = s.result.get(idx); 
	    }
	    System.out.println((idx+1)+"번"+ s.list.remove(manny[idx]));
	}
	}
	//select
	public void select() {
		
		AcountDto dto = null;
		Singleton s = Singleton.getInstance();
		System.out.println("검색 방법을 선택하세요");
	System.out.println("1.날짜 2.구매내용");
	int dabyun =sc.nextInt();
	boolean out = true ;
	while(!(dabyun== 1 || dabyun== 2)) {
		System.out.println("맞는 정보가 없습니다.");
		System.out.println("1.날짜 2.구매내용");
		 dabyun =sc.nextInt();
	}
		
	    if(dabyun ==1) {
		System.out.println("검색하실 달을 입력하세요");	
		
		int month= sc.nextInt();
		s.list = manysearch(month);
		if (s.result == null) {
			System.out.println("맞는 정보가 없습니다.");
			
		}else {
		
		 
		 System.out.println("찾은 내역:");
		
		 for (int i = 0; i < s.list.size() ; i++) {
			 if (month == s.list.get(i).getMonth()) {
				 same1 ++;
			 }
			
		}
		 int manny[] =new int [same1];
		 int count =0;
		    for (int i = 0; i < s.list.size(); i++) {
		      if (month == s.list.get(i).getMonth()) {
		    	  manny[count] = i;
		    	  count++;
		      }
		    }
		    for (int i = 0; i < manny.length; i++) {
			System.out.println((i+1)+"번"+ s.list.get(manny[i]));
					 
			}
		    	
		    // 수정할 항목 선택
		    System.out.println("확인할 데이터 번호를 선택하세요:");
		    int idx = sc.nextInt() - 1;

		    if(idx < 0 || idx >= s.result.size()) {
		        System.out.println("잘못된 번호입니다.");
		        dto = s.result.get(idx); 
		    }
		    System.out.println((idx)+"번"+ s.list.get(manny[idx]));

		    
		    dallgyulsan (month);
		}
	    }
		    else if(dabyun ==2) {
		    	
		    	System.out.println("확인할 상새내용 선택하세요:");
		    	System.out.print("메모의 단어를 검색 >> ");
				String memo = sc.next();
				
				List<AcountDto > findList = new ArrayList<AcountDto>();
				
				for (AcountDto dto1 : s.list) {
					if(dto1.getMemo().contains(memo)) { // memo안에 문자열을 포함하고 있는 경우
						findList.add(dto1);
					}
				}
				
				if(findList.isEmpty()) {
					System.out.println("데이터가 존재하지 않습니다");
					return;
				}
				
				System.out.println("검색된 정보는 다음과 같습니다");
				for (AcountDto dto1 : findList) {
					System.out.println(dto1.toString());
				}	
				
		    }
		    return;
		    
		   
			   
	}
	
	//update
	/*
	  처리해야될것 결제 수입 이나 지출 금액 바꾸거나  검색은 결재 내용이나 금액으로 검색 하면될듯
	 */public void update() {
	System.out.println("수정할 정보의 달을 입력하세요");
	int month= sc.nextInt();
	AcountDto dto = search(month);	
	if(dto == null) {
		System.out.println("맞는 정보가 없습니다.");
		
	}else 
    System.out.println("수정하실 정보의번호를 입력해주세요");
	System.out.println("1.수입 변경 2.지출변경");
	int dabyun =sc.nextInt();
		if (dabyun !=1 && dabyun !=2) {
		System.out.println("맞는 번호를 입력해주세요"); 
	 }
	  else if (dabyun==1) {
		 System.out.println("변경하실 수입 정보 입력하세요");
		 int suib =sc.nextInt();
	     dto.setSuib(suib);
	 }
	 else if (dabyun==2) {
		 System.out.println("변경하실 지출 금액 정보 입력하세요");
		 int jichul =sc.nextInt();
	     dto.setJibul(jichul);
	
	}
	}
	 public void update1() {
		    System.out.println("수정할 정보의 날짜를 입력하세요");
		    System.out.println("찾고게신 달을 입력하세요");
		    int month = sc.nextInt();
		    Singleton s = Singleton.getInstance();
		    manysearch(month);

		    if(s.result.isEmpty()) {
		        System.out.println("해당 날짜의 정보가 없습니다.");
		        return;
		    }

		    // 여러 건 출력
		    System.out.println("찾은 내역:");
		    for (int i = 0; i < s.result.size(); i++) {
		        System.out.println((i+1) + "번: " + s.result.get(i));
		    }

		    // 수정할 항목 선택
		    System.out.println("수정할 데이터 번호를 선택하세요:");
		    int idx = sc.nextInt() - 1;

		    if(idx < 0 || idx >= s.result.size()) {
		        System.out.println("잘못된 번호입니다.");
		        return;
		    }

		    AcountDto dto = s.result.get(idx);

		    // 수정 메뉴
		    System.out.println("1. 수입 변경");
		    System.out.println("2. 지출 변경");
		    int select = sc.nextInt();

		    if(select == 1) {
		        System.out.println("새 수입 입력:");
		        int suib = sc.nextInt();
		        dto.setSuib(suib);
		    } else if(select == 2) {
		        System.out.println("새 지출 입력:");
		        int jibul = sc.nextInt();
		        dto.setJibul(jibul);
		    } else {
		        System.out.println("잘못 선택했습니다.");
		    }

	 }
	//save
	//all
	 public void all() {		
			Singleton s = Singleton.getInstance();
			for (AcountDto dto : s.list) {
				System.out.println(dto);
				
			}			
		}
	
	//load
	
	 public AcountDto search(int day) { 
		 Singleton s = Singleton.getInstance();
	  AcountDto dto = null;
	  for (AcountDto days : s.list) {
	  
		  if(day==(days.getMonth())) { 
		  dto = days; 
		  break; 
		  } 
	  }
	  return dto; 
	  }
	 
	 public List<AcountDto> manysearch(int Month) {
		    Singleton s = Singleton.getInstance();
		    s.result.clear();  
		    for (AcountDto dto : s.list) {
		        if(Month == dto.getMonth()) {
		            s.result.add(dto);
		        }
		    }
		    return s.result;
		}
	 public List<AcountDto> dalmanySearch(int startMonth, int endMonth) {
		    Singleton s = Singleton.getInstance();
		    s.result.clear();

		    for (AcountDto dto : s.list) {
		        int month = dto.getMonth();
		        if (month >= startMonth && month <= endMonth) {
		            s.result.add(dto);
		        }
		    }
		    return s.result;  // 결과 리스트 반환
		}
	 public void dalgyulsan() {
		 Singleton s = Singleton.getInstance();
		 AcountDto dto = null;
		 System.out.println("검색하실 기간의 첫번째달을 입력하세요");
		 int moon1=sc.nextInt();
		 System.out.println("검색하실 기간의 두번달을 입력하세요");
		 int moon2=sc.nextInt();
		 dalmanySearch(moon1,moon2);
		 for (int i = 0; i < s.result.size(); i++) {
			 System.out.println((i+1)+"번"+s.list.get(i)); 
		}
		  gigangyulsan() ;
		 System.out.println("확인할 데이터 번호를 선택하세요:");
		    int idx = sc.nextInt() - 1;

		    if(idx < 0 || idx >= s.result.size()) {
		        System.out.println("잘못된 번호입니다.");
		        dto = s.result.get(idx); 
		    }
		    System.out.println((idx+1)+"번"+ s.list.get(idx));

		  
		 
	 }
	
	@Override
	public void save() {
		fr.fileSave();
		}

		@Override
		public void load(){
			Singleton s = Singleton.getInstance();
			fr.fileLoad();
		}

		
		
	

	

	 public void dallgyulsan ( int month) {
		 int a=0;
		 int b=0;
		 int c=0;
		 Singleton s = Singleton.getInstance();
		 for (int i = 0; i < s.list.size() ; i++) {
			 if (month == s.list.get(i).getMonth()) {
				  
				 same1 ++;
				 a+= s.list.get(i).getSuib();
				 b+= s.list.get(i).getJibul();
				 c=a-b;
				 
			 }
		 }
		 }
		 public void gigangyulsan () {
			
			 int a=0;
			 int b=0;
			 int c=0;
			 Singleton s = Singleton.getInstance();
			 
			 for (int i = 0; i < s.result.size() ; i++) {
					  
					 same1 ++;
					 a+= s.list.get(i).getSuib();
					 b+= s.list.get(i).getJibul();
					 c=a-b;
					 
				 }
			 
			 System.out.println("기간안 총 수입은 "+a+"검색기간 총 지불금액은" +b+"총 기간내의 수입은 "+c);
	
	 
	 
		
	 }
}
		



