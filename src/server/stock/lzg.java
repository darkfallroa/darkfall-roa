// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class lzg
extends esw {
    protected boolean ServerObject = true;
    protected SFGUID ckF = null;
    protected boolean lCH = true;
    protected SFGUID aJe = null;
    protected float lCI = 0.0f;
    protected int lCJ = 10;
    protected int kJx = 0;
    protected int ge = 0;

    public String getMeshXML() {
        return this.ObjectDescriptionFilename;
    }

    public boolean isServerObject() {
        return this.ServerObject;
    }

    public void setServerObject(boolean bl2) {
        this.ServerObject = bl2;
    }

    public final SFGUID Jr() {
        return this.ckF;
    }

    public final void fT(SFGUID sFGUID) {
        assert (sFGUID != null) : "New EngineGUID is null for " + this.getClass().getName();
        if (this.ckF == null || this.ckF.equals(sFGUID)) {
            this.ckF = sFGUID;
        } else {
            dkh.c(5, "SFWorldObject", "setEngineGUID() EngineGUID is already set. Current=" + this.ckF + " New=" + sFGUID);
            this.ckF = sFGUID;
        }
    }

    public boolean csz() {
        return this.lCH;
    }

    public void pH(boolean bl2) {
        this.lCH = bl2;
    }

    public SFGUID zQ() {
        return this.aJe;
    }

    public void by(SFGUID sFGUID) {
        this.aJe = sFGUID;
    }

    public float csA() {
        return this.lCI;
    }

    public void ko(float f2) {
        this.lCI = f2;
    }

    public int csB() {
        return this.lCJ;
    }

    public void Mf(int n2) {
        this.lCJ = n2;
    }

    public int csC() {
        return this.kJx;
    }

    public void Mg(int n2) {
        this.kJx = n2;
    }

    public final lzg csD() {
        lzg lzg2;
        block2: {
            lzg2 = null;
            try {
                Class<?> clazz = this.getClass();
                lzg2 = (lzg)clazz.newInstance();
                this.a(lzg2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFWorldObject", "createCopy() Unable to create copy of worldobject!");
                dkh.c(5, "SFWorldObject", "createCopy() Exception: " + exception + ", \n cause " + exception.getLocalizedMessage());
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return lzg2;
    }

    protected void a(lzg lzg2) {
        super.copyValues(lzg2);
        lzg2.setServerObject(this.ServerObject);
        lzg2.pH(this.lCH);
        lzg2.ko(this.lCI);
        lzg2.Mf(this.lCJ);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            if (this.ServerObject) {
                if (hip.bqy()) {
                    this.fT(this.GUID);
                } else if (hip.bqz()) {
                    this.fT(this.GUID);
                } else if (hip.bqE()) {
                    this.fT(this.GUID);
                }
            } else if (hip.idh) {
                this.fT(this.GUID);
            } else {
                this.fT(this.GUID);
            }
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 11033) {
            brv brv2 = (brv)sFMessageBase;
            enm[] enmArray = brv2.Li;
            this.a(enmArray, true);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    public void a(enm[] enmArray, boolean bl2) {
        dkh.c(3, "SFWorldObject", "handleSubscriptionEvent() Obj [" + this.ObjectDescriptionFilename + "], GUID " + this.GUID + ". Method not Overridden by class." + this.getClass().getName());
    }

    @Override
    public String toString() {
        return super.toString() + "[WO: ServerObject = " + this.ServerObject + "] ";
    }
}

