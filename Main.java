class Edible{
 static class Fruit{
  static void fruit_details(){
    System.out.println("the name of fruit is mango it is sour in taste");
 }
  void fruitPacking(){
    System.out.println("The packaging is done in wooden container");
   }
  }
 static class Vegetable{
   static void vegetable_details(){
    System.out.println("The vegetable name is potato it is most popukar vegetable in India");
  }
   void vegetablePacking(){
    System.out.println("Stored in cold storage");
   }
  }
 
 
}
public class Main {
    public static void main(String [] args){
        Edible.Fruit.fruit_details();
       
        Edible.Fruit f=new Edible.Fruit();
        f.fruitPacking();
        
         Edible.Vegetable.vegetable_details();
         Edible.Vegetable v=new Edible.Vegetable();
         v.vegetablePacking();
    }
    
}
