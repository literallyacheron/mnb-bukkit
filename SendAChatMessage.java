package dev.moonberry;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class SendAChatMessage{

    //* void means it doesnt give any message back to the code */
    public void BroadCastHi(){

        /** Bukkit.broadcastMessage because our server runs on Bukkit Messages, not vanilla */
        Bukkit.broadcastMessage("Hi everyone!");
        Bukkit.broadcastMessage("- From achsy");
    }
}

class Executor implements CommandExecutor{
    /** Now, we're gonna add the command here (what it does) */
    @Override
    public boolean onCommand(CommandSender sender, Command sendmessage, String label, String[] args) {
        SendAChatMessage hi = new SendAChatMessage();
        hi.BroadCastHi();

        /** return true tells the server that the command was finished */
        return true;
        }
}