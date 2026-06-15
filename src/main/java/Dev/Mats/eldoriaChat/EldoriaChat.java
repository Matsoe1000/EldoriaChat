package Dev.Mats.eldoriaChat;

import Dev.Mats.eldoriaChat.commands.ChatOffCommand;
import Dev.Mats.eldoriaChat.commands.ChatOnCommand;
import Dev.Mats.eldoriaChat.listeners.ChatListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class EldoriaChat extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("Chatoff").setExecutor(new ChatOffCommand());
        getCommand("Chaton").setExecutor(new ChatOnCommand());

        getServer().getPluginManager().registerEvents(
                new ChatListener(),
                this
        );
    }

    @Override
    public void onDisable() {
    }
}
