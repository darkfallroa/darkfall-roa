package dfhost.quests;


public final class QuestPortalPlacement {
    public interface World {
        float floor(float x,float y,float z);
        boolean clear(float nx,float ny,float nz,float x,float y,float z);
    }
    public static float[] pick(float nx,float ny,float nz,float fx,float fz,float px,float pz,World world){
        return pick(nx,ny,nz,fx,fz,px,pz,0,2f,world);
    }
    public static float[] pick(float nx,float ny,float nz,float fx,float fz,float px,float pz,int preference,float offset,World world){
        float length=(float)Math.hypot(fx,fz);if(length<.001f){fx=0;fz=1;length=1;}
        float rightX=fz/length,rightZ=-fx/length;
        for(float distance:new float[]{offset,offset+.5f,offset+1f})for(int side:preference==0?new int[]{1,-1}:new int[]{preference}){
            float x=nx+rightX*distance*side,z=nz+rightZ*distance*side;
            if(Math.hypot(x-px,z-pz)<1.8)continue;
            float y=world.floor(x,ny,z);if(!Float.isFinite(y)||Math.abs(y-ny)>1)continue;
            boolean flat=true;
            for(float[] edge:new float[][]{{.65f,0},{-.65f,0},{0,.65f},{0,-.65f}}){
                float floor=world.floor(x+edge[0],y,z+edge[1]);
                if(!Float.isFinite(floor)||Math.abs(floor-y)>.35f){flat=false;break;}
            }
            if(flat&&world.clear(nx,ny,nz,x,y,z))return new float[]{x,y+.05f,z};
        }
        return null;
    }
    private QuestPortalPlacement(){}
}
