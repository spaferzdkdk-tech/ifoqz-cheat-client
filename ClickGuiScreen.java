package dev.example.anchorpvp.gui;

import dev.example.anchorpvp.module.Module;
import dev.example.anchorpvp.module.ModuleManager;
import dev.example.anchorpvp.setting.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int W=440,H=300,SIDE=132,ROW=25;
    private int selected;
    public ClickGuiScreen(){super(Text.literal("Anchor PvP"));}
    private Module current(){
        List<Module> ms=ModuleManager.all();
        if(ms.isEmpty())return null;
        selected=Math.max(0,Math.min(selected,ms.size()-1));
        return ms.get(selected);
    }
    @Override public void render(DrawContext g,int mx,int my,float delta){
        g.fill(0,0,width,height,0x99050910);
        int x=(width-W)/2,y=(height-H)/2;
        g.fill(x,y,x+W,y+H,0xF0141721);
        g.fill(x,y,x+W,y+35,0xFF1B202D);
        g.fill(x,y+35,x+SIDE,y+H,0xFF10131C);
        g.fill(x+10,y+10,x+14,y+25,0xFF72D8C6);
        g.drawText(textRenderer,"VANTA  /  PVP",x+23,y+13,0xFFF0F3FA,false);
        g.drawText(textRenderer,"1.21.11  •  FABRIC",x+W-112,y+13,0xFF8993A8,false);
        List<Module> ms=ModuleManager.all();
        for(int i=0;i<ms.size();i++){
            Module m=ms.get(i);int ry=y+50+i*35;
            if(i==selected)g.fill(x+8,ry-5,x+SIDE-8,ry+23,0xFF283747);
            g.drawText(textRenderer,m.name(),x+17,ry+2,i==selected?0xFF8BE3D5:0xFFD4D9E5,false);
            g.fill(x+SIDE-22,ry+4,x+SIDE-14,ry+12,m.enabled()?0xFF69D8B3:0xFF505766);
        }
        Module m=current();int cx=x+SIDE+18,cw=W-SIDE-34;
        if(m!=null){
            g.drawText(textRenderer,m.name(),cx,y+50,0xFFF1F4FA,false);
            g.drawText(textRenderer,m.description(),cx,y+65,0xFF8993A8,false);
            int ty=y+89;g.fill(cx,ty,cx+cw,ty+25,m.enabled()?0xFF24483F:0xFF282C38);
            g.drawText(textRenderer,"Module enabled",cx+9,ty+8,0xFFE7ECF5,false);
            g.drawText(textRenderer,m.enabled()?"ON":"OFF",cx+cw-29,ty+8,0xFF78E0B8,false);
            int ry=y+125;
            for(Setting s:m.settings()){
                g.fill(cx,ry,cx+cw,ry+ROW-2,0xFF202530);
                g.drawText(textRenderer,s.name(),cx+9,ry+8,0xFFD8DEEA,false);
                String val=s.displayValue();
                g.drawText(textRenderer,val,cx+cw-textRenderer.getWidth(val)-9,ry+8,0xFF7EDBC8,false);
                ry+=ROW;
            }
        }
        g.drawText(textRenderer,"RIGHT SHIFT  close",x+13,y+H-17,0xFF697487,false);
        g.drawText(textRenderer,"Left click: toggle / increase  •  Right click: decrease",x+SIDE+18,y+H-17,0xFF697487,false);
        super.render(g,mx,my,delta);
    }
    @Override public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
    double mx = click.x();
    double my = click.y();
    int button = click.button();
        int x=(width-W)/2,y=(height-H)/2;
        if(button==0&&mx>=x+8&&mx<=x+SIDE-8){
            int i=(int)((my-(y+45))/35);
            if(i>=0&&i<ModuleManager.all().size()){selected=i;return true;}
        }
        Module m=current();
        if(m!=null&&mx>=x+SIDE+18&&mx<=x+W-16){
            int cx=x+SIDE+18,cw=W-SIDE-34,ty=y+89;
            if(my>=ty&&my<ty+25){m.toggle();return true;}
            int ry=y+125;
            for(Setting s:m.settings()){
                if(my>=ry&&my<ry+ROW-2){
                    if(s.type()==Setting.Type.BOOLEAN)s.toggle();
                    else if(s.type()==Setting.Type.MODE)s.cycle();
                    else s.adjust(button==1?-1:1);
                    return true;
                }
                ry+=ROW;
            }
        }
               return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
