// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bgz
extends bgx {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 22785: {
                this.aaa((enm)sFMessageBase);
                break;
            }
            case 22786: {
                this.aaa((enq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(enq enq2) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFAnnotationManagerServer", "handleAnnotationRemoveMessage() MessageDelegator == null");
            return;
        }
        enr enr2 = (enr)this.MessageDelegator.aap(22788, enq2.ess(), enq2.aej());
        enr2.nhn = enq2.nhn;
        enr2.dsi = new bgw[1];
        enr2.dsi[0] = this.asz(enq2.afrk);
        if (enr2.dsi[0] != null) {
            enr2.ago = 3;
        } else {
            enr2.dsi = null;
            enr2.ago = 5;
        }
        this.MessageDelegator.abd(enr2);
    }

    private void aaa(enm enm2) {
        boolean bl = true;
        if (enm2.gnq == null) {
            bl = false;
        } else if (enm2.ResourceType <= 0) {
            bl = false;
        } else if (enm2.Position == null) {
            bl = false;
        } else if (enm2.gnr && this.dqt() >= 1000) {
            bl = false;
        }
        enr enr2 = (enr)this.MessageDelegator.aap(22788, enm2.ess(), enm2.aej());
        enr2.nhn = enm2.nhn;
        if (bl) {
            int n = this.aaa(0, enm2.gnq, enm2.ResourceType, enm2.Position, enm2.gnr, enm2.aigi);
            if (n != 0) {
                enr2.ago = 2;
                bgw bgw2 = (bgw)this.jjz.get(n);
                enr2.dsi = new bgw[]{bgw2};
                aiq aiq2 = (aiq)this.MessageDelegator.aad(new SFGUID(this.getGUID().getNodeID(), this.getGUID().getObjectSpaceGUID(), 50));
                if (aiq2 == null) {
                    assert (false);
                } else {
                    aiq2.aaa(this.dqs());
                }
            } else {
                enr2.ago = 4;
            }
        } else {
            enr2.ago = 4;
        }
        this.MessageDelegator.abd(enr2);
    }

    public void aac(bgw[] bgwArray) {
        assert (this.jjz == null);
        if (bgwArray == null) {
            return;
        }
        int n = bgwArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(bgwArray[i].ID, bgwArray[i].gnq, bgwArray[i].ResourceType, bgwArray[i].Position, bgwArray[i].gnr, bgwArray[i].aigi);
        }
    }

    private void aae(bgw bgw2) {
        hdm hdm2 = (hdm)this.MessageDelegator.aap(12052, this.GUID, net.boyy);
        hdm2.goz = 1;
        hdm2.afrk = bgw2.ID;
        hdm2.Position = bgw2.Position;
        hdm2.ResourceType = bgw2.ResourceType;
        hdm2.gnq = bgw2.gnq;
        hdm2.gnr = bgw2.gnr;
        hdm2.aigi = bgw2.aigi;
        this.MessageDelegator.abd(hdm2);
    }

    private void ata(int n) {
        hdm hdm2 = (hdm)this.MessageDelegator.aap(12052, this.GUID, net.boyy);
        hdm2.goz = 4;
        hdm2.afrk = n;
        hdm2.Position = new SFVector3(0.0f, 0.0f, 0.0f);
        hdm2.gnq = "";
        this.MessageDelegator.abd(hdm2);
    }

    @Override
    protected void aac(bgw bgw2) {
        this.aae(bgw2);
        if (bgw2.gnr) {
            aiq aiq2 = (aiq)this.MessageDelegator.aad(new SFGUID(this.getGUID().getNodeID(), this.getGUID().getObjectSpaceGUID(), 50));
            if (SFGamelogicServerStatus.atr().ats()) {
                aiq2.dqj.aaa(this.dqs());
            }
        }
    }

    @Override
    protected void aad(bgw bgw2) {
        this.ata(bgw2.ID);
        if (bgw2.gnr) {
            aiq aiq2 = (aiq)this.MessageDelegator.aad(new SFGUID(this.getGUID().getNodeID(), this.getGUID().getObjectSpaceGUID(), 50));
            if (SFGamelogicServerStatus.atr().ats()) {
                aiq2.dqj.aaa(this.dqs());
            }
        }
    }
}

