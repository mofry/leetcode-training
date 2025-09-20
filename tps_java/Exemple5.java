/*class Joueur{
  private int score;
   private String nom;
   private boolean actif;

   public int getScore(){
   
    return this.score;
   }

   public String getNom(){
    
    return this.nom;
   }
   public void setScore(int n){
    this.score=n;
   }
   public void setNom(String chaine){
    this.nom=chaine;
   }

   public void afficher(){
    System.out.println(""+joueur.nom +[joueur.score]);
   }

    
}


public class Exemple5 {
    public static void main(String[] argv) {

       Joueur joueur1=new Joueur();
        joueur1.setNom("Clara");
        joueur1.setScore(2);

        System.out.println(joueur1.getScore());

        /*System.out.println(joueur1.score);
        System.out.println(joueur1.nom);
        System.out.println(joueur1.actif);

        Joueur joueur2=new Joueur();
        System.out.println(joueur1.getNom());


        /*System.out.println(joueur2.score);
        System.out.println(joueur2.nom);
        System.out.println(joueur2.actif);




    }
}*/

public class Exemple5 {
    public int lengthOfLastWord(String s) {

        int len=s.length();
        int i=len-1;
        int cmp=0;
        char c=s.charAt(len-1);

        while(c!='\0' && i>0){

            cmp++;
            i--;
            c=s.charAt(i);
            

        }

        return cmp;
        
    }

    public static void main(String[] argv){

        Exemple5 a=new Exemple5();
        System.out.println(a.lengthOfLastWord("Hello Word"));
    }
}
  
    

    



