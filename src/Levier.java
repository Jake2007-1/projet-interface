public class Levier implements Interactif {
    private boolean actif;

    public Levier(){
        actif = false;
    }

    @Override
    public void interagir() {
        actif = !actif;
        System.out.printf("Le levier est maintenant " + (actif ? "activé" : "désactivé"));
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName();
    }
}
