package dev.example.anchorpvp.module.impl;

import dev.example.anchorpvp.module.Module;
import dev.example.anchorpvp.setting.Setting;
import dev.example.anchorpvp.util.CombatUtil;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class AnchorAuraModule extends Module {
    private final Setting range=add(Setting.number("Target range",4.0,2.0,6.0,0.5));
    private final Setting delay=add(Setting.number("Action delay ticks",2,0,20,1));
    private final Setting selfRange=add(Setting.number("Minimum self distance",4.0,2.0,8.0,0.5));
    private final Setting detonate=add(Setting.bool("Auto detonate",true));
    private int timer;
    public AnchorAuraModule(){super("Anchor Aura","Places, charges and detonates respawn anchors near a target. Use only where allowed.");}
    @Override public void onEnable(){timer=0;}
    @Override public void onTick(MinecraftClient mc){
        PlayerEntity self=mc.player;if(self==null||mc.world==null||mc.interactionManager==null)return;
        PlayerEntity target=CombatUtil.nearestTarget(mc,range.value());
        if(target==null||timer>0){if(timer>0)timer--;return;}
        // Anchors explode outside the Nether. Never detonate when the player is too close.
        boolean anchorExplodes=!mc.world.getRegistryKey().equals(World.NETHER);
        BlockPos center=target.getBlockPos();
        for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++)for(int dy=-1;dy<=1;dy++){
            BlockPos pos=center.add(dx,dy,dz);
            if(pos.getSquaredDistance(self.getBlockPos())<selfRange.value()*selfRange.value())continue;
            var state=mc.world.getBlockState(pos);
            if(state.isOf(Blocks.RESPAWN_ANCHOR)){
                int charges=state.get(RespawnAnchorBlock.CHARGES);
                if(charges==0){
                    int glow=CombatUtil.findHotbar(mc,Items.GLOWSTONE);
                    if(glow>=0){CombatUtil.useOnBlock(mc,pos,glow);timer=(int)delay.value();return;}
                }else if(detonate.boolValue()&&anchorExplodes){
                    int hand=mc.player.getInventory().getSelectedSlot();
                    CombatUtil.useOnBlock(mc,pos,hand);timer=(int)delay.value();return;
                }
                continue;
            }
            if(!state.isAir()||!mc.world.getBlockState(pos.down()).isSolidBlock(mc.world,pos.down()))continue;
            int anchor=CombatUtil.findHotbar(mc,Items.RESPAWN_ANCHOR);
            if(anchor>=0){CombatUtil.useOnBlock(mc,pos.down(),anchor);timer=(int)delay.value();return;}
        }
    }
}
