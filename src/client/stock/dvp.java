// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dvp
extends dvk
implements cgj {
    public static final int zqm = 1;
    public static final int zqn = 2;
    public static final int zqo = 3;
    public static final int zqp = 4;
    private SFVector3 bha;
    private SFVector3 Rotation;
    private float Scale;
    private String[] zqq;

    public dvp() {
        this.ObjectType = 51;
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_HEMISPHERE;
        brk.aad(this.zpf);
        this.jtz();
    }

    private void jtz() {
        this.bha = new SFVector3(0.0f, 1000.0f, 0.0f);
        this.Rotation = new SFVector3(0.0f, 0.0f, 0.0f);
        this.Scale = 1.0f;
        this.zqq = new String[]{"clouds_gray_01.bmp", "clouds_gray_02.bmp", "clouds_gray_03.bmp", "clouds_gray_04.bmp", "clouds_gray_05.dds", "clouds_gray_06.dds", "clouds_gray_07.dds", "clouds_gray_08.dds"};
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            super.initialize();
            this.ato(true);
            this.Initialized = true;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.ato(false);
        }
    }

    public SFVector3 amy() {
        return this.bha;
    }

    public void aas(SFVector3 sFVector3) {
        this.bha = sFVector3;
        this.znf |= 2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
        this.znf |= 4;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
        this.znf |= 8;
    }

    public String[] jua() {
        return this.zqq;
    }

    public void aat(String[] stringArray) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1796: {
                this.aaa((flj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(flj flj2) {
        int n = flj2.lbc();
        if (n == 2) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        if ((n & 8) != 0) {
            this.setRotation(flj2.getRotation());
        }
        if ((n & 0x10) != 0) {
            this.setScale(flj2.getScale());
        }
        if ((n & 4) != 0) {
            this.aas(flj2.amy());
        }
        this.ato(false);
    }

    protected void ato(boolean bl) {
        mhz mhz2 = (mhz)this.MessageDelegator.aae(1799);
        mhz2.bmg(this.GUID);
        mhz2.blu(this.GUID);
        if (bl) {
            mhz2.dpv(1);
            mhz2.ayg(false);
            mhz2.bjk(true);
            mhz2.aas(this.bha);
            mhz2.setRotation(this.Rotation);
            mhz2.setScale(this.Scale);
            mhz2.aat(this.zqq);
            this.MessageDelegator.aaa(mhz2);
            this.znf = 0;
            return;
        }
        if ((this.znf & 2) != 0) {
            mhz2.dpv(mhz2.rdx() | 4);
            mhz2.aas(this.bha);
        }
        if ((this.znf & 4) != 0) {
            mhz2.dpv(mhz2.rdx() | 8);
            mhz2.setRotation(this.Rotation);
        }
        if ((this.znf & 8) != 0) {
            mhz2.dpv(mhz2.rdx() | 0x10);
            mhz2.setScale(this.Scale);
        }
        if ((this.znf & 0x10) != 0) {
            mhz2.aat(this.zqq);
        }
        nhv.aav(0, "SFWorldEnvironmentGlobalHemisphereObject", "sendGlobalHemisphereRequest() Modifying GlobalHemisphereObject " + String.valueOf(this.GUID) + " and RequestType=" + mhz2.rdx());
        this.MessageDelegator.aaa(mhz2);
        this.znf = 0;
    }

    @Override
    public Object aqk(int n) {
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
    }
}

