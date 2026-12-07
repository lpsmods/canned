package dev.lpsmods.canned;

import com.mrcrayfish.framework.FrameworkSetup;
import dev.lpsmods.canned.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class Canned implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FrameworkSetup.run();
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
