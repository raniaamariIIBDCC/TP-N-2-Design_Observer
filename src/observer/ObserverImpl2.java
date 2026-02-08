package observer;


import java.util.ArrayList;
import java.util.List;

public class ObserverImpl2 implements Observer {


    private List<Double> historique = new ArrayList<Double>();

    @Override
    public void update(int etat) {
        System.out.println("**********************observerImpl2 *****************");
        double somme = 0;
        historique.add(Double.valueOf(etat));
        for (Double val : historique) {
            somme += val;
            System.out.println(val);
        }
        double moyenne = somme / historique.size();

        System.out.println("Moyenne: " + moyenne);
    }
}
