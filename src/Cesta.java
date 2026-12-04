public class Cesta {
    int top = -1;
    int kapacita = 12;
    Misto[] zasobnik = new Misto[kapacita];

    public void pridaniMista(Misto m) {
        try {
            if (top >= kapacita - 1) {
                throw new FullZasobnikException("Cesťák je plný.");
            }
            top++;
            zasobnik[top] = m;
        } catch(FullZasobnikException e){
            System.out.println(e.getMessage());
        }
    }

    public void vyjmiMisto() {
        try {
            if (top <= -1) {
                throw new EmptyZasobnikException("Cesťák je prázdný.");
            }
            System.out.println("Vyjmuta byla cesta: "+zasobnik[top].toString());
            zasobnik[top] = null;
            top--;
        } catch(EmptyZasobnikException e){
            System.out.println(e.getMessage());
        }
    }

    public void nakoukniNaDalsi() {
        try {
            if (top <= -1) {
                throw new EmptyZasobnikException("Cesťák je prázdný.");
            }

            System.out.println("Další na řadě je: "+zasobnik[top].toString());
        } catch(EmptyZasobnikException e){
            System.out.println(e.getMessage());
        }
    }

    public void zobrazVsechnaMista(){
        try {
            if (top <= -1) {
                throw new EmptyZasobnikException("Cesťák je prázdný.");
            }
            for(int i=top; i>=0; i--){
                System.out.println(zasobnik[i].toString());
            }
        }catch(EmptyZasobnikException e){
            System.out.println(e.getMessage());
        }
    }

    public void spoctiPrumernouDelkuPlanovaneCesty(){
        try {
            if (top <= -1) {
                throw new EmptyZasobnikException("Cesťák je prázdný.");
            }
            int celkovyPocet=0;
            for(int i=top; i>=0; i--){
                celkovyPocet=celkovyPocet+zasobnik[i].getPredpokladanaDelkaPobytu();
            }
            System.out.println("Celkový počet dnů: "+celkovyPocet);
        }catch(EmptyZasobnikException e){
            System.out.println(e.getMessage());
        }
    }

}