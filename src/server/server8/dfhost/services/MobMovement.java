package dfhost.services;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;


final class MobMovement {
    private static final Map<Integer,MobMovement> PROFILES = load();
    final float width, height, speed, accelerate, brake, wade, look;

    MobMovement(int width,int height,int speed,int accelerate,int brake,int wade,int look) {
        this.width = ratio(width,70,140);
        this.height = ratio(height,70,140);
        this.speed = ratio(speed,50,150);
        this.accelerate = ratio(accelerate,50,200);
        this.brake = ratio(brake,50,200);
        this.wade = ratio(wade,25,150);
        if(look<2 || look>8)throw new IllegalArgumentException("Invalid obstacle look-ahead");
        this.look=look;
    }

    private static float ratio(int value,int min,int max) {
        if(value<min || value>max)throw new IllegalArgumentException("Invalid movement percentage");
        return value/100f;
    }

    private static Map<Integer,MobMovement> load() {
        Map<Integer,MobMovement> profiles=new HashMap<>();
        String path=System.getProperty("dfhost.testMobMovement");
        if(path==null || !Files.isRegularFile(Paths.get(path)))return profiles;
        try {
            for(String line:Files.readAllLines(Paths.get(path),StandardCharsets.US_ASCII)) {
                if(line.isEmpty() || line.startsWith("#"))continue;
                String[] parts=line.split("\t",-1);
                if(parts.length!=8)throw new IllegalArgumentException("Invalid movement row");
                int id=Integer.parseInt(parts[0]);
                int[] values=new int[7];
                for(int i=0;i<values.length;i++)values[i]=Integer.parseInt(parts[i+1]);
                if(id<=0 || profiles.put(id,new MobMovement(values[0],values[1],values[2],values[3],
                        values[4],values[5],values[6]))!=null)throw new IllegalArgumentException("Invalid creature ID");
            }
            NativeServices.log("mob movement: loaded "+profiles.size()+" Test profiles");
        } catch(IOException|IllegalArgumentException e) {
            profiles.clear();
            NativeServices.log("mob movement: ignoring invalid Test profiles: "+e);
        }
        return profiles;
    }

    static MobMovement forType(int type) { return PROFILES.get(type); }

    WalkBodies.Shape footprint(WalkBodies.Shape original) {
        if(original==null || original.tile!=null || (width==1f && height==1f))return original;
        float[] scaled=original.cyl.clone();
        for(int i=0;i<original.n;i++) {
            int start=5*i;
            for(int j=0;j<3;j++)scaled[start+j]*=width;
            for(int j=3;j<5;j++)scaled[start+j]*=height;
        }
        return new WalkBodies.Shape(scaled,original.n,original.name,original.physics);
    }

    float travelSpeed(float nativeSpeed) { return Math.min(25f,nativeSpeed*speed); }
    float rampTime(float nativeTime,boolean moving) { return nativeTime/(moving ? accelerate : brake); }
}
