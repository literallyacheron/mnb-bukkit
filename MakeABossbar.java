package dev.moonberry;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;

public class MakeABossbar {

    public void BossBarTest(){
        /** here we decide how its gonna look */
        BarColor bossbarColor = BarColor.GREEN;
        BarStyle bossbarStyle = BarStyle.SOLID;
        BarFlag bossbarFlags = BarFlag.DARKEN_SKY;
        String bossbarTitle = "This is the title!";
        
        /**and here we add it! */
        Bukkit.createBossBar(bossbarTitle, bossbarColor,  bossbarStyle, bossbarFlags);
    }

}
