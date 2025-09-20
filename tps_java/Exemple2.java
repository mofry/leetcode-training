public class Exemple2 {

    public static void main(String[] argv) {

        int i=0;
        i=i+1;
        i+=1;
        i*=2;

        /*System.out.println(i);
        System.out.println(++i);
        System.out.println(i);
        System.out.println(i++);
        System.out.println(i);*/

        i=(int) 10.6;
        System.out.println(i);

        i = 50;
        while (i>0) {
          System.out.println(i);
          i %=2;
        }

        for(int j = 3; j <10 ; j+=2)
          System.out.println(j);

        if (i==0) System.out.println("i est nulle");
        
    }
}