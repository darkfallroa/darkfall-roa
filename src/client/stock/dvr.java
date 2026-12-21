// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectGlobalSkyObjectAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dvr
extends dvk
implements cgj {
    public static final int zrz = 1;
    private boolean zsa = false;
    private SFSpecialEffectGlobalSkyObjectAtom zsb;
    private String zsc = "planets/stardome2.xml";
    private float zsd = 1.0f;

    public dvr() {
        this.ObjectType = 90;
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_STARDOME;
        brk.aad(this.zpf);
        this.GUID = net.bpfr;
    }

    @Override
    public void initialize() {
        this.atr(true);
        this.jto();
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.jto();
        if (this.zsb != null) {
            float f = Math.abs((float)Math.sin(sFGameTime.TotalTime));
            SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, this.zsd);
            this.zsb.setSkyObjectColor(sFColorRGBA);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.zsb != null) {
            this.MessageDelegator.aoi(this.zsb.getGUID());
        }
    }

    public SFSpecialEffectGlobalSkyObjectAtom juq() {
        return this.zsb;
    }

    @Override
    public void jto() {
        if (this.znf == 0) {
            return;
        }
        if ((this.znf & 2) != 0) {
            if (this.zsa) {
                if (this.zsb != null) {
                    return;
                }
                this.zsb = new SFSpecialEffectGlobalSkyObjectAtom();
                this.zsb.setLogicalDistance(150.0f);
                this.zsb.setPosition(new SFVector3(0.0f, 0.0f, 0.0f));
                this.zsb.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
                this.zsb.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                this.zsb.setSkyObjectColor(SFColorRGBA.BRIGHT_WHITE);
                this.zsb.setXMLName(this.zsc);
                this.zsb.setRenderAfterPlanets(false);
                this.zsb.setGUID(this.MessageDelegator.kbu());
                this.MessageDelegator.aaa(this.zsb);
            } else {
                if (this.zsb == null) {
                    return;
                }
                this.MessageDelegator.aoi(this.zsb.getGUID());
                this.zsb = null;
            }
        }
        this.znf = 0;
    }

    @Override
    public Object aqk(int n) {
        switch (n) {
            case 1: {
                return this.zsa;
            }
        }
        nhv.aav(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n);
        assert (false);
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
        switch (n) {
            case 1: {
                this.atr((Boolean)object);
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n);
                assert (false);
                break;
            }
        }
    }

    public boolean jur() {
        return this.zsa;
    }

    public void atr(boolean bl) {
        this.znf |= 2;
        this.zsa = bl;
    }

    public float jus() {
        return this.zsd;
    }

    public void aps(float f) {
        this.zsd = f;
    }
}

