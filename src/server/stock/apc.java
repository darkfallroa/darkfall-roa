// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class apc
extends fpw {
    private Map aNq = kvs.cgz();
    private boolean aNr = false;

    @Override
    public void initialize() {
        super.initialize();
        bvd.cZg = this.getGUID();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                this.a((brv)sFMessageBase);
                break;
            }
            case 2574: {
                this.a((cxh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(igf igf2) {
        assert (this.MessageDelegator != null);
        SFGUID sFGUID = this.MessageDelegator.DT();
        this.aNq.put(igf2.ID, sFGUID);
        if (!this.aNr) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.egB = igf2.Position;
        jly2.abu = sFGUID;
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        jly2.Ou = new fsj(igf2.bD);
        cex cex2 = (cex)hsj.bvJ().pi(igf2.ResourceType);
        if (cex2 == null) {
            jly2.hO = new lzk(16, 16, "gui/resources/doom_01.dds");
            jly2.ResourceType = lft.lcd;
        } else {
            jly2.hO = cex2.kS();
            jly2.ResourceType = igf2.ResourceType;
        }
        this.MessageDelegator.w(jly2);
    }

    @Override
    protected void b(igf igf2) {
        SFGUID sFGUID = (SFGUID)this.aNq.remove(igf2.ID);
        assert (sFGUID != null);
        this.MessageDelegator.gA(sFGUID);
        if (!this.aNr) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.abu = sFGUID;
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        this.MessageDelegator.w(jly2);
    }

    private void b(enm[] enmArray) {
        if (enmArray == null) {
            return;
        }
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(enmArray[i2] instanceof fan)) continue;
            this.a((fan)enmArray[i2]);
        }
    }

    private void a(fan fan2) {
        if (!((fan2.aGI & 1) <= 0 || this.gmG != null && this.gmG.containsKey(fan2.ID))) {
            this.a(fan2.ID, fan2.bD, fan2.ResourceType, fan2.Position, fan2.dCB);
        }
        if ((fan2.aGI & 2) > 0) {
            if (this.gmG != null && this.gmG.containsKey(fan2.ID)) {
                this.ue(fan2.ID);
            }
            this.a(fan2.ID, fan2.bD, fan2.ResourceType, fan2.Position, fan2.dCB);
        }
        if ((fan2.aGI & 4) > 0) {
            this.ue(fan2.ID);
        }
    }

    private void a(cxh cxh2) {
        if (!cxh2.cC().equals(this.getGUID())) {
            cxh2.l(this.getGUID());
            this.MessageDelegator.w(cxh2);
            return;
        }
        if (this.aNr == cxh2.dCw) {
            return;
        }
        this.aNr = cxh2.dCw;
        if (this.aNr && this.gmG != null) {
            for (Integer n2 : this.gmG.keySet()) {
                igf igf2 = (igf)this.gmG.get(n2);
                SFGUID sFGUID = (SFGUID)this.aNq.get(n2);
                jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
                jly2.egB = igf2.Position;
                jly2.abu = sFGUID;
                jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
                jly2.Rotation = 0.0f;
                jly2.auR = new SFVector2(1.0f, 1.0f);
                jly2.Ou = new fsj(igf2.bD);
                cex cex2 = (cex)hsj.bvJ().pi(igf2.ResourceType);
                if (cex2 == null) {
                    jly2.hO = new lzk(16, 16, "gui/resources/doom_01.dds");
                    jly2.ResourceType = lft.lch;
                } else {
                    jly2.hO = cex2.kS();
                    jly2.ResourceType = igf2.ResourceType;
                }
                this.MessageDelegator.w(jly2);
            }
        }
    }

    private void a(brv brv2) {
        this.b(brv2.Li);
    }
}

