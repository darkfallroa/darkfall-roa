// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class chw
extends cgf
implements cgj {
    private Map lzk = ner.rzk();
    private Map pej = ner.rzk();
    private boolean pei = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!SFDarkfallConfig.bpii) {
            this.pei = false;
            return;
        }
        if (!this.pei) {
            this.fxs();
            this.pei = true;
        }
        if (!this.pej.isEmpty()) {
            for (Map.Entry entry : this.pej.entrySet()) {
                SFGUID sFGUID = this.MessageDelegator.kbu();
                this.aaa(sFGUID, (String)entry.getKey(), (SFVector3)entry.getValue(), SFResourceConstants.uox);
                this.lzk.put((String)entry.getKey(), new nhz(entry.getValue(), sFGUID));
            }
            this.pej.clear();
        }
    }

    private void aaa(SFGUID sFGUID, String string, SFVector3 sFVector3, int n) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(string);
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = n;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void auf(SFGUID sFGUID) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.MessageDelegator.bel(sFGUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24073: {
                this.aaa((fiq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fiq fiq2) {
        switch (fiq2.ahmq) {
            case 1: {
                this.aab(fiq2);
                break;
            }
            case 2: {
                this.aac(fiq2);
                break;
            }
            case 3: {
                this.fxt();
                break;
            }
        }
    }

    void aab(fiq fiq2) {
        if (fiq2.ahms != null && fiq2.ahmr != null && fiq2.ahms.length == fiq2.ahmr.length) {
            for (int i = 0; i < fiq2.ahms.length; ++i) {
                if (fiq2.ahms[i] == null || this.lzk.containsKey(fiq2.ahms[i]) || this.pej.containsKey(fiq2.ahms[i])) continue;
                this.pej.put(fiq2.ahms[i], fiq2.ahmr[i]);
            }
        }
    }

    void aac(fiq fiq2) {
        if (fiq2.ahms != null && fiq2.ahmr != null && fiq2.ahms.length == fiq2.ahmr.length) {
            for (int i = 0; i < fiq2.ahms.length; ++i) {
                if (this.pej.containsKey(fiq2.ahms[i])) {
                    this.pej.remove(fiq2.ahms[i]);
                }
                if (!this.lzk.containsKey(fiq2.ahms[i])) continue;
                nhz nhz2 = (nhz)this.lzk.remove(fiq2.ahms[i]);
                this.auf((SFGUID)nhz2.bszw);
            }
        }
    }

    private void fxs() {
        for (Map.Entry entry : this.lzk.entrySet()) {
            this.aaa((SFGUID)((nhz)entry.getValue()).bszw, (String)entry.getKey(), (SFVector3)((nhz)entry.getValue()).bszv, SFResourceConstants.uox);
        }
    }

    private void fxt() {
        this.pej.clear();
        for (nhz nhz2 : this.lzk.values()) {
            if (nhz2.bszw == null) continue;
            this.auf((SFGUID)nhz2.bszw);
        }
        this.lzk.clear();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.fxt();
    }
}

