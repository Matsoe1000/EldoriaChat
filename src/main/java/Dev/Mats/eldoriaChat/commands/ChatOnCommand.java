package Dev.Mats.eldoriaChat.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ChatOnCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!sender.hasPermission("chat.admin")) {
            sender.sendMessage("§cJe hebt hier geen permissie voor.");
            return true;
        }

        ChatOffCommand.chatEnabled = true;

        sender.getServer().broadcastMessage(
                "§aDe chat is weer ingeschakeld."
        );

        return true;
    }
}