package dev.example.anchorpvp.module.impl;

import dev.example.anchorpvp.module.Module;
import dev.example.anchorpvp.setting.Setting;
import dev.example.anchorpvp.util.CombatUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class FastCrystalModule extends Module {
    private final Setting range=add(Setting.number("Target range",4.5,2.0,6.0,0.5));
    private final Setting placeDelay=add(Setting.number("Place delay ticks",0,0,5,1));
    private final Setting attackDelay=add(Setting.number("Attack delay ticks",0,0,5,1));
    private final Setting attackCrystals=add(Setting.bool("Attack nearby crystals",true));
    private int placeTimer,attackTimer;
    public FastCrystalModule(){super("Fast Crystal","Places crystals on valid obsidian/bedrock bases and attacks crystals near target.");}
    @Override public void onEnable(){placeTimer=attackTimer=0;}
    @Override public void onTick(MinecraftClient mc){
        PlayerEntity self=mc.player;if(self==null||mc.world==null||mc.interactionManager==null)return;
        PlayerEntity target=CombatUtil.nearestTarget(mc,range.value());
        if(target==null)return;
        if(attackTimer>0)attackTimer--;
        if(attackCrystals.boolValue()&&attackTimer==0){
            for(EndCrystalEntity crystal:mc.world.getEntitiesByClass(EndCrystalEntity.class,
                    target.getBoundingBox().expand(3.0),e->true)){
                if(crystal.squaredDistanceTo(self)<=36.0&&crystal.squaredDistanceTo(target)<=25.0){
                    CombatUtil.attack(mc,crystal);attackTimer=(int)attackDelay.value();return;
                }
            }
        }
        if(placeTimer>0){placeTimer--;return;}
        int crystalSlot=CombatUtil.findHotbar(mc,Items.END_CRYSTAL);
        if(crystalSlot<0)return;
        BlockPos center=target.getBlockPos();
        for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++)for(int dy=-1;dy<=1;dy++){
            BlockPos base=center.add(dx,dy,dz);
            var state=mc.world.getBlockState(base);
            if(!(state.isOf(net.minecraft.block.Blocks.OBSIDIAN)||state.isOf(net.minecraft.block.Blocks.BEDROCK)))continue;
            if(!mc.world.getBlockState(base.up()).isAir()||!mc.world.getBlockState(base.up(2)).isAir())continue;
            if(base.getSquaredDistance(target.getBlockPos())>16.0)continue;
            CombatUtil.useOnBlock(mc,base,crystalSlot);
            placeTimer=(int)placeDelay.value();return;
        }
    }
}
