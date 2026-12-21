// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bxq
extends bvy {
    fod npd;

    public bxq() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PING_CLAN_WAYPOINT;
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
        if (foo2.kor() != 9258) {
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
        this.npd = (fod)foo2;
        if (this.npd.ahvu == null || this.npd.ahvv == null || this.npd.hnr == null) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector32 = nir.aaa(this.npd.ahvv, sFVector3);
        sFVector32.normalize();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(this.npd.ahvu);
        mhp2.agl(sFVector32);
        mhp2.setLength(500.0f);
        this.MessageDelegator.aaa(mhp2);
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.ResourceTypes == null || mrn2.aghs == null || mrn2.ajev == null || mrn2.bldl == null) {
            this.fen();
            return;
        }
        if (mrn2.ResourceTypes.length <= 0 || mrn2.aghs.length <= 0 || mrn2.ajev.length <= 0 || mrn2.bldl.length <= 0) {
            this.fen();
            return;
        }
        float f = Float.MAX_VALUE;
        int n = -1;
        int n2 = mrn2.ResourceTypes.length;
        if (mrn2.ajev.length < n2) {
            n2 = mrn2.ajev.length;
        }
        if (mrn2.bldl.length < n2) {
            n2 = mrn2.bldl.length;
        }
        for (int i = 0; i < n2; ++i) {
            if (mrn2.ajev[i].equals(this.npd.hjk) || !(mrn2.bldl[i] < f)) continue;
            f = mrn2.bldl[i];
            n = i;
        }
        if (mrn2.aghs.length < n + 1 || n == -1) {
            this.fen();
            return;
        }
        SFGUID sFGUID = this.npd.ahvw;
        if (sFGUID == null) {
            sFGUID = this.npd.SourceObjectGUID;
        }
        fdk fdk2 = (fdk)this.MessageDelegator.aap(13964, sFGUID, this.npd.hnr);
        fdk2.agtj = true;
        fdk2.agtk = this.npd.ahvx;
        fdk2.gta = mrn2.aghs[n];
        this.MessageDelegator.abd(fdk2);
    }

    private void fen() {
        if (this.npd == null || this.npd.SourceObjectGUID == null) {
            return;
        }
        this.aae(this.npd.SourceObjectGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("Out of range!"));
    }
}

