// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bds
extends esw {
    private SFGUID clN = null;
    private boolean clO = false;
    private boolean clP = false;
    private SFVector3 Position = null;
    private SFVector3 clQ = null;
    private jei Rotation = null;
    private jei clR = null;

    public void JO() {
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.b(false);
        kef2.mN(false);
        kef2.mP(true);
        kef2.ey(false);
        kef2.a(this.getGUID());
        kef2.i(this.getGUID());
        kef2.eq(this.clN);
        kef2.GU(1);
        kef2.GV(1);
        kef2.GS(1);
        kef2.GT(3);
        kef2.ep(10);
        this.clO = true;
        this.MessageDelegator.a(kef2);
    }

    public void JP() {
        if (!this.clO) {
            return;
        }
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.GS(2);
        kef2.eq(this.JQ());
        kef2.a(this.getGUID());
        kef2.i(this.getGUID());
        kef2.ey(false);
        kef2.mP(true);
        this.clO = false;
        this.MessageDelegator.a(kef2);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.JO();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        this.JP();
        this.CleanedUp = true;
    }

    public SFGUID JQ() {
        return this.clN;
    }

    public void cI(SFGUID sFGUID) {
        this.clN = sFGUID;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 512) {
            if (sFResponseBase.getResult() != 0) {
                assert (false);
                this.clO = false;
            }
        } else if (sFResponseBase.azW() == 516) {
            this.b((dit)sFResponseBase);
        }
    }

    private void b(dit dit2) {
        this.clP = true;
        this.clQ = this.Position;
        this.clR = this.Rotation;
        this.Position = dit2.getPosition();
        this.Rotation = dit2.getRotation();
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.GS(4);
        kef2.eq(this.JQ());
        kef2.a(this.getGUID());
        kef2.i(this.getGUID());
        kef2.ey(false);
        kef2.mP(true);
        this.MessageDelegator.a(kef2);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public SFVector3 JR() {
        return this.clQ;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.clQ = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public jei JS() {
        return this.clR;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
        this.clR = jei2;
    }

    public boolean JT() {
        return this.clO;
    }

    public boolean JU() {
        return this.clP;
    }
}

