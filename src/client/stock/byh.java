// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byh
extends bvy {
    private static final int nsf = 10;
    private fok nsg = null;
    private dni[] nsh = null;
    private cux npc = null;
    private int nsi = 0;

    private static boolean aaa(dni dni2) {
        if (dni2 == null || dni2.getSkillName() == null) {
            return false;
        }
        String string = dni2.getSkillName();
        if (string.equalsIgnoreCase("s_Slayer")) {
            return true;
        }
        for (int i = 1; i <= 7; ++i) {
            String string2 = qsz.fbg(i);
            if (string2 == null || !string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public byh() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SKILL_CREATOR;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        int n2;
        if (foo2 == null) {
            nhv.aav(5, "SFSkillCreatorFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9235) {
            nhv.aav(5, "SFSkillCreatorFO", "doFunction() Invalid message received: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nsg = (fok)foo2;
        this.nsh = this.nsg.nsh;
        if (this.nsh == null || this.nsh.length == 0) {
            nhv.aav(5, "SFSkillCreatorFO", "doFunction() SkillItems array is null or empty.");
            this.fdb();
            return;
        }
        this.npc = (cux)this.MessageDelegator.aad(this.nsg.TargetObjectGUID);
        if (this.npc == null) {
            nhv.aav(5, "SFSkillCreatorFO", "doFunction() TargetObject " + String.valueOf(this.nsg.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        ArrayList arrayList = ner.rzj();
        int n3 = this.nsh.length;
        for (n2 = 0; n2 < n3; ++n2) {
            Object object;
            if (this.nsh[n2].SkillType <= 0) {
                nhv.aav(5, "SFSkillCreatorFO", "doFunction() SkillType " + n2 + " is invalid.");
                ++this.nsi;
                continue;
            }
            if (this.npc.had().bzh(this.nsh[n2].SkillType)) {
                ++this.nsi;
                continue;
            }
            if (this.nsh.length > 1 && byh.aaa(this.nsh[n2])) {
                ++this.nsi;
                continue;
            }
            int n4 = SFSkillConstants.bwx(this.nsh[n2].SkillType);
            if (n4 != 0 && (object = SFDarkfallConstants.aal(SFDarkfallConstants.aar(this.npc.getResourceType()))) != null && !this.nsh[n2].getSkillName().toLowerCase().contains((CharSequence)object)) {
                ++this.nsi;
                continue;
            }
            arrayList.add(this.nsh[n2]);
            if (!this.nsg.ahwh || !kps.adz(this.nsh[n2].SkillType, SFSkillConstants.wdl)) continue;
            n4 = dho.aaa(this.nsh[n2].SkillType, SFSkillConstants$RelationTypes.MAGIC_SCHOOL_SKILL);
            if (n4 <= 0) {
                nhv.aav(5, "SFSkillCreatorFO", "doFunction() MagicSchoolSkillType is invalid for skill '" + this.nsh[n2].getSkillName() + "'");
                continue;
            }
            if (this.npc.had().bzh(n4)) continue;
            object = new dni();
            ((dni)object).SkillType = n4;
            ((dni)object).SkillLevel = 1.0f;
            arrayList.add(object);
        }
        if (arrayList.isEmpty()) {
            this.fdb();
            return;
        }
        n3 = arrayList.size();
        for (n2 = 0; n2 < n3; ++n2) {
            this.nsh = arrayList.toArray(new dni[arrayList.size()]);
            this.aaa(10 + n2, this.nsh[n2].SkillType, this.nsg.SourceObjectGUID, this.nsh[n2].SkillLevel);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4610: {
                this.aaa((gqo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gqo gqo2) {
        if (gqo2.hqo() == -1) {
            nhv.aav(5, "SFSkillCreatorFO", "handleSkillCreateResponse() MessageTag is invalid.");
            return;
        }
        dhf dhf2 = gqo2.xnx;
        if (dhf2 == null) {
            nhv.aav(5, "SFSkillCreatorFO", "handleSkillCreateResponse() Skill received from resourcemanager is null.");
            int n = gqo2.hqo() - 10;
            nhv.aav(5, "SFSkillCreatorFO", "handleSkillCreateResponse() Skill '" + this.nsh[n].getSkillName() + "' could not be created.");
        } else if (this.npc.had().bzh(dhf2.aod())) {
            nhv.aav(5, "SFSkillCreatorFO", "handleSkillCreateResponse() TargetObject " + String.valueOf(this.npc.getGUID()) + " already contains skill '" + dhf2.ioq() + "'");
        } else {
            this.MessageDelegator.aaa(dhf2);
            this.npc.had().aaa(dhf2, false);
            this.npc.hae().abw(dhf2.getGUID(), dhf2.aod());
            this.npc.hbg().fem(dhf2.aod());
            int n = qsz.fbf(dhf2.aod());
            if (n != 0 && this.npc.bes() != null && this.npc.bes().vin() != null) {
                this.npc.bes().vin().fbu(n);
            }
            SFGUID sFGUID = net.acu(net.bpdb, this.npc.hbg().axt());
            this.aag(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_ADDED, new nmc(dhf2.getSkillName()));
        }
        ++this.nsi;
        if (this.nsi == this.nsh.length) {
            this.fdb();
        }
    }

    private void aag(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        assert (sFChatConstants$ChatNotificationType != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(int n, int n2, SFGUID sFGUID, float f) {
        assert (n2 > 0);
        assert (sFGUID != null);
        gqn gqn2 = (gqn)this.MessageDelegator.aap(4609, this.GUID, net.bpch);
        gqn2.nhn = n;
        gqn2.SkillType = n2;
        gqn2.aino = 1;
        gqn2.dpj = sFGUID;
        gqn2.SkillLevel = f;
        this.MessageDelegator.abd(gqn2);
    }
}

