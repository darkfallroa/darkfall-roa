// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class art
extends cgf
implements arp {
    private aru dtr;
    private aro ggr;
    private boolean ggs = false;

    public art(aru aru2) {
        this.dtr = aru2;
        this.ggr = new aro(this);
    }

    public void aag(SFVector3 sFVector3, nir nir2) {
        if (this.ggs) {
            return;
        }
        this.ggr.aaf(sFVector3, nir2);
        this.ggs = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18752: {
                this.aaa((exf)sFMessageBase);
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aaa(exf exf2) {
        if (exf2.bsg()) {
            this.aab(exf2);
        } else {
            this.aac(exf2);
        }
    }

    private void aab(exf exf2) {
        this.ggs = false;
    }

    private void aac(exf exf2) {
        nhv.acy("SFPersonalObeliskChallengeManager", "Challenge failed");
        this.ggs = false;
    }

    @Override
    public void bxn() {
        this.ggs = false;
    }

    @Override
    public void ahx(SFGUID sFGUID) {
        exe exe2 = (exe)this.MessageDelegator.aap(18751, this.getGUID(), sFGUID);
        exe2.avt(this.dtr.ael().getGUID());
        this.MessageDelegator.abd(exe2);
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            return;
        }
        super.initialize();
        this.ggr.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ggr);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.ggr != null && this.ggr.getGUID() != null) {
            this.MessageDelegator.aoi(this.ggr.getGUID());
        }
    }
}

