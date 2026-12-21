// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class afc
extends uj
implements bnz {
    protected static final int aoD = 7;
    protected static final int aoE = 8;
    protected static final int RANGE = 9;
    protected static final int aoF = 10;
    protected SFVector3 Position = new SFVector3();
    protected SFVector3 aoG = new SFVector3();
    protected float Range = 500.0f;
    protected float aoH = 1.0f;

    public afc() {
        this.ObjectType = 8;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.ge |= 0x80;
    }

    public SFVector3 uV() {
        return this.aoG;
    }

    public void w(SFVector3 sFVector3) {
        this.aoG = sFVector3;
        this.ge |= 0x100;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f2) {
        this.Range = f2;
        this.ge |= 0x200;
    }

    public float uW() {
        return this.aoH;
    }

    public void aP(float f2) {
        this.aoH = f2;
        this.ge |= 0x400;
    }

    @Override
    public SFVector3 uX() {
        return null;
    }

    @Override
    public void x(SFVector3 sFVector3) {
    }

    @Override
    public jei getRotation() {
        return null;
    }

    @Override
    public void setRotation(jei jei2) {
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            cyi cyi2 = (cyi)this.MessageDelegator.ef(1537);
            cyi2.ey(true);
            if (this.ckF != null) {
                cyi2.b(false);
            } else {
                cyi2.b(true);
            }
            cyi2.gh(this.ckF);
            cyi2.i(this.GUID);
            cyi2.mS(cyi.egO);
            cyi2.ar(new SFVector3(this.Sg.R, this.Sg.G, this.Sg.B));
            cyi2.as(new SFVector3(this.Sh.R, this.Sh.G, this.Sh.B));
            cyi2.at(new SFVector3(this.Si.R, this.Si.G, this.Si.B));
            cyi2.setOn(this.Sk);
            cyi2.w(this.aoG);
            cyi2.setRange(this.Range);
            cyi2.aP(this.aoH);
            cyi2.setPosition(this.Position);
            this.MessageDelegator.a(cyi2);
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        bbg bbg2 = (bbg)this.MessageDelegator.ef(1538);
        bbg2.gM(8196);
        bbg2.gh(this.ckF);
        bbg2.i(this.GUID);
        bbg2.setOn(false);
        this.MessageDelegator.a(bbg2);
        dkh.c(4, this.getClass().getName(), "CleanUp() called.  Set Light OFF. NOT DELETED!");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 1537) {
            this.a((fcw)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 1536) {
            this.fT(sFResponseBase.Jr());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    protected void a(fcw fcw2) {
        int n2 = fcw2.aNb();
        if ((n2 & 4) != 0) {
            if ((8 & n2) != 0) {
                this.a(fcw2.nS());
            }
            if ((0x10 & n2) != 0) {
                this.b(fcw2.nO());
            }
            if ((0x20 & n2) != 0) {
                this.c(fcw2.nP());
            }
            if ((0x200 & n2) != 0) {
                this.w(fcw2.uV());
            }
            if ((0x400 & n2) != 0) {
                this.aP(fcw2.uW());
            }
            if ((0x80 & n2) != 0) {
                this.setPosition(fcw2.getPosition());
            }
            if ((0x100 & n2) != 0) {
                this.setRange(fcw2.getRange());
            }
        }
        this.uY();
    }

    @Override
    protected void nT() {
        gbb gbb2 = (gbb)this.MessageDelegator.a(8966, this.GUID, this.GUID);
        gbb2.setPosition(this.Position);
        gbb2.w(this.aoG);
        gbb2.setRange(this.Range);
        gbb2.aP(this.aoH);
        this.MessageDelegator.y(gbb2);
    }

    @Override
    protected void a(bbg bbg2) {
        super.a(bbg2);
        if ((this.ge & 0x80) != 0) {
            bbg2.gM(bbg2.HQ() | 0x80);
            bbg2.setPosition(this.Position);
        }
        if ((this.ge & 0x100) != 0) {
            bbg2.gM(bbg2.HQ() | 0x200);
            bbg2.w(this.aoG);
        }
        if ((this.ge & 0x200) != 0) {
            bbg2.gM(bbg2.HQ() | 0x100);
            bbg2.setRange(this.Range);
        }
        if ((this.ge & 0x400) != 0) {
            bbg2.gM(bbg2.HQ() | 0x400);
            bbg2.aP(this.aoH);
        }
    }

    protected void uY() {
        bbg bbg2 = (bbg)this.MessageDelegator.ef(1538);
        bbg2.gM(4);
        bbg2.gh(this.ckF);
        bbg2.i(this.GUID);
        bbg2.ey(false);
        this.a(bbg2);
        this.MessageDelegator.a(bbg2);
        this.ge = 0;
    }
}

