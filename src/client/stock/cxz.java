// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cxz
extends cxw {
    private cgi rwd = null;
    private ckg qvx = null;
    private static final double skp = 2.0;

    public cxz() {
        super(true);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.qvx != null) {
            this.qvx.doTick(sFGameTime);
        }
        super.doTick(sFGameTime);
    }

    public void aab(cgi cgi2) {
        this.rwd = cgi2;
    }

    public void aac(cgi cgi2) {
        this.rwd = null;
    }

    public void hkr() {
        assert (this.gdz() != null);
        if (this.gdz() == null) {
            return;
        }
        if (this.qvx == null) {
            this.qvx = new ckg();
            this.qvx.ams(true);
            this.qvx.amt(false);
            this.qvx.aad(this.gdz());
            this.qvx.setMessageDelegator(this.MessageDelegator);
        }
        this.qvx.aeh(2.0);
        SFVector3 sFVector3 = this.gdz().gav();
        sFVector3.subtract(this.hpb());
        this.qvx.adw(sFVector3);
        this.qvx.aan(this.gdz().gax());
        SFVector3 sFVector32 = this.gdz().gav();
        this.qvx.ady(sFVector32);
        this.qvx.aao(this.gdz().gax());
        this.qvx.setStartTime(this.MessageDelegator.fcs().TotalTime);
        this.qvx.initialize();
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, this.getGUID(), this.getGUID());
        gdl2.StartPosition = this.qvx.geb();
        gdl2.EndPosition = this.qvx.gef();
        gdl2.aivs = this.qvx.gec();
        gdl2.aivt = this.qvx.geg();
        gdl2.Duration = this.qvx.gea();
        gdl2.StartTime = this.qvx.getStartTime();
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)(this.qvx.getStartTime() + this.qvx.gea());
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
    }

    public void ape(String string) {
        afm afm2 = this.gvz().acx(10432);
        if (afm2 == null) {
            return;
        }
        if (!(afm2 instanceof agi)) {
            return;
        }
        if (string == null) {
            string = "";
        }
        agi agi2 = (agi)afm2;
        agi2.ach(string);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qvx != null) {
            this.qvx.cleanUp();
        }
        this.qvx = null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.rwd != null && this.rwd.aaa(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aaa((gdl)sFMessageBase);
                break;
            }
            case 20483: {
                this.aaa((gck)sFMessageBase);
                break;
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aaa(gck gck2) {
        if (gck2.pql == null) {
            nhv.aav(5, "SFGenericPhysicalObjectServer", "handleMovementObjectMessage() PositionalData is null.");
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.gdz() == null) {
            nhv.aav(5, "SFGenericPhysicalObjectServer", "handleMovementObjectMessage() MeshObject is null.");
            return;
        }
        this.aaf(gck2.pql);
        SFVector3 sFVector3 = gck2.pql.shh();
        nir nir2 = gck2.pql.shj();
        this.gdz().aak(sFVector3, nir2);
    }

    private void aaa(gdl gdl2) {
        if (this.gdz() == null) {
            return;
        }
        if (this.qvx == null) {
            this.qvx = new ckg();
            this.qvx.ams(true);
            this.qvx.amt(false);
            this.qvx.aad(this.gdz());
            this.qvx.setMessageDelegator(this.MessageDelegator);
        }
        this.qvx.aeh(gdl2.Duration);
        this.qvx.adw(gdl2.StartPosition);
        this.qvx.aan(gdl2.aivs);
        this.qvx.ady(gdl2.EndPosition);
        this.qvx.aao(gdl2.aivt);
        this.qvx.setStartTime(gdl2.StartTime);
        this.qvx.initialize();
        gdl gdl3 = (gdl)this.MessageDelegator.aap(1038, this.getGUID(), this.getGUID());
        gdl3.StartPosition = gdl2.StartPosition;
        gdl3.EndPosition = gdl2.EndPosition;
        gdl3.aivs = gdl2.aivs;
        gdl3.aivt = gdl2.aivt;
        gdl3.Duration = gdl2.Duration;
        gdl3.StartTime = gdl2.StartTime;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)(gdl2.StartTime + gdl2.Duration);
        gxo2.aiwv = gdl3;
        this.MessageDelegator.abd(gxo2);
    }

    public void gxe() {
        this.gwm();
    }

    @Override
    public void gwm() {
        super.gwm();
        this.bhr(this.hpf().hpl());
    }
}

