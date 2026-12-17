class student
{
int rollNo;
String name;
void displayDetails()
{
System.out.println("Roll Number:"+ rollNo);
System.out.println("Name:"+ name);
}
public static void main(String args[])
{
student s1=new student();
s1.rollNo=101;
s1.name="Atharva";
s1.displayDetails();
}
}

