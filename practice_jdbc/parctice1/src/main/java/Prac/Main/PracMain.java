package Prac.Main;

import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import Prac.Dto.PracDto;
import Prac.Service.PracService;

public class PracMain {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
		PracService pracService = ctx.getBean("pracService",PracService.class);
		
		while(true) {
			System.out.println("======EMS MENU======");
			System.out.println("1. 등록 2. 삭제 3. 조회 4. 수정 0. 종료");
			System.out.println("메뉴번호 선택: ");
			
			int menu=s.nextInt();
			s.nextLine();
			String username,password,email;
			int id;
			
			switch(menu) {
			
			case 1:
				System.out.println("username: ");
				username=s.nextLine();
				System.out.println("password: ");
				password=s.nextLine();
				System.out.println("eamil: ");
				email=s.nextLine();
				pracService.insert(new PracDto(username, password, email));
				System.out.println("======생성 완료======");
				System.out.println(" ");
				break;
				
			case 2:
				System.out.println("Id: ");
				id=s.nextInt();
				pracService.delete(new PracDto(id));
				System.out.println("======삭제 완료======");
				System.out.println(" ");
				s.nextLine();
				break;
			
			case 3:
				System.out.println("username: ");
				username=s.nextLine();
				PracDto pd=pracService.Select(new PracDto(username));
				if(pd != null) {
					System.out.println("======조회 완료======");
					System.out.println("id: "+pd.getId());
					System.out.println("username: "+pd.getUsername());
					System.out.println("password: "+pd.getPassword());
					System.out.println("email: "+pd.getEmail());
					System.out.println("");
				}else {
					System.out.println("None");
				}
				break;
			
			case 4:
				System.out.println("id: ");
				id=s.nextInt();
				s.nextLine();
				System.out.println("username: ");
				username=s.nextLine();
				System.out.println("password: ");
				password=s.nextLine();
				System.out.println("eamil: ");
				email=s.nextLine();
				pracService.update(new PracDto(id,username,password,email));
				System.out.println("======수정 완료======");
				System.out.println(" ");	
				break;
			case 0:
				s.close();
				ctx.close();
				break;
			}
			
			
		}

	}

}
