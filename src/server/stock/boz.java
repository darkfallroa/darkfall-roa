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

public class boz
extends esw
implements lct {
    private Map cKb = kvs.cgz();
    private Map cKc = kvs.cgz();
    private boolean cKd = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!hip.icS) {
            this.cKd = false;
            return;
        }
        if (!this.cKd) {
            this.Uw();
            this.cKd = true;
        }
        if (!this.cKc.isEmpty()) {
            for (Map.Entry entry : this.cKc.entrySet()) {
                SFGUID sFGUID = this.MessageDelegator.DT();
                this.a(sFGUID, (String)entry.getKey(), (SFVector3)entry.getValue(), lft.lbU);
                this.cKb.put(entry.getKey(), new gms(entry.getValue(), sFGUID));
            }
            this.cKc.clear();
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
            case 24073: {
                this.a((dvf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(dvf dvf2) {
        switch (dvf2.eHF) {
            case 1: {
                this.b(dvf2);
                break;
            }
            case 2: {
                this.c(dvf2);
                break;
            }
            case 3: {
                this.Ux();
                break;
            }
        }
    }

    void b(dvf dvf2) {
        if (dvf2.eHH != null && dvf2.eHG != null && dvf2.eHH.length == dvf2.eHG.length) {
            for (int i2 = 0; i2 < dvf2.eHH.length; ++i2) {
                if (dvf2.eHH[i2] == null || this.cKb.containsKey(dvf2.eHH[i2]) || this.cKc.containsKey(dvf2.eHH[i2])) continue;
                this.cKc.put(dvf2.eHH[i2], dvf2.eHG[i2]);
            }
        }
    }

    void c(dvf dvf2) {
        if (dvf2.eHH != null && dvf2.eHG != null && dvf2.eHH.length == dvf2.eHG.length) {
            for (int i2 = 0; i2 < dvf2.eHH.length; ++i2) {
                if (this.cKc.containsKey(dvf2.eHH[i2])) {
                    this.cKc.remove(dvf2.eHH[i2]);
                }
                if (!this.cKb.containsKey(dvf2.eHH[i2])) continue;
                gms gms2 = (gms)this.cKb.remove(dvf2.eHH[i2]);
                this.cj((SFGUID)gms2.fGJ);
            }
        }
    }

    private void Uw() {
        for (Map.Entry entry : this.cKb.entrySet()) {
            this.a((SFGUID)((gms)entry.getValue()).fGJ, (String)entry.getKey(), (SFVector3)((gms)entry.getValue()).fGI, lft.lbU);
        }
    }

    private void Ux() {
        this.cKc.clear();
        for (gms gms2 : this.cKb.values()) {
            if (gms2.fGJ == null) continue;
            this.cj((SFGUID)gms2.fGJ);
        }
        this.cKb.clear();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.Ux();
    }
}

