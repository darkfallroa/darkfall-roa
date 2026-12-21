package dfhost.terrain;

import java.io.*;
import java.nio.file.*;


public final class EditorHeightMap {
    public interface Surface {float height(float x,float z);}
    public static File write(File directory,String name,float x,float z,Surface surface)throws IOException {
        if(!name.matches("worldedit_[0-9a-f]{24}"))throw new IllegalArgumentException("Not an editor mesh");
        int width=129,spacing=4,originX=(int)Math.floor(x)-256,originZ=(int)Math.floor(z)-256;
        float[] heights=new float[width*width];float min=Float.POSITIVE_INFINITY,max=Float.NEGATIVE_INFINITY;
        for(int row=0;row<width;row++)for(int col=0;col<width;col++){
            float h=surface.height(originX+col*spacing,originZ+row*spacing);
            if(!Float.isFinite(h) || h<=-100000 || h>=100000)h=Float.NaN;
            heights[row*width+col]=h;if(Float.isFinite(h)){min=Math.min(min,h);max=Math.max(max,h);}
        }
        if(!Float.isFinite(min))throw new IOException("No real terrain for aerial navigation");
        if(max-min<1)max=min+1;
        Path target=new File(directory,name+"_hmp").toPath(),temp=Files.createTempFile(directory.toPath(),"air-height-",".tmp");
        try {
            try(DataOutputStream out=new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(temp)))){
                out.writeInt(originX);out.writeInt(originZ);out.writeInt(heights.length);out.writeInt(width);
                out.writeFloat(spacing);out.writeFloat((width-1)*spacing);out.writeFloat(min);out.writeFloat(max);
                for(float h:heights)out.writeShort(Float.isFinite(h)?Math.max(-32767,Math.min(32767,Math.round((h-min)*65534/(max-min))-32767)):Short.MIN_VALUE);
            }
            Files.move(temp,target,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);
        }finally{Files.deleteIfExists(temp);}
        return target.toFile();
    }
    private EditorHeightMap(){}
}
