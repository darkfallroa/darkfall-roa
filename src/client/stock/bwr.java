// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bwr
extends bvy
implements cgj {
    private foi nlr = null;
    private String nls = null;
    private boolean nlt = false;
    private SFGUID nlu = null;

    public bwr() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.REVIVE_CREATURE;
    }

    @Override
    public void aaa(int n, foo foo2) {
        this.nlr = (foi)foo2;
        if (this.nlr.SkillLevel <= 0.0f) {
            nhv.aav(5, "SFReviveCreatureFO", "doFunction() SkillLevel is invalid.");
            if (this.nlr.lbw()) {
                this.aaa(this.nlr, false);
            }
            this.fdb();
            return;
        }
        if (SFDarkfallConfig.sah()) {
            if (!ddt.txa) {
                nhv.aav(5, "SFReviveCreatureFO", "doFunction() Admin commands are currently disabled in standalone.");
                if (this.nlr.lbw()) {
                    this.aaa(this.nlr, false);
                }
                this.fdb();
                return;
            }
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, this.GUID);
            gdz2.aai = "testcharacter";
            this.MessageDelegator.abd(gdz2);
            return;
        }
        this.fdt();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aad(this.fdq()) || !this.nlt) {
            return;
        }
        nhv.acv("SFReviveCreatureFO", "doTick() target object is no longer revivable after request was sent. Cancelling dialog.");
        this.fdr();
        this.ajr(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 18180: {
                this.aab((ffd)sFMessageBase);
                break;
            }
            case 23312: {
                this.aaa((elz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean aad(cux cux2) {
        if (cux2 == null) {
            return false;
        }
        cnw cnw2 = cux2.hfk().goy();
        if (cnw2.gnk() != 2) {
            nhv.acx("SFReviveCreatureFO", "canReviveObject() Object " + String.valueOf(this.nlr.TargetObjectGUID) + " is not in gankmode.");
            nhv.acx("SFReviveCreatureFO", "canReviveObject() " + String.valueOf(cnw2));
            return false;
        }
        return true;
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            nhv.acz("SFReviveCreatureFO", "handleConfirmationResponse() ConfirmationRespose is null.");
            return;
        }
        this.nlt = false;
        boolean bl = false;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getReviveButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                nhv.acz("SFReviveCreatureFO", "handleConfirmationResponse() Invalid button ordinal provided: " + n);
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    nhv.acv("SFReviveCreatureFO", "handleConfirmationResponse() Revival was accepted.");
                    this.fdu();
                    bl = true;
                    break;
                }
                case Decline: {
                    nhv.acv("SFReviveCreatureFO", "handleConfirmationResponse() Revival was declined.");
                    break;
                }
                default: {
                    nhv.acz("SFReviveCreatureFO", "handleConfirmationResponse() Invalid buttontype provided: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                    break;
                }
            }
        } else if (bpz2 instanceof bqb) {
            nhv.acz("SFReviveCreatureFO", "handleConfirmationResponse() Timer timed out");
        } else {
            nhv.acy("SFReviveCreatureFO", "handleConfirmationResponse() Invalid response received: " + String.valueOf(bpz2));
        }
        this.ajr(bl);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.aai == null) {
            nhv.acz("SFReviveCreatureFO", "handleObjectInfoNameLookupMessage() CharacterName is null.");
            this.ajr(false);
            return;
        }
        this.nls = gdz2.aai;
        cux cux2 = this.fdq();
        if (!this.aad(cux2)) {
            nhv.acy("SFReviveCreatureFO", "handleObjectInfoNameLookupMessage() Character no longer in revivable state.");
            this.ajr(false);
            return;
        }
        SFGUID sFGUID = net.bmt(this.nlr.hjk);
        SFGUID sFGUID2 = cux2.bes().getGUID();
        int n = cux2.bes().avu();
        this.MessageDelegator.abd(this.aae(sFGUID, sFGUID2, n));
    }

    private void ajr(boolean bl) {
        if (this.nlr.lbw()) {
            this.aaa(this.nlr, bl);
        }
        this.fdb();
    }

    private void aaa(elz elz2) {
        if (elz2.afob) {
            nhv.acv("SFGankCreatureFO", "finish(): not reviving because not allowed");
            this.aaa(new nmc("You cannot revive this player because you are lawful."));
            this.ajr(false);
            return;
        }
        this.fds();
    }

    private void aaa(nlg ... nlgArray) {
        SFGUID sFGUID = net.bmt(this.nlr.hjk);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private ely aae(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        ely ely2 = (ely)this.MessageDelegator.aap(23311, this.getGUID(), net.bpcj);
        ely2.afnx = sFGUID;
        ely2.afny = sFGUID2;
        ely2.ana = SFAlignmentInteractionType.REVIVE_SKILL_USE.ordinal();
        ely2.afnz = n;
        return ely2;
    }

    private cux fdq() {
        SFObject sFObject = this.MessageDelegator.aad(this.nlr.TargetObjectGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFReviveCreatureFO", "getTargetPlayerObjectServer() Could not find object " + String.valueOf(this.nlr.TargetObjectGUID));
            return null;
        }
        if (!(sFObject instanceof cux)) {
            nhv.aav(5, "SFReviveCreatureFO", "getTargetPlayerObjectServer() Object " + String.valueOf(this.nlr.TargetObjectGUID) + " is not a playerobjectserver but: " + sFObject.getClass().getName());
            return null;
        }
        return (cux)sFObject;
    }

    private void fdr() {
        ffb ffb2 = (ffb)this.MessageDelegator.aap(18182, this.GUID, this.nlu);
        nhv.acv("SFReviveCreatureFO", "sendConfirmationRemoveMessage() Sending message to " + String.valueOf(ffb2.ess()));
        this.MessageDelegator.abd(ffb2);
    }

    private void fds() {
        double d = this.MessageDelegator.fcs().TotalTime + 20.0;
        String string = "Do you accept revival by '" + this.nls + "'";
        String[] stringArray = SFConfirmationDialogConstants.mei;
        bpy bpy2 = new bpy(this.GUID, d, string, stringArray);
        bpy2.Title = "";
        int n = this.fdq().bes().asi().getNodeID();
        this.nlu = net.aal(net.nlu, n, this.GUID.getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, this.nlu);
        ffc2.ahcr = bpy2;
        nhv.acv("SFReviveCreatureFO", "sendConfirmationRequest() Sending message to " + String.valueOf(ffc2.ess()));
        this.MessageDelegator.abd(ffc2);
        this.nlt = true;
    }

    private void fdt() {
        SFGUID sFGUID = net.bmt(this.nlr.hjk);
        gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz2.dbz = sFGUID;
        this.MessageDelegator.abd(gdz2);
    }

    private void fdu() {
        esp esp2 = (esp)this.MessageDelegator.aap(12807, this.GUID, this.nlr.TargetObjectGUID);
        esp2.afnb = 3;
        esp2.hdt = 1;
        esp2.hjk = this.nlr.hjk;
        esp2.hjl = this.nlr.hjl;
        esp2.SkillLevel = this.nlr.SkillLevel;
        this.MessageDelegator.abf(esp2);
    }
}

