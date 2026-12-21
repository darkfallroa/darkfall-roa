// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectGlobalSkyObjectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ayd
extends dt
implements lct {
    public static final int bpn = 1;
    private boolean bpo = false;
    private SFSpecialEffectGlobalSkyObjectAtom bpp;
    private String bpq = "planets/stardome2.xml";
    private float bpr = 1.0f;

    public ayd() {
        this.ObjectType = 90;
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_STARDOME;
        ejd.c(this.gg);
        this.GUID = bvd.cYW;
    }

    @Override
    public void initialize() {
        this.bT(true);
        this.ci();
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ci();
        if (this.bpp != null) {
            float f2 = Math.abs((float)Math.sin(sFGameTime.TotalTime));
            SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, this.bpr);
            this.bpp.setSkyObjectColor(sFColorRGBA);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.bpp != null) {
            this.MessageDelegator.bv(this.bpp.getGUID());
        }
    }

    public SFSpecialEffectGlobalSkyObjectAtom Gx() {
        return this.bpp;
    }

    @Override
    public void ci() {
        if (this.ge == 0) {
            return;
        }
        if ((this.ge & 2) != 0) {
            if (this.bpo) {
                if (this.bpp != null) {
                    return;
                }
                this.bpp = new SFSpecialEffectGlobalSkyObjectAtom();
                this.bpp.setLogicalDistance(150.0f);
                this.bpp.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
                this.bpp.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
                this.bpp.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                this.bpp.setSkyObjectColor(SFColorRGBA.BRIGHT_WHITE);
                this.bpp.setXMLName(this.bpq);
                this.bpp.setRenderAfterPlanets(false);
                this.bpp.setGUID(this.MessageDelegator.DT());
                this.MessageDelegator.a(this.bpp);
            } else {
                if (this.bpp == null) {
                    return;
                }
                this.MessageDelegator.bv(this.bpp.getGUID());
                this.bpp = null;
            }
        }
        this.ge = 0;
    }

    @Override
    public Object C(int n2) {
        switch (n2) {
            case 1: {
                return this.bpo;
            }
        }
        dkh.c(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n2);
        assert (false);
        return null;
    }

    @Override
    public void a(int n2, Object object) {
        switch (n2) {
            case 1: {
                this.bT((Boolean)object);
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n2);
                assert (false);
                break;
            }
        }
    }

    public boolean Gy() {
        return this.bpo;
    }

    public void bT(boolean bl2) {
        this.ge |= 2;
        this.bpo = bl2;
    }

    public float getAlpha() {
        return this.bpr;
    }

    public void bL(float f2) {
        this.bpr = f2;
    }
}

