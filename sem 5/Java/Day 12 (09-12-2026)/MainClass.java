package pec.sem_5.day12;

public class MainClass {
	
	public static void main(String[] args) {
		Pdf p = new Pdf();
		Excel e= new Excel();
		Word w=new Word();
		
		p.export();
		e.export();
		w.export();
		
	}

}