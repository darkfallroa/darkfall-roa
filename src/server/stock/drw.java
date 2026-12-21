// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class drw
extends dt
implements lct {
    public static final int eCi = 1;
    public static final int esm = 2;
    public static final int SCALE = 3;
    public static final int eCj = 4;
    private SFVector3 Hg;
    private SFVector3 Rotation;
    private float Scale;
    private String[] Hh;

    public drw() {
        this.ObjectType = 51;
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_HEMISPHERE;
        ejd.c(this.gg);
        this.asc();
    }

    private void asc() {
        this.Hg = new SFVector3(0.0f, 1000.0f, 0.0f);
        this.Rotation = new SFVector3(0.0f, 0.0f, 0.0f);
        this.Scale = 1.0f;
        this.Hh = new String[]{"clouds_gray_01.bmp", "clouds_gray_02.bmp", "clouds_gray_03.bmp", "clouds_gray_04.bmp", "clouds_gray_05.dds", "clouds_gray_06.dds", "clouds_gray_07.dds", "clouds_gray_08.dds"};
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            super.initialize();
            this.fC(true);
            this.Initialized = true;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ge != 0) {
            this.fC(false);
        }
    }

    public SFVector3 kD() {
        return this.Hg;
    }

    public void s(SFVector3 sFVector3) {
        this.Hg = sFVector3;
        this.ge |= 2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
        this.ge |= 4;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
        this.ge |= 8;
    }

    public String[] kE() {
        return this.Hh;
    }

    public void c(String[] stringArray) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1796: {
                this.a((ear)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ear ear2) {
        int n2 = ear2.azA();
        if (n2 == 2) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        if ((n2 & 8) != 0) {
            this.setRotation(ear2.getRotation());
        }
        if ((n2 & 0x10) != 0) {
            this.setScale(ear2.getScale());
        }
        if ((n2 & 4) != 0) {
            this.s(ear2.kD());
        }
        this.fC(false);
    }

    protected void fC(boolean bl2) {
        nj nj2 = (nj)this.MessageDelegator.ef(1799);
        nj2.nf(this.GUID);
        nj2.i(this.GUID);
        if (bl2) {
            nj2.bv(1);
            nj2.b(false);
            nj2.ey(true);
            nj2.s(this.Hg);
            nj2.setRotation(this.Rotation);
            nj2.setScale(this.Scale);
            nj2.c(this.Hh);
            this.MessageDelegator.a(nj2);
            this.ge = 0;
            return;
        }
        if ((this.ge & 2) != 0) {
            nj2.bv(nj2.kC() | 4);
            nj2.s(this.Hg);
        }
        if ((this.ge & 4) != 0) {
            nj2.bv(nj2.kC() | 8);
            nj2.setRotation(this.Rotation);
        }
        if ((this.ge & 8) != 0) {
            nj2.bv(nj2.kC() | 0x10);
            nj2.setScale(this.Scale);
        }
        if ((this.ge & 0x10) != 0) {
            nj2.c(this.Hh);
        }
        dkh.c(0, "SFWorldEnvironmentGlobalHemisphereObject", "sendGlobalHemisphereRequest() Modifying GlobalHemisphereObject " + this.GUID + " and RequestType=" + nj2.kC());
        this.MessageDelegator.a(nj2);
        this.ge = 0;
    }

    @Override
    public Object C(int n2) {
        return null;
    }

    @Override
    public void a(int n2, Object object) {
    }
}

