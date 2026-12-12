public class App {
    public static void main(String[] args) throws Exception {
//auto1-olion luominen
Auto auto1 = new Auto();

auto1.merkki = "Toyota";
auto1.malli = "Yaris";
auto1.bensanMaara = 50;

auto1.NaytaTiedot();
auto1.Kiihdyta();
auto1.NaytaTiedot();

    }
}//Mainin loppuu



//Auto-luokka
class  Auto {

    String merkki;
    String malli;
    int bensanMaara;

//parametriton muodostin (non-parameter constructor) = oletus muodostin
    public Auto (){

        merkki="";
        malli="";
        bensanMaara=0;

    }
  
//Jarruta-metodi(funktio)
    public void jarruta() {
        
        System.out.println("Auto jarruttaa.");
    }

//Kiihdyta-metodi(funktio)
    public void Kiihdyta() {

        System.out.println("Auto kiihtyy");
        bensanMaara--; //bensamäär vähennetään yhdellä   
    }
    
//NaytaTiedot-metodi
    public void NaytaTiedot() {

        System.out.println("Merkki: " + merkki);
        System.out.println("Malli: " + malli);
        System.out.println("Bensan määrä: " + bensanMaara);
    }
}


