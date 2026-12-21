// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;

public class bgy
extends bgx {
    private Map jkd = ner.rzk();
    private boolean jke = false;

    @Override
    public void initialize() {
        super.initialize();
        net.bpge = this.getGUID();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                this.aab((gze)sFMessageBase);
                break;
            }
            case 2574: {
                this.aaa((fpz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aac(bgw bgw2) {
        assert (this.MessageDelegator != null);
        SFGUID sFGUID = this.MessageDelegator.kbu();
        this.jkd.put(bgw2.ID, sFGUID);
        if (!this.jke) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.gnr = bgw2.gnr;
        sFGuiMarkerRequestMessage.ID = bgw2.ID;
        sFGuiMarkerRequestMessage.ahxt = bgw2.Position;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        sFGuiMarkerRequestMessage.ahxs = new nmc(bgw2.gnq);
        sFGuiMarkerRequestMessage.aigi = bgw2.aigi;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(bgw2.ResourceType);
        if (njb2 == null) {
            sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/resources/doom_01.dds");
            sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uqg;
        } else {
            sFGuiMarkerRequestMessage.Texture = njb2.fja();
            sFGuiMarkerRequestMessage.ResourceType = bgw2.ResourceType;
        }
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    @Override
    protected void aad(bgw bgw2) {
        SFGUID sFGUID = (SFGUID)this.jkd.remove(bgw2.ID);
        assert (sFGUID != null);
        this.MessageDelegator.bel(sFGUID);
        if (!this.jke) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void aaa(asq[] asqArray) {
        if (asqArray == null) {
            return;
        }
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (!(asqArray[i] instanceof asx)) continue;
            this.aaa((asx)asqArray[i]);
        }
    }

    private void aaa(asx asx2) {
        if (!((asx2.goz & 1) <= 0 || this.jjz != null && this.jjz.containsKey(asx2.ID))) {
            this.aaa(asx2.ID, asx2.gnq, asx2.ResourceType, asx2.Position, asx2.gnr, asx2.aigi);
        }
        if ((asx2.goz & 2) > 0) {
            if (this.jjz != null && this.jjz.containsKey(asx2.ID)) {
                this.asz(asx2.ID);
            }
            this.aaa(asx2.ID, asx2.gnq, asx2.ResourceType, asx2.Position, asx2.gnr, asx2.aigi);
        }
        if ((asx2.goz & 4) > 0) {
            this.asz(asx2.ID);
        }
    }

    private void aaa(fpz fpz2) {
        if (!fpz2.aej().equals(this.getGUID())) {
            fpz2.aal(this.getGUID());
            this.MessageDelegator.abd(fpz2);
            return;
        }
        if (this.jke == fpz2.qsi) {
            return;
        }
        this.jke = fpz2.qsi;
        if (this.jke && this.jjz != null) {
            for (Integer n : this.jjz.keySet()) {
                bgw bgw2 = (bgw)this.jjz.get(n);
                SFGUID sFGUID = (SFGUID)this.jkd.get(n);
                SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
                sFGuiMarkerRequestMessage.gnr = bgw2.gnr;
                sFGuiMarkerRequestMessage.ID = bgw2.ID;
                sFGuiMarkerRequestMessage.ahxt = bgw2.Position;
                sFGuiMarkerRequestMessage.lkt = sFGUID;
                sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
                sFGuiMarkerRequestMessage.Rotation = 0.0f;
                sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
                sFGuiMarkerRequestMessage.ahxs = new nmc(bgw2.gnq);
                sFGuiMarkerRequestMessage.aigi = bgw2.aigi;
                njb njb2 = (njb)SFGamelogicInfo.sby().dxj(bgw2.ResourceType);
                if (njb2 == null) {
                    sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/resources/doom_01.dds");
                    sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uqk;
                } else {
                    sFGuiMarkerRequestMessage.Texture = njb2.fja();
                    sFGuiMarkerRequestMessage.ResourceType = bgw2.ResourceType;
                }
                this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
            }
        }
    }

    private void aab(gze gze2) {
        this.aaa(gze2.ajzz);
    }
}

