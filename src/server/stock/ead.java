// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderboxAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class ead
extends dt
implements lct {
    public static final int fax = 1;
    public static final int fay = 2;
    SFSpecialEffectRenderboxAtom faz;
    private boolean faA;
    private float faB = 0.0f;
    float faC = 0.1f;
    float faD = 0.18f;
    float faE = 0.2f;
    float faF = 0.4f;
    int faG = 2;
    int faH = 20;
    float faI = 5.0f;
    float faJ = 7.0f;

    public ead() {
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW;
        this.ObjectType = 88;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ge != 0) {
            this.ayf();
        }
    }

    private void aye() {
        this.faz.setTextureScale(new SFVector2(izc.lerp(this.faC, this.faD, this.faB), izc.lerp(this.faC, this.faD, this.faB)));
        this.faz.setMaxParticleSwingFrequency(izc.lerp(this.faE, this.faF, this.faB));
        this.faz.setNumParticlesPerLine(izc.e(this.faG, this.faH, this.faB));
        this.faz.setMaxParticleSwingRadius(izc.lerp(this.faI, this.faJ, this.faB));
    }

    public void ayf() {
        if (this.ge == 0) {
            return;
        }
        if ((this.ge & 2) != 0) {
            if (this.faA) {
                if (this.faz != null) {
                    return;
                }
                this.ayg();
                this.aye();
                this.MessageDelegator.a(this.faz);
            } else {
                if (this.faz == null) {
                    return;
                }
                this.MessageDelegator.bv(this.faz.getGUID());
                this.faz = null;
            }
        }
        if ((this.ge & 4) != 0) {
            // empty if block
        }
        this.ge = 0;
    }

    private void ayg() {
        this.faz = new SFSpecialEffectRenderboxAtom();
        this.faz.setGUID(this.MessageDelegator.DT());
        this.faz.setRenderBoxUsageType(1);
        this.faz.setMainTexture("sfx_snow_flake_01.dds");
        this.faz.setNumberOfRays(300);
        this.faz.setUseImpact(false);
        this.faz.setMainColor(SFColorRGBA.BRIGHT_WHITE);
        this.faz.setStartingDirection(new SFVector3(0.0f, -1.0f, 0.0f));
        this.faz.setUseWindInfluence(false);
        this.faz.setMaxWindLerp(0.5f);
        this.faz.setOffsetValues(new SFVector3(20.0f, 30.0f, 20.0f));
        this.faz.setTextureRepeat(new SFVector2(1.0f, 1.0f));
        this.faz.setTextureScale(new SFVector2(0.2f, 0.2f));
        this.faz.setTextureScrollSpeed(new SFVector2(0.4f, -0.01f));
        this.faz.setUpdateAllLinesEveryFrame(false);
        this.faz.setPosition(new SFVector3());
        this.faz.setUseCollisionTest(true);
        this.faz.setMaxParticleSwingFrequency(0.5f);
        this.faz.setNumParticlesPerLine(20);
        this.faz.setMaxParticleSwingRadius(10.1f);
        this.faz.setAttachToCamera(true);
    }

    @Override
    public void cleanUp() {
        if (this.faz != null) {
            this.MessageDelegator.bv(this.faz.getGUID());
        }
        super.cleanUp();
    }

    public SFSpecialEffectRenderboxAtom ayh() {
        return this.faz;
    }

    @Override
    public Object C(int n2) {
        switch (n2) {
            case 1: {
                return this.faA;
            }
            case 2: {
                return Float.valueOf(this.faB);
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
                this.gy((Boolean)object);
                break;
            }
            case 2: {
                this.fo(((Float)object).floatValue());
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n2);
                assert (false);
                break;
            }
        }
    }

    public void gy(boolean bl2) {
        this.ge |= 2;
        this.faA = bl2;
    }

    public void fo(float f2) {
        f2 = izc.r(f2, 0.0f, 1.0f);
        this.ge |= 4;
        this.faB = f2;
        if (this.faz != null) {
            this.aye();
        }
    }

    public final boolean ayi() {
        return this.faA;
    }

    public final float ayj() {
        return this.faB;
    }
}

