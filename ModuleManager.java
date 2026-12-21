package dev.example.anchorpvp.module;

import dev.example.anchorpvp.module.impl.*;
import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private static final List<Module> MODULES=new ArrayList<>();
    private ModuleManager(){}
    public static void init(){
        MODULES.clear();
        MODULES.add(new AnchorAuraModule());
        MODULES.add(new TotemHitModule());
        MODULES.add(new AutoJumpResetModule());
        MODULES.add(new FastCrystalModule());
    }
    public static List<Module> all(){return Collections.unmodifiableList(MODULES);}
    public static void tick(MinecraftClient client){for(Module m:MODULES)if(m.enabled())m.onTick(client);}
}
