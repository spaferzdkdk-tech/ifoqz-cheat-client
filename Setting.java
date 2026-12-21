package dev.example.anchorpvp.setting;

public final class Setting {
    public enum Type { BOOLEAN, NUMBER, MODE }
    private final String name;
    private final Type type;
    private boolean boolValue;
    private double value, min, max, step;
    private final String[] modes;
    private int modeIndex;

    private Setting(String n, boolean v) { name=n; type=Type.BOOLEAN; boolValue=v; modes=new String[0]; }
    private Setting(String n, double v, double lo, double hi, double st) {
        name=n; type=Type.NUMBER; value=v; min=lo; max=hi; step=st; modes=new String[0];
    }
    private Setting(String n, String... opts) { name=n; type=Type.MODE; modes=opts; }
    public static Setting bool(String n, boolean v) { return new Setting(n,v); }
    public static Setting number(String n,double v,double lo,double hi,double st) { return new Setting(n,v,lo,hi,st); }
    public static Setting mode(String n,String... opts) { return new Setting(n,opts); }
    public String name(){return name;}
    public Type type(){return type;}
    public boolean boolValue(){return boolValue;}
    public double value(){return value;}
    public void toggle(){if(type==Type.BOOLEAN) boolValue=!boolValue;}
    public void cycle(){if(type==Type.MODE && modes.length>0) modeIndex=(modeIndex+1)%modes.length;}
    public void adjust(double d){if(type==Type.NUMBER) value=Math.max(min,Math.min(max,value+step*d));}
    public String displayValue(){
        return switch(type){
            case BOOLEAN -> boolValue?"ON":"OFF";
            case NUMBER -> String.format(java.util.Locale.ROOT,"%.1f",value);
            case MODE -> modes.length==0?"-":modes[modeIndex];
        };
    }
}
