// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectGlobalSkyObjectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class ehb
extends dt {
    private SFSpecialEffectGlobalSkyObjectAtom flG;
    private SFSpecialEffectGlobalSkyObjectAtom flH;
    private String flI = "planets/planetary_ring_01.xml";
    private String flJ = "planets/planetary_ring_02.xml";

    public ehb() {
        this.ObjectType = 91;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.flG = new SFSpecialEffectGlobalSkyObjectAtom();
        this.flG.setGUID(this.MessageDelegator.DT());
        this.flG.setXMLName(this.flI);
        this.flG.setLogicalDistance(200.0f);
        this.flG.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        this.flG.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
        this.flG.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        this.flG.setSkyObjectColor(SFColorRGBA.BRIGHT_WHITE);
        this.flG.setRenderAfterPlanets(true);
        this.MessageDelegator.a(this.flG);
        this.flH = new SFSpecialEffectGlobalSkyObjectAtom();
        this.flH.setGUID(this.MessageDelegator.DT());
        this.flH.setXMLName(this.flJ);
        this.flH.setLogicalDistance(250.0f);
        this.flH.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
        this.flH.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
        this.flH.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        this.flH.setSkyObjectColor(SFColorRGBA.BRIGHT_WHITE);
        this.flH.setRenderAfterPlanets(true);
        this.MessageDelegator.a(this.flH);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bv(this.flG.getGUID());
        this.MessageDelegator.bv(this.flH.getGUID());
    }

    @Override
    public Object C(int n2) {
        return null;
    }

    @Override
    public void a(int n2, Object object) {
    }
}

