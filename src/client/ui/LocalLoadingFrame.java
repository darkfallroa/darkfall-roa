import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector2;

/** The custom title texture has its own dimensions; city textures remain native. */
public final class LocalLoadingFrame {
    private static final float WIDTH=3840,HEIGHT=2160;
    static float[] fit(int width,int height){
        float scale=Math.min(Math.max(1,width)/WIDTH,Math.max(1,height)/HEIGHT);
        return new float[]{scale,(width-WIDTH*scale)/2,(height-HEIGHT*scale)/2};
    }
    public static void layout(SFSpecialEffectRenderEffect2DAtom art){
        if(art==null || !"loading_screen_agon.dds".equals(art.getTextureName()))return;
        float scale=Math.min(SFDarkfallConfig.bpja/WIDTH,SFDarkfallConfig.bpjb/HEIGHT);
        if(art.getScaling().x!=scale || art.getScaling().y!=scale)art.setScaling(new SFVector2(scale,scale));
        float x=(SFDarkfallConfig.bpja-WIDTH*scale)/2,y=(SFDarkfallConfig.bpjb-HEIGHT*scale)/2;
        if(art.getTranslation().x!=x || art.getTranslation().y!=y)art.setTranslation(new SFVector2(x,y));
    }
}
