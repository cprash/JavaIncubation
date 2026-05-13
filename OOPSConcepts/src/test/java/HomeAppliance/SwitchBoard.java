package HomeAppliance;

import HomeAppliance.appliances.Fan;
import HomeAppliance.appliances.Laptop;
import HomeAppliance.appliances.Light;
import HomeAppliance.appliances.TV;
import com.epam.HomeTasks.Bouquet.Flowers.FlowerFactory;

import java.util.Map;

public class SwitchBoard {
    Map<String, Boolean> switchBoard;

    private float power;

    public SwitchBoard(Map<String, Boolean> switchBoard) {
        this.switchBoard = switchBoard;
    }

    public Map<String, Boolean> getSwitchBoard() {
        return switchBoard;
    }

    public void setSwitchBoard(Map<String, Boolean> switchBoard) {
        this.switchBoard = switchBoard;
    }

    public float calculateCurrentPower() {
        for (Map.Entry eS : switchBoard.entrySet()) {
            if (eS.getValue().toString().equalsIgnoreCase("true")) {
                switch (eS.getKey().toString()) {
                    case "Fan":
                        power = power + new Fan().getPowerInWatts();
                        break;
                    case "Light":
                        power = power + new Light().getPowerInWatts();
                        break;
                    case "TV":
                        power = power + new TV().getPowerInWatts();
                        break;
                    case "Laptop":
                        power = power + new Laptop().getPowerInWatts();
                }
            }
        }
        return power;
    }


}
