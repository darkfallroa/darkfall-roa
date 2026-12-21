// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class afd
extends hgy {
    private boolean aoI = false;
    private SFVector3 aoJ;
    private jei aoK;
    private String aoL;

    public afd() {
        super(false);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.va();
    }

    private void uZ() {
        if (this.baY() == null) {
            assert (false);
            return;
        }
        if (!this.baY().jr(10432)) {
            assert (false);
            return;
        }
        dsy dsy2 = this.baY().js(10432);
        if (dsy2 == null) {
            assert (false);
            return;
        }
        if (!(dsy2 instanceof eme)) {
            assert (false);
            return;
        }
        eme eme2 = (eme)dsy2;
        this.bP(eme2.getStringValue());
    }

    @Override
    public void a(eme eme2) {
        super.a(eme2);
        if (eme2.getType() == 10432) {
            this.bP(eme2.getStringValue());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    private void bP(String string) {
        if (this.aoJ == null || this.aoK == null) {
            this.rd();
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
        this.aoL = null;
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
        this.rd();
        this.uZ();
    }

    private void rd() {
        assert (this.bu() != null);
        if (this.bu() == null) {
            return;
        }
        Map map2 = ezk.iG(this.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint Object Owner Display");
        if (dqc2 == null) {
            assert (false);
            return;
        }
        this.aoJ = new SFVector3();
        this.aoK = new jei();
        dqc2.a(this.bu().Js(), this.bu().Jt(), this.aoJ, this.aoK);
    }
}

