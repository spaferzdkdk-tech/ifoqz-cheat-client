package dev.example.anchorpvp.module.impl;

import dev.example.anchorpvp.module.Module;
import dev.example.anchorpvp.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

public final class AutoJumpResetModule extends Module {
    private final Setting groundOnly=add(Setting.bool("Only while grounded",true));
    private final Setting cooldown=add(Setting.number("Cooldown ticks",4,0,20,1));
    private int previousHurt,wait;
    public AutoJumpResetModule(){super("Auto JumpReset","Jump on the first eligible tick after damage.");}
    @Override public void onEnable(){previousHurt=0;wait=0;}
    @Override public void onTick(MinecraftClient mc){
        PlayerEntity p=mc.player;if(p==null)return;
        if(wait>0)wait--;
        int hurt=p.hurtTime;
        if(hurt>0&&previousHurt==0&&(!groundOnly.boolValue()||p.isOnGround())&&wait==0){
            p.jump();wait=(int)cooldown.value();
        }
        previousHurt=hurt;
    }
}
