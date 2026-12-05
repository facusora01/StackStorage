package com.facusora.stackstorage.neoforge.gametest;

import com.facusora.stackstorage.quickstack.QuickStackHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Set;

/**
 * Quick stack end to end: a player two blocks from a container that already holds
 * diamonds should hand over their diamonds and keep everything else.
 */
public class QuickStackGameTests
{
    private static final BlockPos PLAYER = new BlockPos(1, 1, 5);
    private static final BlockPos CONTAINER = new BlockPos(3, 1, 5);

    public static void vanillaChestReceivesItems(GameTestHelper helper)
    {
        assertReceives(helper, Blocks.CHEST, true);
    }

    /** Iron Chests blocks only count through the stackstorage:quick_stack_targets tag. */
    public static void ironChestReceivesItems(GameTestHelper helper)
    {
        Identifier id = Identifier.fromNamespaceAndPath("ironchest", "iron_chest");
        if (!BuiltInRegistries.BLOCK.containsKey(id))
        {
            // Iron Chests is not in this dev run; drop its jar into neoforge/run/mods to cover it
            helper.succeed();
            return;
        }
        assertReceives(helper, BuiltInRegistries.BLOCK.getValue(id), true);
    }

    /** A container outside the tag (a hopper) is left alone, so the tag is what lets blocks in. */
    public static void untaggedContainerIsIgnored(GameTestHelper helper)
    {
        assertReceives(helper, Blocks.HOPPER, false);
    }

    private static void assertReceives(GameTestHelper helper, Block block, boolean expected)
    {
        helper.setBlock(CONTAINER, block);
        Container container = (Container) helper.getLevel().getBlockEntity(helper.absolutePos(CONTAINER));
        container.setItem(0, new ItemStack(Items.DIAMOND, 1));

        ServerPlayer player = helper.makeMockServerPlayerInLevel();
        BlockPos at = helper.absolutePos(PLAYER);
        player.teleportTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5);
        player.getInventory().setItem(0, new ItemStack(Items.DIAMOND, 10));
        player.getInventory().setItem(1, new ItemStack(Items.DIRT, 5));

        try
        {
            QuickStackHandler.performQuickStack(player, Set.of());
        }
        catch (RuntimeException e)
        {
            // The mock player has no mod channel, so the animation packet sent after the
            // transfer is refused. Real clients always have it: the channel is required.
            if (e.getMessage() == null || !e.getMessage().contains("may not be sent"))
                throw e;
        }

        int inContainer = container.getItem(0).getCount();
        String name = BuiltInRegistries.BLOCK.getKey(block).toString();
        if (expected)
        {
            check(helper, inContainer == 11, name + " should hold 11 diamonds, holds " + inContainer);
            check(helper, player.getInventory().getItem(0).isEmpty(), "player should have no diamonds left");
        }
        else
        {
            check(helper, inContainer == 1, name + " should be ignored, but holds " + inContainer + " diamonds");
        }
        check(helper, player.getInventory().getItem(1).getCount() == 5, "dirt should stay with the player");
        helper.succeed();
    }

    private static void check(GameTestHelper helper, boolean condition, String message)
    {
        helper.assertTrue(condition, Component.literal(message));
    }
}
