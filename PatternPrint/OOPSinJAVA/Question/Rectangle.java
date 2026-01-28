public class Rectangle{
  public static void main(String[] args){
    RectangleArea obj = new RectangleArea();
    obj.setValue(10, 20); // Set the dimensions of the rectangle
    obj.getArea();
    System.out.println("Area of rectangle is: " + obj.getArea());
  }
}

class RectangleShape{
  int x;
  int y;

    // public RectangleShape(int x, int y) {
    //    this.x = x;
    //    this.y = y;
    // }
}

class RectangleArea extends RectangleShape{
  int area;

    // public RectangleArea(int x, int y) {
    //     super(x, y);
    // }


   public int getPeri() {
        return 2*(x + y);
   } 

   public int getArea() {
        return x*y;
   } 
    public void setValue(int x, int y){
       this.x = x;
       this.y = y;
    }
}