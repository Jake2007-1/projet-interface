public class Coffre implements Interactif{
    private boolean ouvert;

    public Coffre() {
        ouvert = false;
    }

    @Override
    public void interagir() {
        System.out.println(ouvert ? "L'or a été dérobé!" : "Le couffre s'ouvre et vous le dérobé");
        ouvert = true;
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName();
    }
}
