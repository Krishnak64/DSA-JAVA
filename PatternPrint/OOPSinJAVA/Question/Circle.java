public class Circle{
  public static void main(String[] args) {
      CircleProperties circle = new CircleProperties();
      circle.setValue(6.0);
      System.out.println("Area of Circle: " + circle.getArea());
  }
}

class ShapeCircle{
  double r;
  // ShapeCircle(double r){
  //   this.r = r;
  // }

}

class CircleProperties extends ShapeCircle{

  // CircleProperties(double r){
  
  //   super(r);
  // }

  public double getArea(){
    return 3.14*r*r;
  }

  public double getPerimeter(){
    return 2*3.14*r;
  }

  public void setValue(double r){
    this.r = r;
  }  
  
} 