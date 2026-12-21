package dfhost.world;


public final class SpawnGenerator {
    public final float[] position;
    public final int seconds,count;
    public final float radius;
    public final String resource;
    public final boolean enabled;
    public SpawnGenerator(String spec){
        String[] p=spec.split("\\|",-1);
        if(p.length!=3 && p.length!=6)throw new IllegalArgumentException("Invalid generator record");
        position=WorldEditStore.coordinates(p[0]);seconds=Integer.parseInt(p[1]);resource=p[2];
        count=p.length==3?1:Integer.parseInt(p[3]);radius=p.length==3?0:Float.parseFloat(p[4]);
        if(p.length==6 && !p[5].equals("true") && !p[5].equals("false"))throw new IllegalArgumentException("Invalid generator state");
        enabled=p.length==3 || Boolean.parseBoolean(p[5]);
        if(seconds<60 || seconds>86400 || count<1 || count>16 || !Float.isFinite(radius) || radius<0 || radius>50
                || (count>1 && radius<2) || resource.length()>128 || !resource.startsWith("r_") || resource.indexOf('\n')>=0)
            throw new IllegalArgumentException("Generator: 1-16 monsters, 60-86400 seconds, spread 2-50m for groups");
    }
    public String encode(){return WorldEditStore.position(position[0],position[1],position[2])+"|"+seconds+"|"+resource+"|"+count+"|"+radius+"|"+enabled;}
    public SpawnGenerator enabled(boolean value){
        return new SpawnGenerator(WorldEditStore.position(position[0],position[1],position[2])+"|"+seconds+"|"+resource+"|"+count+"|"+radius+"|"+value);
    }
    public float[] candidate(int index){
        if(index==0 || radius==0)return position.clone();
        double angle=index*2.3999632297,r=radius*Math.sqrt(index/(double)(count-1));
        return new float[]{position[0]+(float)(Math.cos(angle)*r),position[1],position[2]+(float)(Math.sin(angle)*r)};
    }
}
