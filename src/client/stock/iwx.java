// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

class iwx {
    public final SFPoint asmr;
    public final kvo asms;
    public final kvo asmt;
    public final kvo asmu;
    final /* synthetic */ iwr asmv;

    public iwx(iwr iwr2, SFPoint sFPoint, kay kay2) {
        this.asmv = iwr2;
        this.asmr = sFPoint;
        this.asms = new kvo((kbr)iwr2.anzq, null, sFPoint, null, iwr2.anzq.annr.amuo);
        kay2.aal(this.asms);
        sFPoint = sFPoint.newAdded(this.asms.ovl()).newSubtracted(new SFSize(-5, 64));
        this.asmu = new kvo((kbr)iwr2.anzq, null, sFPoint, null, iwr2.anzq.annr.amuq);
        this.asmt = new kvo((kbr)iwr2.anzq, null, sFPoint, new SFSize(64, 64), nkh.btxu);
    }

    public final SFPoint nok() {
        return new SFRectangle(this.asmr, this.asms.ovl()).getCenterPoint();
    }

    public final void nol() {
        this.asms.ous();
    }

    public final boolean aab(hsc hsc2, boolean bl) {
        List list;
        hsf hsf2 = this.asmv.anzq.mfz().aofz.aag(hsa.aoei);
        if (hsf2 == null) {
            if (!bl) {
                this.asmv.ndf().aaa(new nlg[]{new nly("You need the research skill!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            }
            return false;
        }
        if (rnn.fdv(hsc2.aobs.Type)) {
            afx afx2 = hsc2.adi(10384);
            afx afx3 = hsc2.adi(11296);
            if (afx2 == null || afx3 == null || hsc2.adb(11280) == null) {
                return false;
            }
            return this.aaq(afx2.aop(), afx3.aop(), bl);
        }
        String string = SFResourceConstants.brt(hsc2.aobs.Type);
        if (ddt.txy && hsc2.acz(12592) == null) {
            if (!bl) {
                this.asmv.ndf().aaa(new nlg[]{new nly(string)}, SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_CRAFTED);
            }
            return false;
        }
        List list2 = list = hsc2.fnz() ? new ArrayList() : iwr.ace(hsc2);
        if (list.isEmpty()) {
            if (!bl) {
                this.asmv.ndf().aaa(new nlg[]{new nly(string)}, SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_AVAILABLE);
            }
            return false;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            if (!this.aaq(n, iwr.aag(hsc2, n), true)) continue;
            return true;
        }
        if (!bl) {
            this.aaq((Integer)list.get(0), iwr.aag(hsc2, (Integer)list.get(0)), false);
        }
        return false;
    }

    public final boolean aaq(int n, int n2, boolean bl) {
        int n3;
        hsf hsf2 = this.asmv.ndf().aofz.aag(hsa.cxo(n));
        String string = SFSkillConstants.bwo(n);
        if (hsf2 == null) {
            if (!bl) {
                this.asmv.ndf().aaa(new nlg[]{new nly("You do not have " + string)}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            }
            return false;
        }
        if (hsf2.mkr() >= 100.0f) {
            n3 = dhc.bwg(hsf2.aobs.Type);
            hsf2 = this.asmv.ndf().aofz.aag(hsa.cxo(n3));
            if (hsf2 == null) {
                if (!bl) {
                    this.asmv.ndf().aaa(new nlg[]{new nly("Skill " + string + " is 100. Learn " + SFSkillConstants.bwo(n3) + " to continue training!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                }
                return false;
            }
            if (hsf2.mkr() >= 100.0f) {
                if (!bl) {
                    this.asmv.ndf().aaa(new nlg[]{new nly(SFSkillConstants.bwo(hsf2.aobs.Type) + " is already level 100!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                }
                return false;
            }
        }
        if (n2 < (n3 = SFSkillConstants.aad(hsf2.mkr(), SFSkillConstants.bwo(hsf2.aobs.Type).toLowerCase().contains("mastery")))) {
            if (!bl) {
                this.asmv.ndf().aaa(new nlg[]{new nly("Item tier " + n2 + " is too low for your current skill tier " + n3)}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            }
            return false;
        }
        int n4 = 0;
        for (dhn dhn2 : this.asmv.asmh) {
            String string2;
            int n5;
            if (dhn2.aod() != hsf2.aobs.Type || n4 >= (n5 = SFSkillConstants.aad(dhn2.wxo, (string2 = SFSkillConstants.bwo(hsf2.aobs.Type)).toLowerCase().contains("mastery")))) continue;
            n4 = n5;
        }
        if (n2 < n4) {
            if (!bl) {
                this.asmv.ndf().aaa(new nlg[]{new nly("Item tier " + n2 + " will be too low after your current queue is finished.")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            }
            return false;
        }
        return true;
    }
}

