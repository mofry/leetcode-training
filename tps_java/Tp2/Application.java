import vehicule.*;
public class Application {

    public static void main(String[] arg) {
       Voiture v = new Voiture();
        v.demarrer();

        Camion c=new Camion();
        c.demarrer();

        System.out.println("Centre de l'attention");
   }

}
