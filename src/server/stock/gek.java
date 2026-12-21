// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gek
extends epa {
    private static final int hgt = 10;
    private afn hgu = null;
    private amg[] apl = null;
    private beo dHO = null;
    private int hgv = 0;

    public gek() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.SKILL_CREATOR;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        int n3;
        if (ayz2 == null) {
            dkh.c(5, "SFSkillCreatorFO", "doFunction() FunctionMessage is null.");
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9235) {
            dkh.c(5, "SFSkillCreatorFO", "doFunction() Invalid message received: " + ayz2.getClass().getName());
            this.aAC();
            return;
        }
        this.hgu = (afn)ayz2;
        this.apl = this.hgu.apl;
        if (this.apl == null || this.apl.length == 0) {
            dkh.c(5, "SFSkillCreatorFO", "doFunction() SkillItems array is null or empty.");
            this.aAC();
            return;
        }
        this.dHO = (beo)this.MessageDelegator.br(this.hgu.TargetObjectGUID);
        if (this.dHO == null) {
            dkh.c(5, "SFSkillCreatorFO", "doFunction() TargetObject " + this.hgu.TargetObjectGUID + " was not found.");
            this.aAC();
            return;
        }
        ArrayList arrayList = kvs.cgy();
        int n4 = this.apl.length;
        for (n3 = 0; n3 < n4; ++n3) {
            if (this.apl[n3].SkillType <= 0) {
                dkh.c(5, "SFSkillCreatorFO", "doFunction() SkillType " + n3 + " is invalid.");
                ++this.hgv;
                continue;
            }
            if (this.dHO.aty().oG(this.apl[n3].SkillType)) {
                ++this.hgv;
                continue;
            }
            arrayList.add(this.apl[n3]);
            if (!this.hgu.apm || !Xl.isDescendant(this.apl[n3].SkillType, arc.aSL)) continue;
            int n5 = lji.a(this.apl[n3].SkillType, SFSkillConstants$RelationTypes.MAGIC_SCHOOL_SKILL);
            if (n5 <= 0) {
                dkh.c(5, "SFSkillCreatorFO", "doFunction() MagicSchoolSkillType is invalid for skill '" + this.apl[n3].getSkillName() + "'");
                continue;
            }
            if (this.dHO.aty().oG(n5)) continue;
            amg amg2 = new amg();
            amg2.SkillType = n5;
            amg2.SkillLevel = 1.0f;
            arrayList.add(amg2);
        }
        if (arrayList.isEmpty()) {
            this.aAC();
            return;
        }
        n4 = arrayList.size();
        for (n3 = 0; n3 < n4; ++n3) {
            this.apl = arrayList.toArray(new amg[arrayList.size()]);
            this.a(10 + n3, this.apl[n3].SkillType, this.hgu.SourceObjectGUID, this.apl[n3].SkillLevel);
        }
    }

    @Override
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
        if (csh2.ac() == -1) {
            dkh.c(5, "SFSkillCreatorFO", "handleSkillCreateResponse() MessageTag is invalid.");
            return;
        }
        kor kor2 = csh2.dYB;
        if (kor2 == null) {
            dkh.c(5, "SFSkillCreatorFO", "handleSkillCreateResponse() Skill received from resourcemanager is null.");
            int n2 = csh2.ac() - 10;
            dkh.c(5, "SFSkillCreatorFO", "handleSkillCreateResponse() Skill '" + this.apl[n2].getSkillName() + "' could not be created.");
        } else if (this.dHO.aty().oG(kor2.gQ())) {
            dkh.c(5, "SFSkillCreatorFO", "handleSkillCreateResponse() TargetObject " + this.dHO.getGUID() + " already contains skill '" + kor2.getName() + "'");
        } else {
            this.MessageDelegator.a(kor2);
            this.dHO.aty().a(kor2, false);
            this.dHO.atz().l(kor2.getGUID(), kor2.gQ());
            SFGUID sFGUID = bvd.i(bvd.cXO, this.dHO.atU().uD());
            this.d(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_ADDED, new lns(kor2.cdz()));
        }
        ++this.hgv;
        if (this.hgv == this.apl.length) {
            this.aAC();
        }
    }

    private void d(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        assert (sFChatConstants$ChatNotificationType != null);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void a(int n2, int n3, SFGUID sFGUID, float f2) {
        assert (n3 > 0);
        assert (sFGUID != null);
        mai mai2 = (mai)this.MessageDelegator.a(4609, this.GUID, bvd.cXv);
        mai2.bu = n2;
        mai2.SkillType = n3;
        mai2.aJF = 1;
        mai2.UG = sFGUID;
        mai2.SkillLevel = f2;
        this.MessageDelegator.w(mai2);
    }
}

