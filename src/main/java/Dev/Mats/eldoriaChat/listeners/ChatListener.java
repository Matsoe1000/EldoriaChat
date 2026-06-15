package Dev.Mats.eldoriaChat.listeners;

import Dev.Mats.eldoriaChat.commands.ChatOffCommand;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {

        if (ChatOffCommand.chatEnabled) {
            return;
        }

        if (event.getPlayer().hasPermission("chat.bypass")) {
            return;
        }

        event.setCancelled(true);
        event.getPlayer().sendMessage("§cDe chat staat momenteel uit.");
    }
}