// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cvk
extends cvi
implements cgj {
    private cgi rwd = null;
    private bsm qxq = new bsm(this);
    private cqp qxp = null;
    private ckg qvx = null;
    private double rwe = -2.0;

    public cvk() {
        super(true);
    }

    public void aab(cgi cgi2) {
        this.rwd = cgi2;
    }

    public void aac(cgi cgi2) {
        this.rwd = null;
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
        if (this.qvx != null) {
            this.qvx.doTick(sFGameTime);
        }
        if (this.rwe > 0.0) {
            this.rwe -= sFGameTime.FrameTime;
            if (this.rwe < 0.0) {
                this.rwe = 0.0;
            }
        }
    }

    public void aab(cqp cqp2) {
        this.qxp = cqp2;
    }

    public void aac(cqp cqp2) {
        this.qxp = null;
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
    public void aaf(afu afu2) {
        if (this.qxp != null && !this.qxp.aab(this, afu2)) {
            return;
        }
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 != null) {
                this.qxq.aaa(5, bsc2);
            }
            if (this.qxp != null) {
                this.qxp.aad(this);
            }
        }
        super.aaf(afu2);
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
    }

    public void aos(String string) {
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

    public final double hig() {
        return this.rwe;
    }

    public final void aes(double d) {
        this.rwe = d;
    }

    public final boolean hih() {
        return this.rwe > -2.0;
    }
}

