// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bwn
extends bvy {
    private boolean nlk = false;
    private boolean cnjn = false;
    private foo nll = null;

    public bwn() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.GANK_CREATURE;
    }

    @Override
    public void aaa(int n, foo foo2) {
        this.nll = foo2;
        cux cux2 = this.fdn();
        this.aab(cux2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23312: {
                this.aaa((elz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(cux cux2) {
        Boolean bl = this.aac(cux2);
        if (bl == null) {
            SFGUID sFGUID = net.bmt(this.nll.hjk);
            SFGUID sFGUID2 = cux2.bes().getGUID();
            int n = cux2.bes().avu();
            this.MessageDelegator.abd(this.aae(sFGUID, sFGUID2, n));
            return;
        }
        this.nlk = bl;
        this.fdo();
    }

    private ely aae(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        ely ely2 = (ely)this.MessageDelegator.aap(23311, this.getGUID(), net.bpcj);
        ely2.afnx = sFGUID;
        ely2.afny = sFGUID2;
        ely2.ana = SFAlignmentInteractionType.GANK_SKILL_USE.ordinal();
        ely2.afnz = n;
        return ely2;
    }

    private Boolean aac(cux cux2) {
        if (cux2 == null) {
            return false;
        }
        cnw cnw2 = cux2.hfk().goy();
        if (cnw2.gnk() != 2) {
            return false;
        }
        if (cux2.gvx().acw(10928) && cux2.gvx().ada(10928)) {
            nhv.aav(2, "SFGankCreatureFO", "canGankObject() Object " + String.valueOf(this.nll.TargetObjectGUID) + " has newbie protection.");
            return false;
        }
        return null;
    }

    private cux fdn() {
        SFObject sFObject = this.MessageDelegator.aad(this.nll.TargetObjectGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFGankCreatureFO", "getVictimPlayerObjectServer() Could not find object " + String.valueOf(this.nll.TargetObjectGUID));
            return null;
        }
        if (!(sFObject instanceof cux)) {
            nhv.aav(5, "SFGankCreatureFO", "getVictimPlayerObjectServer() Object " + String.valueOf(this.nll.TargetObjectGUID) + " is not a playerobjectserver but: " + sFObject.getClass().getName());
            return null;
        }
        return (cux)sFObject;
    }

    private void aaa(elz elz2) {
        boolean bl = this.nlk = !elz2.afob;
        if (!this.nlk) {
            this.cnjn = this.abf(this.fdn());
        }
        this.fdo();
    }

    private boolean abf(cux cux2) {
        if (cux2 == null) {
            return false;
        }
        aiq aiq2 = cux2.bes();
        if (aiq2 == null || aiq2.vyk().way() == null) {
            return false;
        }
        if (!aiq2.isLawful() || aiq2.ayv()) {
            return false;
        }
        return SFDarkfallAlignmentRules.aac(this.nll.hjl, cux2.getResourceType());
    }

    private void fdo() {
        if (this.nlk) {
            esp esp2 = (esp)this.MessageDelegator.aap(12807, this.GUID, this.nll.TargetObjectGUID);
            esp2.afnb = 3;
            esp2.hdt = 3;
            esp2.hjk = this.nll.hjk;
            esp2.hjl = this.nll.hjl;
            this.MessageDelegator.abf(esp2);
        } else {
            nhv.acv("SFGankCreatureFO", "finish(): not ganking because not allowed");
            this.aaa(new nmc(this.cnjn ? "You cannot finish off a faction-mate on a contested glyph." : "You cannot gank this player because you are lawful."));
        }
        if (this.nll.lbw()) {
            this.aaa(this.nll, this.nlk);
        }
        this.fdb();
    }

    private void aaa(nlg ... nlgArray) {
        SFGUID sFGUID = net.bmt(this.nll.hjk);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }
}

