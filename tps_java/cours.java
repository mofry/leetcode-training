
public class Cours {

    private String nom;
    static private int cmp=0;

    static public int getCompteur(){
        return cmp;
    }

    public String getNom(){
        return nom;
    }



    public static void main(String[] argv) {
        Etudiant e = new Etudiant();
        // System.out.println(compteur);
        // System.out.println(getCompteur());
        // System.out.println(e.compteur);
        // System.out.println(e.getCompteur());
        System.out.println(Etudiant.compteur);s
        System.out.println(Etudiant.getCompteur());
    }

}