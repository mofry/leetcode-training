class AE {
   private int valeur;

   public AE(int v) {
      valeur = v;
   }

   public final int getValeur() {
      return valeur;
   }

   public final void setValeur(int v) {
      valeur = v;
   }
}

public class Passage {

   static void methode1(int i) {
      i = 3;
      
   }

   static void methode2(int [] t) {
      t[4] = 7;
   }

   static void methode3(int [] t) {
      t = new int[10];
      t[4] = 9;
   }

   static void methode4(AE a) {
      a = new AE(2);
   }

   static void methode5(AE c) {
      c.setValeur(3);
   }

   static AE methode6(AE b) {
      b = new AE(4);
      return b;
   }

   public static void main(String[] param) {
      int i = 5;
      int[] t  = new int[10];
      /*System.out.println(i);
      System.out.println(methode1(i)); 
      System.out.println(i);

      System.out.println(t[4]);
      methode2(t);
      System.out.println(t[4]);


      System.out.println(t[4]);
      methode3(t);
      System.out.println(t[4]);*/
   
      AE a = new AE(1); 

      /*System.out.println(a.getValeur());
      methode4(a);
      System.out.println(a.getValeur());


      System.out.println(a.getValeur());
      methode5(a);
      System.out.println(a.getValeur());*/


      System.out.println(a.getValeur());
      a = methode6(a);
      System.out.println(a.getValeur());
   }
}
