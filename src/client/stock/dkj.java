// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class dkj
extends SFDurationSkillServer {
    private int xiz = -1;

    private void iws() {
        if (this.xiz != -1) {
            return;
        }
        for (axn axn2 : this.vui) {
            if (!(axn2 instanceof ayp)) continue;
            this.xiz = ((ayp)axn2).byd();
        }
    }

    public final int iwt() {
        this.iws();
        int n = this.ioi().isy().gvx().adj(1296);
        return dkj.afa(n, this.xiz);
    }

    public static int afa(int n, int n2) {
        int n3 = n2 / 3;
        if (n >= 1000) {
            return 0;
        }
        if (n >= 750) {
            return n2 - n3 * 2;
        }
        if (n >= 200) {
            return n2 - n3;
        }
        return n2;
    }

    public static double caw(int n) {
        if (n >= 1000) {
            return 1800.0;
        }
        if (n >= 750) {
            return 3600.0;
        }
        if (n >= 200) {
            return 7200.0;
        }
        return 14400.0;
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        Object object;
        Object object2;
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME && this.rcs.isy() != null && this.rcs.isy().gdz() != null) {
            object2 = this.rcs.isy().gdz().gaw();
            Object object3 = object = object2 != null ? SFDarkfallConfig.ajj((SFVector3)object2) : null;
            if (object != null && SFDarkfallConstants.ayl((String)object)) {
                aiq aiq2 = this.rcs.isy().bes();
                if (aiq2 != null) {
                    aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_TELEPORTING);
                }
                this.ius();
                return;
            }
        }
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        if (!this.iwu()) {
            this.ius();
            return;
        }
        object2 = this.rcs.isy().bes();
        object = (cec)this.rcs.isy().hag().fgb();
        for (axn axn2 : this.vui) {
            cey cey2;
            Object object4;
            if (!(axn2 instanceof ayp)) continue;
            if (object2 != null) {
                if (((aiq)object2).aqf() == 1000) continue;
                int n = ((aiq)object2).ayy();
                if (n > 0) {
                    ((aiq)object2).agq(n - 1);
                    object4 = new nmc("" + ((aiq)object2).ayy());
                    ((aiq)object2).aac(SFChatConstants$ChatNotificationType.NOTIFICATION_FREE_CAPITAL_RECALL_REMAINING, new nlg[]{object4});
                    continue;
                }
            }
            if ((cey2 = ((ayp)axn2).cgi()).fqq().equals(((SFObject)object).getGUID())) {
                ((cec)object).aac(cey2);
            } else {
                object = (cec)((SFSessionObjectPlayer)this.rcs.isy().has()).bet().hag().fgb();
                ((cec)object).aac(cey2);
            }
            object4 = cey2.fqw();
            ngg[] nggArray = cey2.ftl();
            int n = ((cej[])object4).length;
            for (int i = 0; i < n; ++i) {
                ((cdb)object).fmj().aaa(object4[i].GUID, nggArray[i]);
            }
        }
        this.iuk();
    }

    private boolean iwu() {
        cux cux2;
        if (this.ioi() == null) {
            nhv.aav(5, "SFCapitalRecall", "checkPlayerState(): SkillManager is null for " + String.valueOf(this));
            return false;
        }
        if (this.ioi().isy() == null) {
            nhv.aav(5, "SFCapitalRecall", "checkPlayerState(): SkillOwner is null for " + String.valueOf(this));
            return false;
        }
        if (!(this.ioi().isy() instanceof cux)) {
            nhv.aav(5, "SFCapitalRecall", "checkPlayerState(): SkillOwner isn't a SFPlayerObjectServer for " + String.valueOf(this));
        }
        if ((cux2 = (cux)this.ioi().isy()).gdz() == null) {
            nhv.aav(5, "SFCapitalRecall", "checkPlayerState(): MeshObject is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.hag() == null) {
            nhv.aav(5, "SFCapitalRecall", "checkPlayerState(): InventoryManager is null for " + String.valueOf(cux2));
            return false;
        }
        if (cux2.hag().fgb() == null) {
            nhv.aav(5, "SFCapitalRecall", "checkPlayerState(): Inventory is null for " + String.valueOf(cux2));
            return false;
        }
        return true;
    }
}

