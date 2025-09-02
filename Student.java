package day1;
public class Student {
	String StdName;
	int RegNum;
	String Branch;
	double Percentage;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student S1 =new Student();
		S1.StdName="Alekhya";
		S1.RegNum=76;
		S1.Branch="CSM";
		S1.Percentage=77.9;
		System.out.println("Student Name: "+S1.StdName);
		System.out.println("Register Number: "+S1.RegNum);
		System.out.println("Branch : "+S1.Branch);
		System.out.println("Percentage : "+S1.Percentage);
		Student S2 = new Student();
		S2.StdName="Supriyaa";
		S2.RegNum=05;
		S2.Branch="CSE";
		S2.Percentage=98;
		System.out.println("Student Name: "+S2.StdName);
		System.out.println("Register Number: "+S2.RegNum);
		System.out.println("Branch : "+S2.Branch);
		System.out.println("Percentage : "+S2.Percentage);
		Student S3=new Student();
		S3.StdName="Shameem";
		S3.RegNum=89;
		S3.Branch="CSM";
		S3.Percentage=78.8664;
		System.out.println("Student Name: "+S3.StdName);
		System.out.println("Register Number: "+S3.RegNum);
		System.out.println("Branch : "+S3.Branch);
		System.out.println("Percentage : "+S3.Percentage);
	}

}
