package file;



import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import dto.AcountDto;
import single.Singleton;

public class Fileproc {
	private File file;
	
	public Fileproc(String filename) {
		file = new File("c:/tmp/" + filename + ".txt");
		
		createNewFile();
	}
	public void createNewFile() {
		try {
			if(file.createNewFile()) {
				System.out.println("파일이 성공적으로 생성되었습니다");
			}else {
				System.out.println("같은 이름의 파일이 존재합니다");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void fileSave() {		
		try {
			
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)));
			 Singleton s = Singleton.getInstance();
			int index= 0;
			for(AcountDto i : s.list) {
				pw.println(s.list.get(index).getData());
				index++;
				
			}
			pw.close();
			
		} catch (IOException e) {			
			e.printStackTrace();
		}		
	}
	
	public List<AcountDto> fileLoad() {	
		 Singleton s = Singleton.getInstance();
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			
			String str = "";			
			while((str = br.readLine()) != null) {
				// 문자열을 자르고 list에 삽입
				String data[] = str.split("-");
				AcountDto dto = new AcountDto((data[0]), 
						       Integer.parseInt(data[1]), 
						       Integer.parseInt(data[2]), 
						       data[3], 
						       data[4]); 
									
				s.list.add(dto);
			}
			br.close();			
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		} catch (IOException e) {			
			e.printStackTrace();
		}

		return s.list;
	}	
}


