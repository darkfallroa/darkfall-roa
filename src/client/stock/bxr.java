// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class bxr
extends bvy {
    foe npe;

    public bxr() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PING_WAYPOINT;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9255) {
            this.fdb();
            return;
        }
        if (!foo2.SourceObjectGUID.equalsObjectSpace(this.GUID)) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        this.npe = (foe)foo2;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector32 = nir.aaa(this.npe.ahvv, sFVector3);
        sFVector32.normalize();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(this.npe.ahvu);
        mhp2.agl(sFVector32);
        mhp2.setLength(500.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.ResourceTypes == null || mrn2.aghs == null) {
            this.fen();
            return;
        }
        if (mrn2.ResourceTypes.length <= 0 || mrn2.aghs.length <= 0) {
            this.fen();
            return;
        }
        float f = Float.MAX_VALUE;
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ajev[i].equals(this.npe.hjk) || !(mrn2.bldl[i] < f)) continue;
            f = mrn2.bldl[i];
            n = i;
        }
        if (mrn2.aghs.length < n + 1 || n == -1) {
            this.fen();
            return;
        }
        ggs ggs2 = (ggs)this.MessageDelegator.aap(17945, this.GUID, this.npe.ahvy);
        ggs2.agtj = true;
        ggs2.gta = mrn2.aghs[n];
        ggs2.stv = this.npe.ahvw;
        ggs2.ccrg = this.npe.cqug;
        this.MessageDelegator.abd(ggs2);
    }

    private void fen() {
        this.aae(this.npe.SourceObjectGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Out of range!"));
    }
}

