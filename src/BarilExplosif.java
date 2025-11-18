import java.util.Random;

public class BarilExplosif implements Interactif, Endommageable {
    private int pointDeVie = 20;

    public int getPointDeVie() {
        return pointDeVie;
    }

    @Override
    public void subirDegats(int points) {
        pointDeVie -= points;
        System.out.println("Baril subit " + points + " dégâts (PV restant : " + pointDeVie + ")");
        if (pointDeVie <= 0) System.out.println("BOOM!!!");
    }

    @Override
    public void interagir() {
        System.out.println("Vous frappez le baril. Il semble instable...");
        Random random = new Random();
        subirDegats(random.nextInt(10) + 3);
    }

    @Override
    public String toString(){
        return this.getClass().getSimpleName();
    }
}
