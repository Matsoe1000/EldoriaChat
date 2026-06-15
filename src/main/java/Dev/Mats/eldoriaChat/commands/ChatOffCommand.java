package Dev.Mats.eldoriaChat.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ChatOffCommand implements CommandExecutor {

    public static boolean chatEnabled = true;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("chat.admin")) {
            sender.sendMessage(ChatColor.RED + "Je hebt hier geen permissie voor.");
            return true;
        }

        chatEnabled = false;

        sender.getServer().broadcastMessage(
                ChatColor.RED + "De chat is uitgeschakeld door een stafflid."
        );

        return true;
    }
}