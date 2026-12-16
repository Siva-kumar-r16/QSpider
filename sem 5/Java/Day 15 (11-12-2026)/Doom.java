package pec.sem_5.day15;

public class Doom {
    int targetNo;
    String name;
    int age;
    int winProbability;

    public Doom(int targetNo, String name, int age, int winProbability) {
        this.targetNo = targetNo;
        this.name = name;
        this.age = age;
        this.winProbability = winProbability;
    }

    @Override
    public String toString() {
        return "Doom [targetNo=" + targetNo + ", name= " + name + ", age= " + age + ", winProbability= " + winProbability + " ]";
    }
    
    public static void main(String[] args) {
		Doom d1=new Doom(1,"Steve Rogers",107,0);
		Doom d2=new Doom(2,"Odinson",1075,50);
		Doom d3=new Doom(3,"Big potato",25,500);
		
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);

	}
}
