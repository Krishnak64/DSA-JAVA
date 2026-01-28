public class complexNo{
  public static void main(String[] args){
   Complex n1 = new Complex(4,6);
   n1.display();
   Complex n2 = new Complex(3,8);
   n2.display();
   Complex n3 = new Complex();
   
   n3 = n3.addComple(n1, n2);
   n3.display();
    System.out.print("The sum of two complex numbers is: ");
    n3.display(); 
  }
}

class Complex{
  int real;
  int image;

  Complex(int r ,int i){
    this.real = r;
    this.image = i;
  }

  Complex(){

  }

  Complex addComple(Complex n1, Complex n2){
     Complex n3 = new Complex();
     n3.real = n1.real + n2.real;
     n3.image = n1.image + n2.image;
     return n3;
  }

  void display(){
    System.err.println(real + " + i" + image);
  }
}
