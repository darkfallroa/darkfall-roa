// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public abstract class duz
extends cgf {
    protected boolean ServerObject = true;
    protected SFGUID ple = null;
    protected boolean znc = true;
    protected SFGUID psc = null;
    protected float znd = 0.0f;
    protected int zne = 10;
    protected int psd = 0;
    protected int znf = 0;

    public String getMeshXML() {
        return this.ObjectDescriptionFilename;
    }

    public boolean ano() {
        return this.ServerObject;
    }

    public void ams(boolean bl) {
        this.ServerObject = bl;
    }

    public final SFGUID jst() {
        return this.ple;
    }

    public final void bdt(SFGUID sFGUID) {
        assert (sFGUID != null) : "New EngineGUID is null for " + this.getClass().getName();
        if (this.ple == null || this.ple.equals(sFGUID)) {
            this.ple = sFGUID;
        } else {
            nhv.aav(5, "SFWorldObject", "setEngineGUID() EngineGUID is already set. Current=" + String.valueOf(this.ple) + " New=" + String.valueOf(sFGUID));
            this.ple = sFGUID;
        }
    }

    public boolean jsu() {
        return this.znc;
    }

    public void atj(boolean bl) {
        this.znc = bl;
    }

    public SFGUID jcn() {
        return this.psc;
    }

    public void bby(SFGUID sFGUID) {
        this.psc = sFGUID;
    }

    public float jsv() {
        return this.znd;
    }

    public void api(float f) {
        this.znd = f;
    }

    public int jsw() {
        return this.zne;
    }

    public void cew(int n) {
        this.zne = n;
    }

    public int jsx() {
        return this.psd;
    }

    public void cex(int n) {
        this.psd = n;
    }

    public final duz jsy() {
        duz duz2;
        block2: {
            duz2 = null;
            try {
                Class<?> clazz = this.getClass();
                duz2 = (duz)clazz.newInstance();
                this.aab(duz2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFWorldObject", "createCopy() Unable to create copy of worldobject!");
                nhv.aav(5, "SFWorldObject", "createCopy() Exception: " + String.valueOf(exception) + ", \n cause " + exception.getLocalizedMessage());
                if (zng) break block2;
                throw new AssertionError();
            }
        }
        return duz2;
    }

    protected void aab(duz duz2) {
        super.copyValues(duz2);
        duz2.ams(this.ServerObject);
        duz2.atj(this.znc);
        duz2.api(this.znd);
        duz2.cew(this.zne);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            if (this.ServerObject) {
                if (SFDarkfallConfig.saf()) {
                    this.bdt(this.GUID);
                } else if (SFDarkfallConfig.sag()) {
                    this.bdt(this.GUID);
                } else if (SFDarkfallConfig.sam()) {
                    this.bdt(this.GUID);
                }
            } else if (SFDarkfallConfig.bpix) {
                this.bdt(this.GUID);
            } else {
                this.bdt(this.GUID);
            }
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 11033) {
            gze gze2 = (gze)sFMessageBase;
            asq[] asqArray = gze2.ajzz;
            this.aaa(asqArray, true);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    public void aaa(asq[] asqArray, boolean bl) {
        nhv.aav(3, "SFWorldObject", "handleSubscriptionEvent() Obj [" + this.ObjectDescriptionFilename + "], GUID " + String.valueOf(this.GUID) + ". Method not Overridden by class." + this.getClass().getName());
    }

    @Override
    public String toString() {
        return super.toString() + "[WO: ServerObject = " + this.ServerObject + "] ";
    }
}

