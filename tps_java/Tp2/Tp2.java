public class Tp2 {
    public static void main(String[] argv){
        double[] array1= new double[20];
        String[] array2=new String[10];
        String[] array3={"a","b","c","d"};
        /*for(int i=0;i<4;i++){
            System.out.println(array3[i]);
        }

       for (String s: array2){
        System.out.println(s);
       } //pour chaque référence ou pour chaque chaine s afficher s

       for (double i : array1){
        System.out.println(i);
       }*/

    }
}

/*class Joueur {

    private static int limit=3;
    private static String[] liste=new String[limit];
    private String nom;
    private static int compteur=0;
    
    

    public Joueur(String s){

        this.nom=s;
        liste[compteur]=s;
        compteur++;
        
        if (compteur>limit){
            System.out.println("nombre de joueur depassé");
        }
    }

    public void afficherListe(){
        for (String s : liste){
            System.out.println(s);
        }
    }

    public static void main(String[] argv){
        Joueur joueur1=new Joueur("marc");

        joueur1.afficherListe();
        Joueur joueur2=new Joueur("Guehi");
        Joueur joueur3=new Joueur("Djiik");
       // Joueur joueur4=new Joueur("Djiik");
        
        
        //joueur1.afficherListe();
        //joueur2.afficherListe();
    }

}*/


class Joueur {
    private String name;
    private static int nbre_joueur;
    private static int nbre_limite=3;
    private static Joueur[] liste=new Joueur[nbre_limite];

    //implémentation des constructeurs

    public Joueur(String name) {

        if(nbre_limite<nbre_joueur) {

            System.out.println("Nombre de joueur limite atteint");
            return;

        }
         
        this.name=name;
        liste[nbre_joueur]=this; //on ajoute l'objet courant
        nbre_joueur++;

    }

    public static void afficher() {

        for(int i=0;i<nbre_joueur;i++) {
            System.out.println(liste[i].name+" number "+ (i+1));
        }
        //on ne met jamais de this en static

    }

    public static void main(String[] argv) {

        Joueur joueur1=new Joueur("fry");
        //Joueur.afficher();
        Joueur joueur2=new Joueur("adou");
        Joueur joueur3=new Joueur("ange");

        joueur1.afficher();
        //Joueur joueur4=new Joueur("morrel");

        

    }


}


class Init_exotique{

   private static String[] tableau=null;


    static {

        tableau=new String[27];

        tableau[0]="a";

        for(int i=1;i<27;i++) {
            tableau[i]=tableau[i-1]+(char)('a'+i);
            System.out.println(tableau[i-1]);
        }

    }

    public static void main(String[] argv) {
        
    }



}





