// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ckq
extends epa {
    private static final float dHK = 5.0f;
    private static final float dHL = 40.0f;
    private static final boolean dHM = true;
    private gfz dHN = null;
    private beo dHO = null;

    public ckq() {
        this.fuB = SFFunctionConstants.FunctionObjectTypes.SKILL_CREATOR;
    }

    public final void a(int n, ayz ayz2) {
        if (DfRoa64Manuals.handle(this, n, ayz2)) {
            return;
        }
        if (ayz2 == null) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)"doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9246) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)("doFunction() Invalid message received: " + ayz2.getClass().getName()));
            this.aAC();
            return;
        }
        this.dHN = (gfz)ayz2;
        if (this.dHN.hjw == null) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)"doFunction() ManualGUID is null.");
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        if (this.dHN.hjx <= 0) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)"doFunction() ManualSkillType is invalid.");
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        this.dHO = (beo)this.MessageDelegator.br(this.dHN.TargetObjectGUID);
        if (this.dHO == null) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)("doFunction() TargetObject " + this.dHN.TargetObjectGUID + " was not found."));
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        kor kor2 = this.dHO.aty().jm(this.dHN.hjx);
        if (kor2 == null) {
            String string = hsj.bvK().getName(this.dHN.hjx);
            boolean bl = true;
            SFTrainingRule sFTrainingRule = lji.Lk((int)this.dHN.hjx);
            if (sFTrainingRule == null) {
                dkh.c((int)5, (String)"SFReadManualFO", (String)("doFunction() No trainingrule found for skill '" + string + "'"));
                bl = false;
                bl = true;
            }
            if (!bl) {
                if (this.dHN.Cq()) {
                    this.a((ayz)this.dHN, false);
                }
                this.aAC();
                return;
            }
            this.a(this.dHN.hjx, this.dHN.SourceObjectGUID, 1.0f);
            return;
        }
        if (kor2.cdw() >= 40.0f) {
            SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)this.dHO.atU().uD());
            this.d(sFGUID, SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_MANUAL_SKILL_TOO_HIGH, new hbe[]{new lns(kor2.cdz())});
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        gxu gxu2 = (gxu)this.dHO.eR().rK();
        boolean bl = gxu2.it(this.dHN.hjw);
        if (!bl) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)("doFunction() ManualItem " + this.dHN.hjw + " could not be removed."));
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        if (kor2 instanceof aml) {
            ((aml)kor2).bs(5.0f);
        } else if (kor2 instanceof fgx) {
            ((fgx)kor2).bs(5.0f);
        } else {
            dkh.c((int)5, (String)"SFReadManualFO", (String)"doFunction() Unknown skilltype");
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        if (this.dHN.Cq()) {
            this.a((ayz)this.dHN, true);
        }
        this.aAC();
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4610: {
                this.a((csh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(csh csh2) {
        kor kor2 = csh2.dYB;
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)"handleSkillCreateResponse() Skill received from resourcemanager is null.");
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        gxu gxu2 = (gxu)this.dHO.eR().rK();
        boolean bl = gxu2.it(this.dHN.hjw);
        if (!bl) {
            dkh.c((int)5, (String)"SFReadManualFO", (String)("handleSkillCreateResponse() ManualItem " + this.dHN.hjw + " could not be removed."));
            if (this.dHN.Cq()) {
                this.a((ayz)this.dHN, false);
            }
            this.aAC();
            return;
        }
        this.MessageDelegator.a((kof)kor2);
        this.dHO.aty().a(kor2, false);
        this.dHO.atz().l(kor2.getGUID(), kor2.gQ());
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)this.dHO.atU().uD());
        this.d(sFGUID, SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_ADDED, new hbe[]{new lns(kor2.cdz())});
        if (this.dHN.Cq()) {
            this.a((ayz)this.dHN, true);
        }
        this.aAC();
    }

    private void d(SFGUID sFGUID, SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        assert (chatNotificationType != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w((SFMessageBase)heu2);
    }

    private void a(int n, SFGUID sFGUID, float f) {
        assert (n > 0);
        assert (sFGUID != null);
        mai mai2 = (mai)this.MessageDelegator.a(4609, this.GUID, bvd.cXv);
        mai2.SkillType = n;
        mai2.aJF = 1;
        mai2.UG = sFGUID;
        mai2.SkillLevel = f;
        this.MessageDelegator.w((SFMessageBase)mai2);
    }
}

