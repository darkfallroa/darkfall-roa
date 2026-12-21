// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectGlobalSkyObjectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class dvu
extends dvk {
    private SFSpecialEffectGlobalSkyObjectAtom zsp;
    private SFSpecialEffectGlobalSkyObjectAtom zsq;
    private String zsr = "planets/planetary_ring_01.xml";
    private String zss = "planets/planetary_ring_02.xml";

    public dvu() {
        this.ObjectType = 91;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.zsp = new SFSpecialEffectGlobalSkyObjectAtom();
        this.zsp.setGUID(this.MessageDelegator.kbu());
        this.zsp.setXMLName(this.zsr);
        this.zsp.setLogicalDistance(200.0f);
        this.zsp.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        this.zsp.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
        this.zsp.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        this.zsp.setSkyObjectColor(SFColorRGBA.BRIGHT_WHITE);
        this.zsp.setRenderAfterPlanets(true);
        this.MessageDelegator.aaa(this.zsp);
        this.zsq = new SFSpecialEffectGlobalSkyObjectAtom();
        this.zsq.setGUID(this.MessageDelegator.kbu());
        this.zsq.setXMLName(this.zss);
        this.zsq.setLogicalDistance(250.0f);
        this.zsq.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        this.zsq.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
        this.zsq.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        this.zsq.setSkyObjectColor(SFColorRGBA.BRIGHT_WHITE);
        this.zsq.setRenderAfterPlanets(true);
        this.MessageDelegator.aaa(this.zsq);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.aoi(this.zsp.getGUID());
        this.MessageDelegator.aoi(this.zsq.getGUID());
    }

    @Override
    public Object aqk(int n) {
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
    }
}

