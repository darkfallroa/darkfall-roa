// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jcr
extends ktx {
    private SFGUID iHU = null;
    private String aLD = null;
    private boolean cET = false;
    private boolean jvZ = true;
    protected boolean jwa = false;

    public void b(String string, boolean bl2, boolean bl3) {
        if (bl2 || bl3) {
            this.jwa = true;
            return;
        }
        kmd kmd2 = (kmd)this.MessageDelegator.a(11790, this.getGUID(), bvd.cZn);
        kmd2.nm(string);
        kmd2.mP(true);
        this.MessageDelegator.w(kmd2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11791: {
                iaf iaf2 = (iaf)sFMessageBase;
                if (iaf2.bAs().getGUID() != bvd.cVR.getGUID() && iaf2.bAt().getGUID() != bvd.cVR.getGUID()) {
                    this.jA(iaf2.bAt());
                    this.iHU = iaf2.bAs();
                    this.jwa = true;
                    return;
                }
                this.cET = true;
                this.jvZ = false;
                this.aLD = iaf2.aOf();
                break;
            }
            case 11034: {
                this.cET = true;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public int Du() {
        return 2;
    }

    @Override
    public boolean xd() {
        return this.cET;
    }

    @Override
    public boolean xe() {
        return this.jwa;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public String bOA() {
        return this.aLD;
    }

    public void pm(String string) {
        this.aLD = string;
    }

    public SFGUID bAs() {
        return this.iHU;
    }

    public void jz(SFGUID sFGUID) {
        this.iHU = sFGUID;
    }

    public boolean bOB() {
        return this.jvZ;
    }
}

