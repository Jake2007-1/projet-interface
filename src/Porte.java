public class Porte implements Interactif{
    private boolean ouverte;

    public Porte() {
        ouverte = false;
    }

    @Override
    public void interagir() {
        ouverte = !ouverte;
        System.out.println("La porte est maintenant " + (ouverte ? "ouverte" : "fermé"));
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName();
    }
}
