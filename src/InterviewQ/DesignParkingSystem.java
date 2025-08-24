package InterviewQ;

public class DesignParkingSystem {
    static int bigTotalParkingSlot;
    static int mediumTotalParkingSlot;
    static int smallTotalParkingSlot;

    public DesignParkingSystem(int big, int medium, int small) {
        bigTotalParkingSlot = big;
        mediumTotalParkingSlot = medium;
        smallTotalParkingSlot = small;
    }

    public boolean addCar(int carType) {
        switch (carType){
            case 1:
                if(bigTotalParkingSlot > 0){
                    bigTotalParkingSlot--;
                    return true;
                }
                break;
            case 2:
                if(mediumTotalParkingSlot > 0){
                    mediumTotalParkingSlot--;
                    return true;
                }
                break;
            case 3:
                if(smallTotalParkingSlot > 0){
                    smallTotalParkingSlot--;
                    return true;
                }
                break;
        }
        return false;
    }
}
