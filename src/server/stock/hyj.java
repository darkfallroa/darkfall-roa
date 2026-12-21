// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class hyj
extends afc {
    private static final int cNt = 1;
    private static final int iFF = 2;
    private static final int iFG = 3;
    protected SFVector3 Direction = new SFVector3(0.0f, 1.0f, 0.0f);
    protected float eic = 0.5f;
    protected float eid = 0.7853982f;

    public hyj() {
        this.ObjectType = 9;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
        this.ge |= 2;
    }

    public float amq() {
        return this.eic;
    }

    public void es(float f2) {
        this.eic = f2;
        this.ge |= 4;
    }

    public float amr() {
        return this.eid;
    }

    public void et(float f2) {
        this.eid = f2;
        this.ge |= 8;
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
            cyi2.mS(cyi.egN);
            cyi2.ar(new SFVector3(this.Sg.R, this.Sg.G, this.Sg.B));
            cyi2.as(new SFVector3(this.Sh.R, this.Sh.G, this.Sh.B));
            cyi2.at(new SFVector3(this.Si.R, this.Si.G, this.Si.B));
            cyi2.w(this.aoG);
            cyi2.setRange(this.Range);
            cyi2.aP(this.aoH);
            cyi2.setPosition(this.Position);
            cyi2.Y(this.Direction);
            cyi2.es(this.eic);
            cyi2.et(this.eid);
            this.MessageDelegator.a(cyi2);
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        bbg bbg2 = (bbg)this.MessageDelegator.ef(1538);
        bbg2.gM(8194);
        bbg2.gh(this.ckF);
        bbg2.i(this.GUID);
        bbg2.setOn(false);
        this.MessageDelegator.a(bbg2);
        dkh.c(4, "SFSpotLightObject", "cleanUp() Setting light OFF. NOT DELETED!");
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

    @Override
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
            if ((0x40 & n2) != 0) {
                this.Y(fcw2.am());
            }
            if ((0x1000 & n2) != 0) {
                this.et(fcw2.amr());
            }
            if ((0x800 & n2) != 0) {
                this.es(fcw2.amq());
            }
        }
        this.uY();
    }

    @Override
    protected void nT() {
        czd czd2 = (czd)this.MessageDelegator.a(8967, this.GUID, this.GUID);
        czd2.Y(this.Direction);
        czd2.es(this.eic);
        czd2.et(this.eid);
        this.MessageDelegator.y(czd2);
    }

    @Override
    protected void uY() {
        bbg bbg2 = (bbg)this.MessageDelegator.ef(1538);
        bbg2.gM(2);
        bbg2.gh(this.ckF);
        bbg2.i(this.GUID);
        bbg2.ey(false);
        this.a(bbg2);
        if ((this.ge & 2) != 0) {
            bbg2.gM(bbg2.HQ() | 0x40);
            bbg2.Y(this.Direction);
        }
        if ((this.ge & 4) != 0) {
            bbg2.gM(bbg2.HQ() | 0x800);
            bbg2.es(this.eic);
        }
        if ((this.ge & 8) != 0) {
            bbg2.gM(bbg2.HQ() | 0x1000);
            bbg2.et(this.eid);
        }
        dkh.c(0, "SFSpotLightObject", "sendLightModifyRequest() Sending LightModifyRequest.");
        this.MessageDelegator.a(bbg2);
        this.ge = 0;
    }
}

