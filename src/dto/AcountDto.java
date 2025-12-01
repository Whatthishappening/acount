package dto;

public class AcountDto {
	String allday;
    private int year;
    private  int month;
    private int day;
    public int gyulsan;
    public int getYear() {
		return year;
	}

    public AcountDto(String date, int suib, int jibul, String whatbye, String memo) {
    	allday = date;
    	String[] arr = date.split("\\.");
        int[] dates = new int[3];
        
        year= dates[0] = Integer.parseInt(arr[0]); // 2024
        month= dates[1] = Integer.parseInt(arr[1]); // 12
        day = dates[2] = Integer.parseInt(arr[2]); // 11
        this.suib = suib;
		this.jibul = jibul;
		this.whatbye = whatbye;
		this.memo = memo;
		
    }	



	public int getMonth() {
		return month;
	}



	public void setMonth(int month) {
		this.month = month;
	}



	public int getDay() {
		return day;
	}



	public void setDay(int day) {
		this.day = day;
	}



	public void setYear(int year) {
		this.year = year;
	}



	public int getSuib() {
		return suib;
	}

	public void setSuib(int suib) {
		this.suib = suib;
	}

	public int getJibul() {
		return jibul;
	}

	public void setJibul(int jibul) {
		this.jibul = jibul;
	}

	public String getWhatbye() {
		return whatbye;
	}

	public void setWhatbye(String whatbye) {
		this.whatbye = whatbye;
	}

	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}

	private int suib;
    private int jibul;
    private String whatbye;
    private String memo;

    
    @Override
	public String toString() {
		return "date="+allday+ "suib=" + suib + ", jibul=" + jibul
				+ ", whatbye=" + whatbye + ", memo=" + memo ;
	}

    public String getData() {
		return  allday+"-" + suib + "-" + jibul+"-"+whatbye+"-"+memo; 
	}	



	
	
}

