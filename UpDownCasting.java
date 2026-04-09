package module2;

public class UpDownCasting {

        int add(int firstNumber,int secondNumber)
        {
                int sum=firstNumber+secondNumber;
                return sum;
        }
        public static void main(String[] args) 
        {
             
                
                Object o1=        new UpDownCasting();       
                System.out.println(o1);
                
                
                
                UpDownCasting a1=(UpDownCasting)o1;
                System.out.println(a1.add(5, 10));
                
                

                
        }
}
