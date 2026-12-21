package dev.example.anchorpvp.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class CombatUtil {
    private CombatUtil(){}
    public static PlayerEntity nearestTarget(MinecraftClient mc,double range){
        if(mc.player==null||mc.world==null)return null;
        double max=range*range;
        PlayerEntity best=null;
        for(PlayerEntity p:mc.world.getPlayers()){
            if(p==mc.player||!p.isAlive()||p.isSpectator())continue;
            double d=mc.player.squaredDistanceTo(p);
            if(d<=max&&(best==null||d<mc.player.squaredDistanceTo(best)))best=p;
        }
        return best;
    }
    public static int findHotbar(MinecraftClient mc,Item item){
        if(mc.player==null)return -1;
        for(int i=0;i<9;i++){
            ItemStack stack=mc.player.getInventory().getStack(i);
            if(!stack.isEmpty()&&stack.isOf(item))return i;
        }
        return -1;
    }
    public static boolean useBlock(MinecraftClient mc,BlockPos pos,Direction side,int slot){
        if(mc.player==null||mc.interactionManager==null||slot<0)return false;
        int old=mc.player.getInventory().getSelectedSlot();
        mc.player.getInventory().setSelectedSlot(slot);
        Vec3d hit=Vec3d.ofCenter(pos).add(0,side==Direction.UP?0.5:-0.5,0);
        BlockHitResult bhr=new BlockHitResult(hit,side,pos,false);
        mc.interactionManager.interactBlock(mc.player,Hand.MAIN_HAND,bhr);
        mc.player.getInventory().setSelectedSlot(old);
        return true;
    }
    public static boolean useOnBlock(MinecraftClient mc,BlockPos pos,int slot){
        return useBlock(mc,pos,Direction.UP,slot);
    }
    public static void attack(MinecraftClient mc,net.minecraft.entity.Entity entity){
        if(mc.player!=null&&mc.interactionManager!=null)mc.interactionManager.attackEntity(mc.player,entity);
    }
}
