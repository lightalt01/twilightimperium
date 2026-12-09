import java.util.ArrayList;

public class Planet {
    private String name;
    private short resource;
    private short influence;
    private short control;
    // units that are on the planet tile currently
    private ArrayList<String> units = new ArrayList<String>();
    private boolean empty;
    // i guess that if we have none (blue tile) the string will just be "false"
    private String anomaly;
    private String trait;

    public Planet(String name_i, short resource_i, short control_i, boolean empty_i, String anomaly_i, String trait_i) {
        name = name_i;
        resource = resource_i;
        control = control_i;
        empty = empty_i;
        anomaly = anomaly_i;
        trait = trait_i;
    }

    public String get_anomaly() {
        return anomaly;
    }

    public ArrayList<String> get_units() {
        return units;
    }

    public String get_name() {
        return name;
    }

    public short get_resource() {
        return resource;
    }

    public short get_influence() {
        return influence;
    }
}
