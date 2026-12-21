package dev.example.anchorpvp.module.impl;

import dev.example.anchorpvp.module.Module;
import dev.example.anchorpvp.setting.Setting;
import dev.example.anchorpvp.util.CombatUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

public final class TotemHitModule extends Module {
    private final Setting range=add(Setting.number("Target range",3.5,2.0,6.0,0.5));
    private final Setting delay=add(Setting.number("Attack delay ticks",1,0,10,1));
    private final Setting requireCooldown=add(Setting.bool("Wait for attack cooldown",true));
    private int timer;
    public TotemHitModule(){super("Totem Hit","Repeatedly sends normal attack interactions to the nearest player in range.");}
    @Override public void onEnable(){timer=0;}
    @Override public void onTick(MinecraftClient mc){
        PlayerEntity self=mc.player;if(self==null||mc.interactionManager==null)return;
        if(timer>0){timer--;return;}
        PlayerEntity target=CombatUtil.nearestTarget(mc,range.value());
        if(target==null)return;
        if(requireCooldown.boolValue()&&self.getAttackCooldownProgress(0.0f)<0.9f)return;
        CombatUtil.attack(mc,target);
        timer=(int)delay.value();
    }
}
