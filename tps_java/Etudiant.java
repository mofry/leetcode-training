
public class Etudiant {

    private String nom;
    private int serie;
    static private int compteur;


    static public int getCompteur(){
        return compteur;
    }

    public String getNom(){
        return nom;
    }

    public void setCompteur() {
        compteur++;
    }

    public Etudiant() {
        
        this("etu1",1);
        setCompteur();
        
    }

    public Etudiant(String nom,int serie) {

        this(nom,2);

    }



    public static void main(String[] argv) {
        Etudiant e1 = new Etudiant();
        Etudiant e2 = new Etudiant();
        Etudiant e3 = new Etudiant();
        // System.out.println(compteur);
        // System.out.println(getCompteur());
        // System.out.println(e.compteur);
        // System.out.println(e.getCompteur());
        System.out.println(e1.nom + " " +e1.serie + " "+ e1.compteur);
        System.out.println(Etudiant.compteur);
    }

}

class test {
    public static void main(String argv[]){

    
    }
}