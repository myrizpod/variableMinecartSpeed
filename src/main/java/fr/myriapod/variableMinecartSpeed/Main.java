package fr.myriapod.variableMinecartSpeed;

import org.bukkit.Bukkit;
import org.bukkit.entity.Minecart;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.vehicle.VehicleEnterEvent;
import org.bukkit.event.vehicle.VehicleExitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin implements Listener {

    private double maxSpeed;
    private double railMultiplier;

    private double defaultSpeed;
    private double defaultMultiplier;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void enterMinecartEvent(VehicleEnterEvent event) {
        if (event.getVehicle() instanceof Minecart minecart) {
            minecart.setMaxSpeed(maxSpeed);
            minecart.setPoweredRailAccelerationMultiplier(railMultiplier);
        }
    }

    @EventHandler
    public void exitMinecartEvent(VehicleExitEvent event) {
        if (event.getVehicle() instanceof Minecart minecart) {
            minecart.setMaxSpeed(defaultSpeed);
            minecart.setPoweredRailAccelerationMultiplier(defaultMultiplier);
        }
    }

    private void loadConfig() {
        maxSpeed = getConfig().getDouble("max_speed");
        railMultiplier = getConfig().getDouble("rail_multiplier");
        defaultSpeed = getConfig().getDouble("default_speed");
        defaultMultiplier = getConfig().getDouble("default_multiplier");
    }

}
