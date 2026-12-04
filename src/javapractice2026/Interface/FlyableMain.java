package javapractice2026.Interface;

public class FlyableMain {
    public static void main(String[] args){
        SpaceCraft spacecraft = new SpaceCraft();
        Airplane airplane = new Airplane();
        Helicopter helicopter = new Helicopter();

        spacecraft.fly_obj();
        airplane.fly_obj();
        helicopter.fly_obj();
    }
}
