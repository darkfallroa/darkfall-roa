// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dpr
extends alk {
    private bvi vM = null;
    private tp vN = null;
    private boolean aoI = false;
    private SFVector3 aoJ;
    private jei aoK;
    private String aoL;
    private SFGUID ezo = null;
    private int lf = -1;

    public dpr() {
        super(false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.vM != null) {
            this.vM.doTick(sFGameTime);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.vM != null) {
            this.vM.cleanUp();
        }
        this.vM = null;
        if (this.ezo != null) {
            this.fC(this.ezo);
        }
        this.ezo = null;
        this.va();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1038: {
                this.a((tp)sFMessageBase);
                break;
            }
            case 27140: {
                this.a((eao)sFMessageBase);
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

    private void a(eao eao2) {
        assert (this.lf != -1);
        eao2.fcb = bvd.i(this.getGUID(), this.lf);
        kjn kjn2 = (kjn)this.MessageDelegator.aKm().bkz().bu(bvd.cUM);
        if (kjn2 != null && kjn2.cca().my != null) {
            eao2.hD(kjn2.cca().my);
            this.MessageDelegator.w(eao2);
        }
    }

    @Override
    protected void q() {
        super.q();
        this.ast();
        this.uZ();
        this.ezo = this.gM(this.yZ().aeq());
        if (this.vN != null) {
            this.b(this.vN);
            this.vN = null;
        }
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

    @Override
    public void a(eme eme2) {
        if (eme2.getType() == 10432) {
            this.bP(eme2.getStringValue());
        }
        super.a(eme2);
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
        kce.b(jck2);
        jck2.Position = this.aoJ;
        jck2.Rotation = this.aoK;
        this.MessageDelegator.a(jck2);
        this.aoI = true;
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

    private void asu() {
        assert (this.yZ() != null);
    }

    private SFGUID gM(String string) {
        SFGUID sFGUID = this.MessageDelegator.DT();
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        assert (adf2 != null);
        adf2.dh(1);
        adf2.di(2);
        adf2.aH(true);
        adf2.bt(string);
        adf2.c(sFGUID);
        adf2.setObjectType(0);
        adf2.i(this.getGUID());
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.bu().getPosition());
        adf2.setRotation(this.bu().getRotation());
        this.MessageDelegator.a(adf2);
        return sFGUID;
    }

    private void fC(SFGUID sFGUID) {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        assert (dyu2 != null);
        dyu2.c(sFGUID);
        dyu2.i(this.getGUID());
        dyu2.eE(dyu.aMk);
        this.MessageDelegator.a(dyu2);
        this.MessageDelegator.gA(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public final int asv() {
        return this.lf;
    }

    public final void ac(int n2) {
        this.lf = n2;
    }
}

