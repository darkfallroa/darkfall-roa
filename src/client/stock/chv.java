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

public class chv
extends cgf
implements cgj {
    private Map lnc = ner.rzk();
    private Map pef = ner.rzk();
    private Map peg = ner.rzk();
    private Map peh = ner.rzk();
    private boolean pei = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFGUID sFGUID;
        if (!SFDarkfallConfig.bpii) {
            this.pei = false;
            return;
        }
        if (!this.pei) {
            this.fxs();
            this.pei = true;
        }
        if (!this.peg.isEmpty()) {
            for (Map.Entry entry : this.peg.entrySet()) {
                sFGUID = this.MessageDelegator.kbu();
                this.aaa(sFGUID, (String)entry.getKey(), (SFVector3)entry.getValue(), SFResourceConstants.uov);
                this.lnc.put((String)entry.getKey(), new nhz(entry.getValue(), sFGUID));
            }
            this.peg.clear();
        }
        if (!this.peh.isEmpty()) {
            for (Map.Entry entry : this.peh.entrySet()) {
                sFGUID = this.MessageDelegator.kbu();
                this.aaa(sFGUID, (String)entry.getKey(), (SFVector3)entry.getValue(), SFResourceConstants.uow);
                this.pef.put((String)entry.getKey(), new nhz(entry.getValue(), sFGUID));
            }
            this.peh.clear();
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
            case 18723: {
                this.aaa((ewg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ewg ewg2) {
        switch (ewg2.aggt) {
            case 1: {
                this.aab(ewg2);
                break;
            }
            case 2: {
                this.aac(ewg2);
                break;
            }
            case 3: {
                this.fxr();
                break;
            }
        }
    }

    private void aab(ewg ewg2) {
        int n;
        if (ewg2.lur != null && ewg2.lus != null && ewg2.lur.length == ewg2.lus.length) {
            for (n = 0; n < ewg2.lur.length; ++n) {
                if (ewg2.lur[n] == null || this.lnc.containsKey(ewg2.lur[n]) || this.peg.containsKey(ewg2.lur[n])) continue;
                this.peg.put(ewg2.lur[n], ewg2.lus[n]);
            }
        }
        if (ewg2.aggv != null && ewg2.aggu != null && ewg2.aggv.length == ewg2.aggu.length) {
            for (n = 0; n < ewg2.aggv.length; ++n) {
                if (ewg2.aggv[n] == null || this.pef.containsKey(ewg2.aggv[n]) || this.peh.containsKey(ewg2.aggv[n])) continue;
                this.peh.put(ewg2.aggv[n], ewg2.aggu[n]);
            }
        }
    }

    private void fxr() {
        this.peh.clear();
        this.peg.clear();
        for (nhz nhz2 : this.lnc.values()) {
            if (nhz2.bszw == null) continue;
            this.auf((SFGUID)nhz2.bszw);
        }
        this.lnc.clear();
        for (nhz nhz2 : this.pef.values()) {
            if (nhz2.bszw == null) continue;
            this.auf((SFGUID)nhz2.bszw);
        }
        this.pef.clear();
    }

    private void aac(ewg ewg2) {
        nhz nhz2;
        int n;
        if (ewg2.lur != null && ewg2.lus != null && ewg2.lur.length == ewg2.lus.length) {
            for (n = 0; n < ewg2.lur.length; ++n) {
                if (this.peg.containsKey(ewg2.lur[n])) {
                    this.peg.remove(ewg2.lur[n]);
                }
                if (!this.lnc.containsKey(ewg2.lur[n])) continue;
                nhz2 = (nhz)this.lnc.remove(ewg2.lur[n]);
                this.auf((SFGUID)nhz2.bszw);
            }
        }
        if (ewg2.aggv != null && ewg2.aggu != null && ewg2.aggv.length == ewg2.aggu.length) {
            for (n = 0; n < ewg2.aggv.length; ++n) {
                if (this.peh.containsKey(ewg2.aggv[n])) {
                    this.peh.remove(ewg2.aggv[n]);
                }
                if (!this.pef.containsKey(ewg2.aggv[n])) continue;
                nhz2 = (nhz)this.pef.remove(ewg2.aggv[n]);
                this.auf((SFGUID)nhz2.bszw);
            }
        }
    }

    private void fxs() {
        for (Map.Entry entry : this.lnc.entrySet()) {
            this.aaa((SFGUID)((nhz)entry.getValue()).bszw, (String)entry.getKey(), (SFVector3)((nhz)entry.getValue()).bszv, SFResourceConstants.uov);
        }
        for (Map.Entry entry : this.pef.entrySet()) {
            this.aaa((SFGUID)((nhz)entry.getValue()).bszw, (String)entry.getKey(), (SFVector3)((nhz)entry.getValue()).bszv, SFResourceConstants.uow);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.fxr();
    }
}

