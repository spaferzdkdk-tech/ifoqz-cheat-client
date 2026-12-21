package dev.example.anchorpvp.module;

import dev.example.anchorpvp.setting.Setting;
import net.minecraft.client.MinecraftClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {
    private final String name, description;
    private final List<Setting> settings = new ArrayList<>();
    private boolean enabled;
    protected Module(String name,String description){this.name=name;this.description=description;}
    protected final Setting add(Setting s){settings.add(s);return s;}
    public String name(){return name;}
    public String description(){return description;}
    public boolean enabled(){return enabled;}
    public List<Setting> settings(){return Collections.unmodifiableList(settings);}
    public void setEnabled(boolean v){if(enabled==v)return;enabled=v;if(v)onEnable();else onDisable();}
    public void toggle(){setEnabled(!enabled);}
    public void onEnable(){}
    public void onDisable(){}
    public void onTick(MinecraftClient client){}
}
