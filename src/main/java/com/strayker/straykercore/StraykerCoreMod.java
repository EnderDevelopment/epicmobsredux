package com.strayker.straykercore;

import com.mojang.brigadier.Command;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("straykercore")
public final class StraykerCoreMod {
    public static final String MOD_ID = "straykercore";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<Item> STRAYKER_GEM = ITEMS.register("strayker_gem",
            () -> new Item(new Item.Properties().setId(ITEMS.key("strayker_gem")).rarity(Rarity.EPIC)));

    public StraykerCoreMod(FMLJavaModLoadingContext context) {
        ITEMS.register(context.getModBusGroup());
        BuildCreativeModeTabContentsEvent.BUS.addListener(StraykerCoreMod::addCreative);
        RegisterCommandsEvent.BUS.addListener(StraykerCoreMod::onRegisterCommands);
        PlayerEvent.PlayerLoggedInEvent.BUS.addListener(StraykerCoreMod::onPlayerJoin);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(STRAYKER_GEM);
        }
    }

    private static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("strayker").executes(context -> {
            context.getSource().sendSuccess(() -> Component.literal("Strayker Core is loaded!"), false);
            return Command.SINGLE_SUCCESS;
        }));
    }

    private static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            player.sendSystemMessage(Component.literal("Welcome to the Strayker server!"));
        }
    }
}
