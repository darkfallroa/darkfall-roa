// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class brk
extends uj {
    protected static final int cNt = 7;
    protected SFVector3 Direction = new SFVector3();

    public brk() {
        this.ObjectType = 10;
    }

    public SFVector3 am() {
        return this.Direction;
    }

    public void Y(SFVector3 sFVector3) {
        this.Direction = sFVector3;
        this.ge |= 0x80;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            cyi cyi2 = (cyi)this.MessageDelegator.ef(1537);
            cyi2.ey(false);
            cyi2.ar(new SFVector3(this.Sg.R, this.Sg.G, this.Sg.B));
            cyi2.as(new SFVector3(this.Sh.R, this.Sh.G, this.Sh.B));
            cyi2.at(new SFVector3(this.Si.R, this.Si.G, this.Si.B));
            cyi2.Y(this.Direction);
            cyi2.gh(this.ckF);
            cyi2.i(this.GUID);
            cyi2.mS(cyi.egP);
            if (this.ckF != null) {
                cyi2.b(false);
            } else {
                cyi2.b(true);
            }
            this.MessageDelegator.a(cyi2);
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 1537) {
            this.b((fcw)sFMessageBase);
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
    public void cleanUp() {
        bbg bbg2 = (bbg)this.MessageDelegator.ef(1538);
        bbg2.gM(8193);
        bbg2.gh(this.ckF);
        bbg2.i(this.GUID);
        bbg2.setOn(false);
        this.MessageDelegator.a(bbg2);
        dkh.c(4, "SFDirectionalLightObject", "cleanUp() Setting light OFF. NOT DELETED!");
    }

    protected void uY() {
        bbg bbg2 = (bbg)this.MessageDelegator.ef(1538);
        bbg2.gM(1);
        bbg2.gh(this.ckF);
        bbg2.i(this.GUID);
        bbg2.ey(false);
        this.a(bbg2);
        if ((this.ge & 0x80) != 0) {
            bbg2.gM(bbg2.HQ() | 0x40);
            bbg2.Y(this.Direction);
        }
        dkh.c(0, "SFDirectionalLightObject", "sendLightModifyRequest() Sending LightModifyRequest.");
        this.MessageDelegator.a(bbg2);
        this.ge = 0;
    }

    @Override
    protected void nT() {
        dui dui2 = (dui)this.MessageDelegator.a(8961, this.GUID, this.GUID);
        dui2.Y(this.Direction);
        this.MessageDelegator.y(dui2);
    }

    private void b(fcw fcw2) {
        int n2 = fcw2.aNb();
        if ((n2 & 1) != 0) {
            if ((8 & n2) != 0) {
                this.a(fcw2.nS());
            }
            if ((0x10 & n2) != 0) {
                this.b(fcw2.nO());
            }
            if ((0x20 & n2) != 0) {
                this.c(fcw2.nP());
            }
            if ((0x40 & n2) != 0) {
                this.Y(fcw2.am());
            }
        }
        this.uY();
    }
}

