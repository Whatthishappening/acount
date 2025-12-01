package single;

import java.util.ArrayList;
import java.util.List;

import dto.AcountDto;



public class Singleton {
	private static Singleton sc = null;
	  public List<AcountDto> list = null;
	  public List<AcountDto> result = null;
	    public int temp;
	    
		private Singleton(){
			list = new ArrayList<AcountDto>();
			result = new ArrayList<AcountDto>();
		}
		public static Singleton getInstance() {
			if(sc==null) {
				sc= new Singleton();
			}
			return sc;
		}
}
