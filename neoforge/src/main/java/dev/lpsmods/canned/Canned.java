package dev.lpsmods.canned;


import dev.lpsmods.canned.datafixer.NeoForgeLegacyIds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(Constants.MOD_ID)
public class Canned {

    public Canned(IEventBus eventBus) {
        eventBus.addListener(this::commonSetup);
        eventBus.addListener(this::clientSetup);
        NeoForgeLegacyIds.registerLegacyAliases(eventBus);
    }

    private void commonSetup(FMLCommonSetupEvent event) {event.enqueueWork(Bootstrap::init);}

    private void clientSetup(FMLClientSetupEvent event) {event.enqueueWork(ClientCanned::init);}
}