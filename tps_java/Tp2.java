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

class Joueur {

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

}