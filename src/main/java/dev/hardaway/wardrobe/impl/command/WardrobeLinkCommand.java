// Modified by MyTale (2026-11-26): new file. `/wardrobe link` tells the player where the source
// code of this modified version is published (GNU AGPL v3.0, section 13).
package dev.hardaway.wardrobe.impl.command;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class WardrobeLinkCommand extends AbstractPlayerCommand {

    private static final String SOURCE_URL = "https://github.com/HyThanoz/wardrobe/tree/mytale";

    public WardrobeLinkCommand() {
        super("link", "server.commands.wardrobe.link.description");
        this.setPermissionGroup(GameMode.Adventure);
    }

    @Override
    protected void execute(@Nonnull CommandContext context, @Nonnull Store<EntityStore> store, @Nonnull Ref<EntityStore> ref, @Nonnull PlayerRef playerRef, @Nonnull World world) {
        context.sendMessage(Message.join(
                Message.raw("Wardrobe is free software under the GNU AGPL v3.0. Source code at "),
                Message.raw(SOURCE_URL).link(SOURCE_URL)
        ));
    }
}
