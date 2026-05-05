
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;

// --- STEP 1: INHERITANCE HIERARCHY ---
class SmartDevice {
    protected String name;
    protected boolean isOn = false;

    public SmartDevice(String name) { this.name = name; }

    public String getName() { return name; }
    public boolean isOn() { return isOn; }

    // Logic for Power and Logging
    public String setPower(boolean state) {
        this.isOn = state;
        String status = isOn ? "RUNNING [ON]" : "STANDBY [OFF]";
        String logMsg = "[SYSTEM LOG] Type: " + this.getClass().getSimpleName() +
                " | Name: " + name + " | Status: " + status;

        // Output to standard IDE console
        System.out.println(logMsg);
        return logMsg;
    }
}

// Specialized Subclasses (Inheritance)
class KitchenAppliance extends SmartDevice { public KitchenAppliance(String n) { super(n); } }
class Entertainment extends SmartDevice { public Entertainment(String n) { super(n); } }
class Security extends SmartDevice { public Security(String n) { super(n); } }
class Climate extends SmartDevice { public Climate(String n) { super(n); } }
