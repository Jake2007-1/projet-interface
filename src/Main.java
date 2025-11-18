
public class Main {
    public static void main(String[] args) {
        Interactif[] objet = {
                new Levier(),
                new Porte(),
                new Coffre(),
                new BarilExplosif()
        };

        //BarilExplosif b = (BarilExplosif) objet[3];
        //System.out.println(b.getPointDeVie());

        System.out.println("Interaction :");
        for(Interactif o: objet){
            System.out.println(o + "-> ");
            o.interagir();
            if (o instanceof Endommageable) ((Endommageable)o).subirDegats(21);
        }
    }
}