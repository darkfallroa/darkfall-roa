// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class arj
extends cgf {
    private final aiq gdp;
    private bgw gdq = null;
    private static final int gdr = 1;
    private static final int gds = 2;

    public arj(aiq aiq2) {
        this.gdp = aiq2;
    }

    public void aaa(SFVector3 sFVector3, int n, int n2) {
        if (sFVector3 == null) {
            return;
        }
        this.bjq();
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.gdp.getGUID());
        enm2.Position = sFVector3;
        enm2.gnq = "Last Death";
        enm2.ResourceType = SFResourceConstants.uos;
        enm2.gnr = false;
        enm2.nhn = 1;
        this.gdp.receiveMessage(enm2);
    }

    private void bjq() {
        if (this.gdq == null) {
            return;
        }
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), this.gdp.getGUID());
        enq2.afrk = this.gdq.ID;
        enq2.nhn = 2;
        this.gdp.receiveMessage(enq2);
        this.gdq = null;
    }

    private void aaa(enr enr2) {
        if (enr2.hqo() == 2) {
            if (enr2.ago != 3) {
                return;
            }
            return;
        }
        if (enr2.hqo() == 1) {
            this.bjq();
            if (enr2.ago != 2) {
                assert (false);
                return;
            }
            if (enr2.dsi == null) {
                nhv.aav(5, "SFPersonalDeathManager", "handleAnnotationResponseMessage() Annotations == null");
                assert (false);
                return;
            }
            if (enr2.dsi.length != 1) {
                nhv.aav(5, "SFPersonalDeathManager", "handleAnnotationResponseMessage() Annotations.length != 1: " + enr2.dsi.length);
                assert (false);
                return;
            }
            this.gdq = enr2.dsi[0];
            return;
        }
        assert (false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

