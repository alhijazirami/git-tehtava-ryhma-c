public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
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
    

}


