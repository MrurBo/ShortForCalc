package me.mrurbo.shortforcalc

import org.bukkit.plugin.java.JavaPlugin

class Shortforcalc : JavaPlugin() {

    override fun onEnable() {
        val calc = CalcCommand()
        registerCommand(
            "calc",
            calc
        )
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
