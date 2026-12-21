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

public class glh
extends esw
implements lct {
    private Map hsl = kvs.cgz();
    private Map hsm = kvs.cgz();
    private boolean cKd = false;
    private long hsn = 0L;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caC()) {
            case 11099: {
                btz btz2 = (btz)sFMessageBase;
                int n2 = btz2.bxp;
                switch (n2) {
                    case 0: {
                        this.c(btz2);
                        break block0;
                    }
                    case 1: {
                        this.d(btz2);
                    }
                }
            }
        }
    }

    private void c(btz btz2) {
        if (btz2.cQS != null && btz2.DisplayName != null && btz2.Position != null && btz2.ResourceType != -1 && btz2.Duration >= 0.0 && btz2.amg >= 0.0) {
            if (this.hsl.containsKey(btz2.cQS)) {
                int intVal = (int)this.hsl.get(btz2.cQS);
                intVal = new int(btz2.cQS, btz2.Position, btz2.ResourceType, btz2.DisplayName, btz2.Duration, btz2.amg, this.MessageDelegator.yx().TotalTime);
                this.hsl.put(btz2.cQS, intVal);
                this.b(intVal);
                return;
            }
            if (this.hsm.containsKey(btz2.cQS)) {
                this.hsm.put(btz2.cQS, new int(btz2.cQS, btz2.Position, btz2.ResourceType, btz2.DisplayName, btz2.Duration, btz2.amg, this.MessageDelegator.yx().TotalTime));
                return;
            }
            this.hsm.put(btz2.cQS, new int(btz2.cQS, btz2.Position, btz2.ResourceType, btz2.DisplayName, btz2.Duration, btz2.amg, this.MessageDelegator.yx().TotalTime));
        } else {
            dkh.c(5, "SFMapMarkerTimerClientManager", "addTimerMarkerInWaitList() Invalid marker provided");
        }
    }

    private void d(btz btz2) {
        String string = btz2.DisplayName;
        int intVal = (int)this.hsl.remove(btz2.cQS);
        if (intVal != null) {
            this.cj(intVal.bHD());
            return;
        }
        intVal = (int)this.hsm.remove(btz2.cQS);
        if (intVal != null) {
            return;
        }
        dkh.c(5, "SFMapMarkerTimerClientManager", "removeTimerMarker() There Is No Marker With Name " + string);
    }

    private void a(int intVal) {
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = intVal.bHD();
        jly2.Ou = new lns(intVal.bHC());
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = intVal.br();
        jly2.egB = intVal.getPosition();
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
        this.hsl.put(intVal.bHD(), intVal);
    }

    private void Uw() {
        if (!this.hsl.isEmpty()) {
            for (int intVal : this.hsl.values()) {
                this.a(intVal);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hsn == (long)sFGameTime.TotalTime) {
            return;
        }
        this.hsn = (long)sFGameTime.TotalTime;
        if (!this.hsm.isEmpty()) {
            for (int intVal : this.hsm.values()) {
                if (intVal.bHF()) continue;
                intVal.F(sFGameTime.TotalTime);
            }
        }
        if (!this.hsl.isEmpty()) {
            for (int intVal : this.hsl.values()) {
                if (intVal.bHF()) continue;
                intVal.F(sFGameTime.TotalTime);
            }
        }
        if (!hip.icS) {
            this.cKd = false;
            return;
        }
        if (!this.cKd) {
            this.Uw();
            this.cKd = true;
        }
        if (!this.hsm.isEmpty()) {
            for (int intVal : this.hsm.values()) {
                this.a(intVal);
            }
            this.hsm.clear();
        }
        if (!this.hsl.isEmpty()) {
            for (int intVal : this.hsl.values()) {
                boolean bl2 = intVal.bHF();
                boolean bl3 = intVal.bHG();
                boolean bl4 = intVal.bHI();
                if (!bl4) continue;
                if (!bl2 || bl3) {
                    this.b(intVal);
                }
                if (!bl2 || !bl3) continue;
                intVal.ml(false);
            }
        }
    }

    private void b(int intVal) {
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        jly2.abu = intVal.bHD();
        jly2.Ou = new lns(intVal.bHC());
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = intVal.br();
        jly2.egB = intVal.getPosition();
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
    }

    private void bfC() {
        for (int intVal : this.hsm.values()) {
            if (intVal.bHD() == null) continue;
            this.MessageDelegator.gA(intVal.bHD());
        }
        this.hsm.clear();
        for (int intVal : this.hsl.values()) {
            if (intVal.bHD() == null) continue;
            this.cj(intVal.bHD());
        }
        this.hsl.clear();
    }

    private void cj(SFGUID sFGUID) {
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID;
        this.MessageDelegator.w(jly2);
        this.MessageDelegator.gA(sFGUID);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bfC();
    }
}

