public class Interface{
    public static void main(String[] args){
      Queen q = new Queen();
      q.move();

      System.out.println();
 
      Beer b= new Beer();
      b.eat();
      b.eatMeat();
    }
}

// interface

interface Herbive{
   void eat();
}
interface Carnivore{
   void eatMeat();
    
}
class Beer implements Herbive,Carnivore{
   public void eat(){
     System.out.println("eating a");
   }
   public void eatMeat(){
    System.out.println("eating a meat");
   }
}
interface chessPlayer{
  void move();
}

class Queen implements chessPlayer{
    public void move(){
        System.err.println("up, down, left, right, diagonal(in 1 dire)");
    }
}
class Rook implements chessPlayer{
    public void move(){
        System.err.println("up, down, left, right");
    }
}