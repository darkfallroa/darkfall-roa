// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kau
extends lmc {
    private boolean aoI = false;
    private SFVector3 aoJ;
    private jei aoK;
    private String aoL;
    private SFGUID jYd;
    private bvi vM = null;
    private tp vN = null;

    public kau() {
        super(false);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.va();
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        this.vM = null;
        this.bWt();
    }

    private void uZ() {
        if (this.baY() == null) {
            return;
        }
        if (!this.baY().jr(10432)) {
            return;
        }
        dsy dsy2 = this.baY().js(10432);
        if (dsy2 == null) {
            return;
        }
        if (!(dsy2 instanceof eme)) {
            return;
        }
        eme eme2 = (eme)dsy2;
        this.bP(eme2.getStringValue());
    }

    @Override
    public void a(eme eme2) {
        if (eme2.getType() == 10432) {
            this.bP(eme2.getStringValue());
        }
        super.a(eme2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1038: {
                this.a((tp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(tp tp2) {
        if (this.bu() == null) {
            this.vN = tp2;
            return;
        }
        this.b(tp2);
        this.vN = null;
    }

    private void bP(String string) {
        if (this.aoJ == null || this.aoK == null) {
            this.ast();
        }
        if (this.aoI && this.aoL != null && this.aoL.equalsIgnoreCase(string)) {
            return;
        }
        this.va();
        this.bQ(string);
    }

    private void va() {
        if (!this.aoI) {
            return;
        }
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.ada = this.GUID;
        dyu2.aMl = dyu.aMk;
        dyu2.c(this.GUID);
        this.MessageDelegator.a(dyu2);
        this.aoI = false;
    }

    private void bQ(String string) {
        if (string == null) {
            return;
        }
        if (string.isEmpty()) {
            return;
        }
        if (this.aoJ == null || this.aoK == null) {
            return;
        }
        assert (!this.aoI);
        this.aoL = string;
        jck jck2 = (jck)this.MessageDelegator.ef(1041);
        jck2.awP = false;
        jck2.jse = false;
        jck2.ada = this.getGUID();
        jck2.bT = this.getGUID();
        jck2.bD = string;
        kce.a(jck2);
        jck2.Position = this.aoJ;
        jck2.Rotation = this.aoK;
        this.MessageDelegator.a(jck2);
        this.aoI = true;
    }

    @Override
    protected void q() {
        super.q();
        this.ast();
        this.uZ();
        this.bWs();
        if (this.vN != null) {
            this.b(this.vN);
            this.vN = null;
        }
    }

    @Override
    protected void eT() {
        super.eT();
        this.bWt();
    }

    private void bWs() {
        Integer n2 = (Integer)hsj.bwF().get(this.br());
        if (n2 == null) {
            return;
        }
        this.jYd = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.kl = this.jYd;
        gmp2.StartTime = 0.0;
        gmp2.hsU = true;
        gmp2.TargetObjectGUID = this.bu().getGUID();
        gmp2.TargetPosition = this.bu().getPosition();
        gmp2.hsW = 0;
        this.MessageDelegator.w(gmp2);
    }

    private void bWt() {
        if (this.jYd == null) {
            return;
        }
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.jYd;
        this.MessageDelegator.w(cvu2);
        this.jYd = null;
    }

    private void ast() {
        if (this.aoJ != null && this.aoK != null) {
            return;
        }
        assert (this.bu() != null);
        if (this.bu() == null) {
            return;
        }
        Map map2 = ezk.iG(this.bu().getFileName());
        if (map2 == null) {
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Object Owner Display");
        if (dqc2 == null) {
            return;
        }
        this.aoJ = new SFVector3();
        this.aoK = new jei();
        dqc2.a(this.bu().Js(), this.bu().Jt(), this.aoJ, this.aoK);
    }

    private void b(tp tp2) {
        assert (this.bu() != null);
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        this.vM = new bvi();
        this.vM.setServerObject(false);
        this.vM.dM(false);
        this.vM.b(this.bu());
        this.vM.setMessageDelegator(this.MessageDelegator);
        this.vM.P(tp2.Duration);
        this.vM.Z(tp2.StartPosition);
        this.vM.p(tp2.QX);
        this.vM.aa(tp2.EndPosition);
        this.vM.q(tp2.QY);
        this.vM.setStartTime(tp2.StartTime);
        this.vM.initialize();
    }
}

