package dev.moonberry;

import org.bukkit.plugin.java.JavaPlugin;

/** this is what runs 24/7 in our plugin  */
/** don't add too much here, or it will lag  */
public class Main extends JavaPlugin {
    @Override
    public void onEnable() {
        /** this sends a message to the PANEL, not chat */
        /** getLogger().info("message"); */
        getLogger().info("Hi MoonberrySMP!");

        /** registering our command */
        this.getCommand("sendmessage").setExecutor(new Executor());
    }
    @Override
    public void onDisable() {
        getLogger().info("Byebye MoonberrySMP!");
    }
    }
    

