// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFGamelogicInfo;

public class dkq
extends SFDurationSkillServer {
    nhw abk = new nhw("SFSchematicsSkill");
    float wxk;
    int wxi;

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        if (this.vul.xok == null) {
            this.ius();
            return;
        }
        if (this.vul.TargetObjectGUID == null) {
            this.ius();
            return;
        }
        cdx cdx2 = (cdx)this.rcs.isy().hag().fgb();
        if (this.abk.aae(cdx2, "doPerform() inventory is null")) {
            this.ius();
            return;
        }
        cdi cdi2 = cdx2.ase(this.vul.TargetObjectGUID);
        if (this.abk.aaa("doPerform() target item is NULL.", cdi2)) {
            this.adc("Cannot find target item!");
            this.ius();
            return;
        }
        cdi cdi3 = cdx2.ase(this.vul.xok);
        if (this.abk.aaa("doPerform() schematic item is null.", cdi3)) {
            this.ius();
            return;
        }
        assert (cdi3 != null);
        assert (cdi2 != null);
        int n = this.vul.xep;
        if (n <= 0) {
            this.adc("Schematic skill type is invalid!");
            this.ius();
            return;
        }
        this.wxk = cdi2.fns();
        int n2 = cdi2.getResourceType();
        this.wxi = -1;
        this.wxi = n == SFSkillConstants.wdu ? this.acn(cdi2) : dhc.aec(n, n2);
        if (cdi2.acx(1232) == null) {
            this.wxk = SFResourceConstants.brq(this.wxi) * cdi2.byd();
        }
        if (this.wxi <= 0) {
            this.adc("Target item is invalid!");
            this.ius();
            return;
        }
        if (!cdx2.abk(cdi3.getGUID(), 1)) {
            this.adc("Could not remove blank schematic!");
            this.ius();
            return;
        }
        if (!cdx2.abh(cdi2)) {
            this.adc("Could not remove target item");
            this.ius();
            return;
        }
        int n3 = 0;
        afm[] afmArray = null;
        String string = "r_Schematic " + SFGamelogicInfo.sbz().dww(n).replace("s_", "");
        n3 = SFResourceConstants.aql(string);
        if (n3 <= 0) {
            nhv.aav(5, "SFSchematicsSkill", "doPerform() new schematic resourceType is invalid");
            this.ius();
            return;
        }
        afu afu2 = new afu();
        afu2.setType(11280);
        afu2.aak(this.wxk);
        afx afx2 = new afx();
        afx2.setType(11296);
        afx2.aet(this.wxi);
        afu afu3 = new afu();
        afu3.setType(11312);
        afu3.aak(dhc.fdt(n2));
        afmArray = new afm[]{afu2, afx2, afu3};
        this.aad(n3, afmArray);
    }

    private void aad(int n, afm[] afmArray) {
        foj foj2 = (foj)this.MessageDelegator.aap(9257, this.GUID, this.MessageDelegator.getGUID());
        foj2.ahvp = 8;
        foj2.hig = this.ilv();
        foj2.SourceObjectGUID = this.rcs.isy().getGUID();
        foj2.TargetObjectGUID = this.rcs.isy().getGUID();
        foj2.ahwg = this.rcs.isy().hag().fgb().getGUID();
        foj2.ahwe = this.rcs.isy().getResourceType();
        foj2.afsi = this.rcs.isy().gdz().gav();
        foj2.ggx = n;
        foj2.ahwf = afmArray;
        this.MessageDelegator.abd(foj2);
    }

    private int acn(cdi cdi2) {
        agi agi2 = cdi2.adl(12544);
        if (agi2 == null) {
            this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("This item has never been dyed!"));
            return 0;
        }
        return dhc.aae(agi2);
    }

    private void adc(String string) {
        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(string));
    }
}

