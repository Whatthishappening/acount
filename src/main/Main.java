package main;

import java.io.IOException;
import java.util.Scanner;

import dao.Acountdao;
import dao.Acountdaoimple;

public class Main {

	public static void main(String[] args) throws IOException {
		Scanner sc= new Scanner(System.in);
		boolean out =true;
		Acountdao dao = new Acountdaoimple();
		while(out){
		System.out.println("1.정보입력");
		System.out.println("2.정보삭제");
		System.out.println("3.정보 확인");
		System.out.println("4.정보 수정");
		System.out.println("5.정보 저장");
		System.out.println("6.정보 불러오기");
		System.out.println("7.종료");
		System.out.println("8.전채출력");	
		System.out.println("9.기간출력");
		System.out.println("처리하고싶은 번호를 입력하세요");
		int dabyun = sc.nextInt();
		if (dabyun ==1) {
		dao.insert1();
		
		}
		else if(dabyun ==2){
		dao.delete();
		
		}
		else if(dabyun ==3){
			dao.select();
			
			}
		else if(dabyun ==4){
			dao.update1();
		
			}
		else if(dabyun ==5){
			dao.save();
			
			}
		else if(dabyun ==6){
			dao.load();
			
			}
		else if(dabyun ==7){
			out= false;
			break;
			}
		else if(dabyun ==8){
			dao.all();
		}
		else if(dabyun ==9){
			dao.dalgyulsan();
		}
	}



	}

}
