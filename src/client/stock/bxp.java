// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bxp
extends bvy {
    private foc npb;
    private cux npc;

    public bxp() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.OPEN_PACKAGE;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        int n2;
        if (foo2 == null) {
            nhv.aav(5, "SFOpenPackageFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9252) {
            nhv.aav(5, "SFOpenPackageFO", "doFunction() invalid message received. " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.npb = (foc)foo2;
        if (this.npb.ahvt == null) {
            nhv.aav(5, "SFOpenPackageFO", "doFunction() PackageGUID is null.");
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        if (this.npb.ahvs <= 0) {
            nhv.aav(5, "SFOpenPackageFO", "doFunction() PackageResourceType is invalid.");
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        this.npc = (cux)this.MessageDelegator.aad(this.npb.TargetObjectGUID);
        if (this.npc == null) {
            nhv.aav(5, "SFOpenPackageFO", "doFunction() TargetObject " + String.valueOf(this.npb.TargetObjectGUID) + " was not found.");
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        cec cec2 = (cec)this.npc.hag().fgb();
        cdi cdi2 = cec2.ase(this.npb.ahvt);
        if (cdi2 == null) {
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        Map map2 = SFGamelogicInfo.sea();
        ddk ddk2 = (ddk)map2.get(cdi2.getResourceType());
        if (ddk2 == null) {
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        ddr[] ddrArray = dds.aaa(ddk2);
        if (ddrArray != null && ddrArray.length == 0) {
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        if (ddrArray == null) {
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        int[] nArray = new int[ddrArray.length];
        int[] nArray2 = new int[ddrArray.length];
        for (n2 = 0; n2 < ddrArray.length; ++n2) {
            nArray[n2] = ddrArray[n2].ResourceType;
            nArray2[n2] = ddrArray[n2].gjm;
        }
        n2 = cdi2.fnz() ? (int)(cec2.abk(this.npb.ahvt, 1) ? 1 : 0) : (int)(cec2.atc(this.npb.ahvt) ? 1 : 0);
        if (n2 == 0) {
            if (this.npb.lbw()) {
                this.aaa(this.npb, false);
            }
            this.fdb();
            return;
        }
        aiq aiq2 = this.npc.bes();
        if (aiq2 == null) {
            this.fdb();
            return;
        }
        this.aaa(ddrArray, aiq2);
        SFGUID sFGUID = aiq2.getGUID();
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, sFGUID);
        fww2.aikp = false;
        fww2.ResourceTypes = nArray;
        fww2.ahtg = nArray2;
        this.MessageDelegator.abd(fww2);
        if (this.npb.lbw()) {
            this.aaa(this.npb, true);
        }
        this.fdb();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length; ++i) {
            int n3 = nArray[i];
            int n4 = nArray2[i];
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n3).append(":").append(n4);
                continue;
            }
            stringBuilder.append(",").append(n3).append(":").append(n4);
        }
        SFVector3 sFVector3 = this.npc.gdz().gaw();
        String string = "INSERT INTO resource_package_log (`GameID`,`WorldID`,`CharacterID`,`Position`,`ResourceName`,`Items`) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.npb.SourceObjectGUID.getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(sFVector3.toString()) + "," + SFStatsDatabaseObject.aoj(cdi2.getResourceName()) + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(ddr[] ddrArray, aiq aiq2) {
        for (int i = 0; i < ddrArray.length; ++i) {
            String string;
            ddr ddr2 = ddrArray[i];
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(ddr2.tvw);
            if (sFChatConstants$ChatNotificationType == null) continue;
            if (ddr2.tvw.toLowerCase().contains("global")) {
                string = SFResourceConstants.brt(ddr2.ResourceType);
                if (string == null) continue;
                aiq2.aab(sFChatConstants$ChatNotificationType, new nly(aiq2.awb()), new nls(ddr2.gjm), new nmc(string));
                continue;
            }
            string = SFResourceConstants.brt(ddr2.ResourceType);
            if (string == null) continue;
            aiq2.aac(sFChatConstants$ChatNotificationType, new nls(ddr2.gjm), new nmc(string));
        }
    }
}

