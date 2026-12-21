// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class dok
extends esw {
    private final jis gT;
    private igf exM = null;
    private static final int exN = 1;
    private static final int exO = 2;

    public dok(jis jis2) {
        this.gT = jis2;
    }

    public void a(SFVector3 sFVector3, int n2, int n3) {
        if (sFVector3 == null) {
            return;
        }
        this.arP();
        cfw cfw2 = (cfw)this.MessageDelegator.a(22785, this.getGUID(), this.gT.getGUID());
        cfw2.Position = sFVector3;
        cfw2.bD = "Last Death";
        cfw2.ResourceType = lft.lbP;
        cfw2.dCB = false;
        cfw2.bu = 1;
        this.gT.receiveMessage(cfw2);
    }

    private void arP() {
        if (this.exM == null) {
            return;
        }
        fky fky2 = (fky)this.MessageDelegator.a(22786, this.getGUID(), this.gT.getGUID());
        fky2.ggu = this.exM.ID;
        fky2.bu = 2;
        this.gT.receiveMessage(fky2);
        this.exM = null;
    }

    private void a(fnn fnn2) {
        if (fnn2.ac() == 2) {
            if (fnn2.TQ != 3) {
                return;
            }
            return;
        }
        if (fnn2.ac() == 1) {
            this.arP();
            if (fnn2.TQ != 2) {
                assert (false);
                return;
            }
            if (fnn2.gjr == null) {
                dkh.c(5, "SFPersonalDeathManager", "handleAnnotationResponseMessage() Annotations == null");
                assert (false);
                return;
            }
            if (fnn2.gjr.length != 1) {
                dkh.c(5, "SFPersonalDeathManager", "handleAnnotationResponseMessage() Annotations.length != 1: " + fnn2.gjr.length);
                assert (false);
                return;
            }
            this.exM = fnn2.gjr[0];
            return;
        }
        assert (false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 22788: {
                this.a((fnn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

