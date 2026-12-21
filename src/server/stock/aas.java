// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aas
extends esw {
    private final gcu acg;
    private boolean ach = false;
    private boolean aci = false;
    private String MeshXML = null;
    private SFGUID acj = null;
    private SFVector3 ack = null;
    private jei acl = null;
    private SFVector3 acm = null;
    private jei acn = null;
    private boolean aco = true;
    private double acp = 0.0;
    private static final double acq = 12.0;
    private static final double acr = 10.0;
    private int acs = 0;
    private boolean act = false;
    private SFVector3 acu = new SFVector3();
    private jei acv = new jei();
    private SFVector3 acw = null;
    private jei acx = null;

    public aas(gcu gcu2) {
        assert (gcu2 != null);
        this.acg = gcu2;
        this.rd();
    }

    public boolean canToggleGate() {
        return this.MessageDelegator.yx().TotalTime > this.acp + 12.0 && this.aci;
    }

    public void at(boolean bl2) {
        this.aco = bl2;
        if (this.aci) {
            this.rh();
            this.e(this.acu, this.acv);
        }
    }

    public void rc() {
        assert (this.acg.isServerObject());
        this.aco = !this.aco;
        this.acp = this.MessageDelegator.yx().TotalTime;
        this.act = true;
        this.rf();
        jag jag2 = (jag)this.MessageDelegator.a(1045, this.acg.getGUID(), this.acg.getGUID());
        jag2.StartTime = this.MessageDelegator.yx().TotalTime;
        jag2.jsl = this.aco;
        cyc cyc2 = (cyc)this.MessageDelegator.a(11055, this.getGUID(), bvd.cVZ);
        cyc2.egE = (float)(this.MessageDelegator.yx().TotalTime + 10.0);
        cyc2.dzr = jag2;
        this.MessageDelegator.w(cyc2);
    }

    public void b(boolean bl2, double d2) {
        if (!this.aci) {
            return;
        }
        assert (!this.acg.isServerObject());
        this.aco = bl2;
        this.acp = d2;
        this.act = true;
        this.rf();
        if (this.acg.bu() != null) {
            SFVector3 sFVector3 = this.acg.bu().getPosition();
            sFVector3.add(this.ack);
            this.a(sFVector3, lut.lyd);
        }
    }

    private void rd() {
        this.ack = new SFVector3();
        this.acl = new jei();
        this.acm = new SFVector3();
        this.acn = new jei();
        assert (this.acg.bu() != null);
        if (this.acg.bu() == null) {
            dkh.c(5, "SFGateManager", "setupAttachPoints() meshobhect == null");
            return;
        }
        Map map2 = ezk.iG(this.acg.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Structure Gate Open");
        if (dqc2 == null) {
            assert (false);
        } else {
            this.acm = new SFVector3(dqc2.kD());
            this.acn = new jei(dqc2.getRotation());
        }
        if ((dqc2 = (dqc)map2.get("AttachPoint Structure Gate Closed")) == null) {
            assert (false);
        } else {
            this.ack = new SFVector3(dqc2.kD());
            this.acl = new jei(dqc2.getRotation());
        }
    }

    public void remove() {
        if (this.aci) {
            this.MessageDelegator.bv(this.getGUID());
        } else {
            this.ach = true;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.act) {
            if (this.acg.bu() != null && this.acg.bu().Js() != null && this.acg.bu().Jt() != null && !this.acg.bu().Js().equals(this.acw)) {
                this.acw = this.acg.bu().getPosition();
                this.acx = this.acg.bu().getRotation();
                this.rh();
                this.e(this.acu, this.acv);
            }
        } else {
            this.re();
        }
    }

    private void re() {
        jei jei2;
        jei jei3;
        SFVector3 sFVector3;
        SFVector3 sFVector32;
        if (this.acg.isServerObject()) {
            int n2 = dgt.ab(this.MessageDelegator.yx().TotalTime);
            if (n2 == this.acs) {
                return;
            }
            this.acs = n2;
        }
        if (this.aco) {
            sFVector32 = this.acm;
            sFVector3 = this.ack;
            jei3 = this.acn;
            jei2 = this.acl;
        } else {
            sFVector32 = this.ack;
            sFVector3 = this.acm;
            jei3 = this.acl;
            jei2 = this.acn;
        }
        float f2 = (float)((this.MessageDelegator.yx().TotalTime - this.acp) / 10.0);
        f2 = izc.r(f2, 0.0f, 1.0f);
        SFVector3 sFVector33 = SFVector3.lerp(sFVector32, sFVector3, f2);
        jei jei4 = jei.b(jei3, jei2, f2);
        this.f(sFVector33, jei4);
        this.e(this.acu, this.acv);
        if (this.acp + 10.0 < this.MessageDelegator.yx().TotalTime) {
            this.act = false;
            this.rg();
        }
    }

    private void rf() {
        if (this.acg.isServerObject()) {
            return;
        }
    }

    private void a(SFVector3 sFVector3, int n2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setTargetPosition(sFVector3);
        gmp2.kt(true);
        this.MessageDelegator.w(gmp2);
    }

    private void rg() {
        if (this.acg.isServerObject()) {
            exf exf2 = this.acg.aup().pq(1408);
            if (exf2 == null) {
                return;
            }
            exf2.hL(this.aco);
            return;
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 1: {
                this.a((exm)sFResourceResponseBase);
            }
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    private void a(exm exm2) {
        this.aci = true;
        if (exm2.getResult() != 0) {
            assert (false);
            this.acj = null;
            if (this.ach) {
                this.MessageDelegator.bv(this.getGUID());
            }
        } else {
            this.acj = exm2.aj();
            if (this.ach) {
                this.MessageDelegator.bv(this.getGUID());
            } else {
                if (this.acg.bu() != null) {
                    this.acw = new SFVector3(this.acg.bu().Js());
                    this.acx = new jei(this.acg.bu().Jt());
                }
                this.rh();
                this.e(this.acu, this.acv);
            }
        }
    }

    private void e(SFVector3 sFVector3, jei jei2) {
        if (this.acj == null) {
            return;
        }
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.bT = this.acj;
        bog2.jse = false;
        bog2.awP = false;
        bog2.ada = this.getGUID();
        bog2.cIB = 8;
        bog2.cIC = sFVector3.x;
        bog2.cID = sFVector3.y;
        bog2.cIE = sFVector3.z;
        bog2.cym = jei2.x;
        bog2.cyn = jei2.y;
        bog2.cyo = jei2.z;
        bog2.cIF = jei2.jxk;
        this.MessageDelegator.a(bog2);
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.MeshXML == null) {
            return;
        }
        this.nX();
    }

    private void rh() {
        if (this.acg.bu() == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = new SFVector3(this.acg.bu().Js());
        jei jei2 = new jei(this.acg.bu().Jt());
        if (this.aco) {
            sFVector3.add(jei2.cx(this.ack));
            jei2.P(this.acl);
        } else {
            sFVector3.add(jei2.cx(this.acm));
            jei2.P(this.acn);
        }
        this.acu = sFVector3;
        this.acv = jei2;
    }

    private void f(SFVector3 sFVector3, jei jei2) {
        if (this.acg.bu() == null) {
            return;
        }
        SFVector3 sFVector32 = new SFVector3(this.acg.bu().Js());
        jei jei3 = new jei(this.acg.bu().Jt());
        sFVector32.add(jei3.cx(sFVector3));
        jei3.P(jei2);
        this.acu = sFVector32;
        this.acv = jei3;
    }

    private void nX() {
        if (this.acg.bu() != null) {
            this.acw = this.acg.bu().getPosition();
            this.acx = this.acg.bu().getRotation();
        }
        this.rh();
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        if (this.acg.isServerObject()) {
            adf2.di(8);
        } else {
            adf2.di(4);
        }
        adf2.c(this.GUID);
        adf2.i(this.GUID);
        adf2.bt(this.MeshXML);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.acu);
        adf2.setRotation(this.acv);
        adf2.setObjectType(lft.ldL);
        this.MessageDelegator.a(adf2);
    }

    private void ri() {
        if (this.acj == null) {
            return;
        }
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.i(this.GUID);
        dyu2.eE(dyu.aMk);
        dyu2.c(this.acj);
        this.MessageDelegator.a(dyu2);
        this.acj = null;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.ri();
    }

    public final boolean rj() {
        return this.aco;
    }

    public final void au(boolean bl2) {
        this.aco = bl2;
    }

    public final String getMeshXML() {
        return this.MeshXML;
    }

    public final void setMeshXML(String string) {
        this.MeshXML = string;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5635: {
                this.a((ggn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ggn ggn2) {
        apm apm2 = (apm)this.MessageDelegator.a(5636, this.GUID, ggn2.cC());
        this.MessageDelegator.a(ggn2, apm2);
        apm2.aNN = ggn2.bdS();
        if ((ggn2.bdS() & 1) != 0) {
            apm2.aau = null;
        }
        if ((ggn2.bdS() & 4) != 0) {
            apm2.aAX = this.acj;
        }
        this.MessageDelegator.w(apm2);
    }
}

