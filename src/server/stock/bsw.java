// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bsw
extends esw
implements lct {
    private Map cAo = kvs.cgz();
    private Map cOO = kvs.cgz();
    private Map cOP = kvs.cgz();
    private Map cOQ = kvs.cgz();
    private boolean cKd = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFGUID sFGUID;
        if (!hip.icS) {
            this.cKd = false;
            return;
        }
        if (!this.cKd) {
            this.Uw();
            this.cKd = true;
        }
        if (!this.cOP.isEmpty()) {
            for (Map.Entry entry : this.cOP.entrySet()) {
                sFGUID = this.MessageDelegator.DT();
                this.a(sFGUID, (String)entry.getKey(), (SFVector3)entry.getValue(), lft.lbS);
                this.cAo.put(entry.getKey(), new gms(entry.getValue(), sFGUID));
            }
            this.cOP.clear();
        }
        if (!this.cOQ.isEmpty()) {
            for (Map.Entry entry : this.cOQ.entrySet()) {
                sFGUID = this.MessageDelegator.DT();
                this.a(sFGUID, (String)entry.getKey(), (SFVector3)entry.getValue(), lft.lbT);
                this.cOO.put(entry.getKey(), new gms(entry.getValue(), sFGUID));
            }
            this.cOQ.clear();
        }
    }

    private void a(SFGUID sFGUID, String string, SFVector3 sFVector3, int n2) {
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID;
        jly2.Ou = new lns(string);
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = n2;
        jly2.egB = sFVector3;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
    }

    private void cj(SFGUID sFGUID) {
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID;
        this.MessageDelegator.w(jly2);
        this.MessageDelegator.gA(sFGUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18723: {
                this.a((apw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(apw apw2) {
        switch (apw2.aOk) {
            case 1: {
                this.b(apw2);
                break;
            }
            case 2: {
                this.c(apw2);
                break;
            }
            case 3: {
                this.VP();
                break;
            }
        }
    }

    private void b(apw apw2) {
        int n2;
        if (apw2.aOm != null && apw2.aOl != null && apw2.aOm.length == apw2.aOl.length) {
            for (n2 = 0; n2 < apw2.aOm.length; ++n2) {
                if (apw2.aOm[n2] == null || this.cAo.containsKey(apw2.aOm[n2]) || this.cOP.containsKey(apw2.aOm[n2])) continue;
                this.cOP.put(apw2.aOm[n2], apw2.aOl[n2]);
            }
        }
        if (apw2.aOo != null && apw2.aOn != null && apw2.aOo.length == apw2.aOn.length) {
            for (n2 = 0; n2 < apw2.aOo.length; ++n2) {
                if (apw2.aOo[n2] == null || this.cOO.containsKey(apw2.aOo[n2]) || this.cOQ.containsKey(apw2.aOo[n2])) continue;
                this.cOQ.put(apw2.aOo[n2], apw2.aOn[n2]);
            }
        }
    }

    private void VP() {
        this.cOQ.clear();
        this.cOP.clear();
        for (gms gms2 : this.cAo.values()) {
            if (gms2.fGJ == null) continue;
            this.cj((SFGUID)gms2.fGJ);
        }
        this.cAo.clear();
        for (gms gms2 : this.cOO.values()) {
            if (gms2.fGJ == null) continue;
            this.cj((SFGUID)gms2.fGJ);
        }
        this.cOO.clear();
    }

    private void c(apw apw2) {
        gms gms2;
        int n2;
        if (apw2.aOm != null && apw2.aOl != null && apw2.aOm.length == apw2.aOl.length) {
            for (n2 = 0; n2 < apw2.aOm.length; ++n2) {
                if (this.cOP.containsKey(apw2.aOm[n2])) {
                    this.cOP.remove(apw2.aOm[n2]);
                }
                if (!this.cAo.containsKey(apw2.aOm[n2])) continue;
                gms2 = (gms)this.cAo.remove(apw2.aOm[n2]);
                this.cj((SFGUID)gms2.fGJ);
            }
        }
        if (apw2.aOo != null && apw2.aOn != null && apw2.aOo.length == apw2.aOn.length) {
            for (n2 = 0; n2 < apw2.aOo.length; ++n2) {
                if (this.cOQ.containsKey(apw2.aOo[n2])) {
                    this.cOQ.remove(apw2.aOo[n2]);
                }
                if (!this.cOO.containsKey(apw2.aOo[n2])) continue;
                gms2 = (gms)this.cOO.remove(apw2.aOo[n2]);
                this.cj((SFGUID)gms2.fGJ);
            }
        }
    }

    private void Uw() {
        for (Map.Entry entry : this.cAo.entrySet()) {
            this.a((SFGUID)((gms)entry.getValue()).fGJ, (String)entry.getKey(), (SFVector3)((gms)entry.getValue()).fGI, lft.lbS);
        }
        for (Map.Entry entry : this.cOO.entrySet()) {
            this.a((SFGUID)((gms)entry.getValue()).fGJ, (String)entry.getKey(), (SFVector3)((gms)entry.getValue()).fGI, lft.lbT);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.VP();
    }
}

