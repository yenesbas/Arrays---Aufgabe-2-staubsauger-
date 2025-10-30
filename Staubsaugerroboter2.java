import sas.*;
import java.awt.Color;
class Staubsaugerroboter2
{
    View view;
    Sprite roboter;
    Circle staub[];
    Circle staub1[];
    Rectangle randlinks, randrechts, randoben, randunten;
    Text zaehlerAnzeige;
    Picture station;
    int staubzaehler;

    Staubsaugerroboter2() {
        view = new View(600, 400, "Teppich");
        randlinks = new Rectangle(-20, 0, 20, 400, Color.BLUE);
        randoben = new Rectangle(0, -20, 600, 20, Color.BLUE);
        randrechts = new Rectangle(600, 0, 20, 400, Color.BLUE);
        randunten = new Rectangle(0, 400, 600, 20, Color.BLUE);
        Picture teppich = new Picture(0,0,600,400,"hali.jpg");
        station = new Picture(0,0,70,70, "priz.jpg");
        staub = new Circle[253];
        staub1 = new Circle[47];
        for (int i = 0; i<253; i++){
            staub[i]=new Circle(Tools.randomNumber(0,595), Tools.randomNumber(70,395),3,Color.YELLOW);//yö
        }
        for (int i = 0; i<47; i++){
            staub1[i]= new Circle(Tools.randomNumber(70,595),Tools.randomNumber(0,70),3,Color.YELLOW);//yö
        }
        roboter = new Sprite();
        roboter.add(new Circle(270, 170, 30, Color.GRAY));
        roboter.add(new Circle(283,183, 17, Color.CYAN));
        roboter.setDirection(Tools.randomNumber(0,360));
        zaehlerAnzeige = new Text(286,188,"000");
        zaehlerAnzeige. setFontMonospaced(true,16);
        // roboter.add(zaehlerAnzeige);
        roboter.setDirection(Tools.randomNumber(0,360));
        roboter.add(zaehlerAnzeige);
        staubzaehler = 0;
        fuehreAus();
    }

    void fuehreAus(){
        boolean ende = false;
        boolean stop = false;
        while (!ende){
            if (!stop) {
                roboter.move(5);
                pruefeRand();
                saugeStaub();
            }
            if (view.keyPressed('e')) {
                fahreInStation();
                ende = true;
            }
            if (staubzaehler == 300) {
                fahreInStation();
                ende = true;
            }
            view.wait(10);
        }
    }

    void updateTextAnzeige(int zaehler) {
        String zahlstring = ""+zaehler;
        while (zahlstring.length()<3) {
            zahlstring = "0"+zahlstring;
        }
        zaehlerAnzeige.setText(zahlstring);
    }

    void saugeStaub(){
        for (int i=0; i<253;i++){
            if (roboter.intersects(staub[i])){
                staub[i].setHidden(true);
                staubzaehler = staubzaehler+1;
                updateTextAnzeige(staubzaehler);
            }            
        }
        for (int i=0; i<47;i++){
            if (roboter.intersects(staub1[i])){
                staub1[i].setHidden(true);
                staubzaehler = staubzaehler+1;
                updateTextAnzeige(staubzaehler);
            }
        }
    }

    void pruefeRand(){
        if (roboter.intersects(randlinks)) {
            roboter.setDirection(Tools.randomNumber(0,180));
        }
        if (roboter.intersects(randrechts)) {
            roboter.setDirection(Tools.randomNumber(180,360));
        }
        if (roboter.intersects(randoben)) {
            roboter.setDirection(Tools.randomNumber(90,270));
        }
        if (roboter.intersects(randunten)) {
            roboter.setDirection(Tools.randomNumber(270,450));
        }
    }

    public void fahreInStation() {
        while (!station.contains(roboter)) {
            double richtung = Tools.getDirection( roboter.getCenterX(), roboter.getCenterY(),//yö
                    station.getCenterX() , station.getCenterY());
            roboter.setDirection(richtung);
            roboter.move(5);
            view.wait(50);
        }
    }

}
//yo