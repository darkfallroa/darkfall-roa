// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ncf {
    private dep ewf = null;
    private dhj bena = null;
    private dhj bemw = null;
    private des bhrv = new des();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private SFListItemTree kps = SFGamelogicInfo.sbz();
    private boolean bomh = false;
    private StringBuilder bomi = new StringBuilder();

    public ncf(boolean bl) {
        this.bomh = bl;
        if (SFDarkfallConfig.sah()) {
            ngb ngb2 = ngb.sbn();
            nhv.aav(5, "SFXMLVerifier", "SFXMLVerifier() WTF are we changing the NodeID for? OldNodeID=" + ngb2.sbr() + " New will be 3.");
            ngb2.dwz(3);
        }
        this.ewf = new dep(true);
        this.bena = new dhj(false);
        this.bemw = new dhj(true);
    }

    public boolean abj(String string, int n) {
        this.aah(5, "SFXMLVerifier", "changeResourceContent() Only used for testing.");
        assert (false);
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "changeResourceContent() DirectoryPath is invalid.");
            return false;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "changeResourceContent() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.aah(2, "SFXMLVerifier", "changeResourceContent() Starting changing content..");
        lxy lxy2 = new lxy();
        lqo[] lqoArray = lqo2.aaa(new mwv(true));
        String string2 = null;
        boolean bl = true;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName().substring(0, lqoArray[i].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "changeResourceContent() FileName is invalid.");
                bl = false;
                continue;
            }
            int n2 = this.ResourceTree.arm(string2);
            if (n2 <= 0) {
                this.aah(5, "SFXMLVerifier", "changeResourceContent() ResourceName '" + string2 + "' is invalid.");
                bl = false;
                continue;
            }
            if (!this.ResourceTree.adz(n2, n)) continue;
            SFPhysicalObject sFPhysicalObject = this.ewf.aas(n2, false);
            if (sFPhysicalObject == null) {
                this.aah(5, "SFXMLVerifier", "changeResourceContent() Resource '" + this.ResourceTree.dww(n2) + "' could not be created.");
                continue;
            }
            this.aah(0, "SFXMLVerifier", "changeResourceContent() Created resource '" + sFPhysicalObject.gwa() + "'");
            dex dex2 = (dex)SFGamelogicInfo.scr().get(sFPhysicalObject.gwa());
            if (dex2 == null) {
                this.aah(5, "SFXMLVerifier", "changeResourceContent() Could not find weaponuseinfo for '" + sFPhysicalObject.gwa() + "'");
                continue;
            }
            float f = dex2.ikd;
            float f2 = (f - 0.8f) / 1.1f;
            dex2.ikd = this.axq(f2);
            float f3 = dex2.vkq;
            float f4 = (f3 - 90.0f) / 90.0f;
            dex2.vkq = this.axq(f4);
            this.aah(0, "SFXMLVerifier", "verifyResourceFiles() ......................");
        }
        lzi lzi2 = new lzi();
        lzi2.aaa(SFGamelogicInfo.scr(), 1.0f);
        this.aah(2, "SFXMLVerifier", "verifyResourceFiles() Finished verifying files.");
        return bl;
    }

    public void ryc() {
        this.aah(0, "Modules::Application", "Instance ID");
        String string = SFDarkfallConfig.bprh;
        String string2 = string + SFDarkfallConfig.bptx;
        this.abb(string2, true);
        this.aah(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + SFDarkfallConfig.bpuv;
        this.abb(string2, false);
        this.aah(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/client/resource/";
        this.aba(string2, true);
        this.aah(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/server/resource/";
        this.aba(string2, false);
        this.aah(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/server/resourcecontainers/chest inventory/";
        this.bqd(string2);
        this.aah(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/server/resourcecontainers/monster inventory/";
        this.bqe(string2);
        this.aah(2, "SFXMLVerifier", "findSuperfluousFiles() Finished checking files.");
    }

    public String ezv() {
        String string = this.bomi.toString();
        this.bomi.delete(0, this.bomi.length());
        return string;
    }

    public boolean acu(String string, String string2) {
        this.aah(3, "SFXMLVerifier", "verifyBackupResource() FileName='" + string2 + "'");
        this.aah(0, "Modules::Application", "Instance ID");
        if (string2 == null || string2.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifyResource() ResourceName is invalid.");
            return false;
        }
        SFPhysicalObject sFPhysicalObject = this.ewf.aaz(string, string2);
        if (sFPhysicalObject != null) {
            this.aah(2, "SFXMLVerifier", "verifyResource() Resource '" + sFPhysicalObject.gwa() + "' was successfully created.");
            return true;
        }
        this.aah(5, "SFXMLVerifier", "verifyResource() Resource '" + string2 + "' in directory '" + string + "' could not be created.");
        return false;
    }

    public boolean bpz(String string) {
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() DirectoryPath is invalid.");
            return false;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.aah(2, "SFXMLVerifier", "verifyMonsterInventoryFiles() Starting verifying files..");
        this.ryf();
        lxg lxg2 = new lxg();
        lqo[] lqoArray = lqo2.aaa(new mwj());
        boolean bl = true;
        for (int i = 0; i < lqoArray.length; ++i) {
            String string2 = lqoArray[i].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() FileName is invalid.");
                bl = false;
                continue;
            }
            try {
                deb deb2 = lxg2.bjs(string2);
                if (deb2.uat != null) {
                    this.aah(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() Verifying loot items in monsterinventory '" + string2 + "'");
                    if (!this.aff(deb2.uat)) {
                        this.aah(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() One or more loot items could not be created.");
                        bl = false;
                    }
                }
                if (deb2.uaw != null) {
                    this.aah(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() Verifying player loot items in monsterinventory '" + string2 + "'");
                    if (!this.aff(deb2.uaw)) {
                        this.aah(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() One or more 'player' loot items could not be created.");
                        bl = false;
                    }
                }
                this.aah(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() Verifying skinning items in monsterinventory '" + string2 + "'");
                if (!this.aff(deb2.uau)) {
                    this.aah(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() One or more skinning items could not be created.");
                    bl = false;
                }
            }
            catch (acf acf2) {
                this.aac("SFXMLVerifier", acf2);
                bl = false;
            }
            this.aah(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() ......................");
        }
        this.aah(2, "SFXMLVerifier", "verifyMonsterInventoryFiles() Finished verifying files.");
        return bl;
    }

    public boolean ryd() {
        this.aah(0, "Modules::Application", "Instance ID");
        this.aah(2, "SFXMLVerifier", "verifyObjectStateManagerFiles() Starting verifying client files..");
        String string = "xml-files/client/resource/";
        boolean bl = this.bqg(string);
        this.aah(2, "SFXMLVerifier", "verifyObjectStateManagerFiles() Starting verifying server files..");
        String string2 = "xml-files/server/resource/";
        boolean bl2 = this.bqg(string2);
        this.aah(2, "SFXMLVerifier", "verifyObjectStateManagerFiles() Finished verifying files.");
        return bl && bl2;
    }

    public boolean rye() {
        this.aah(0, "Modules::Application", "Instance ID");
        this.aah(2, "SFXMLVerifier", "verifyPaperdollItemFiles() Starting verifying files..");
        int n = SFResourceConstants.uew;
        Map map2 = SFGamelogicInfo.dxa(n);
        if (map2 == null) {
            this.aah(5, "SFXMLVerifier", "verifyPaperdollItemFiles() Could not find paperdollitemmap for '" + this.ResourceTree.dww(n) + "'");
            return false;
        }
        Map[] mapArray = SFGamelogicInfo.sct();
        int n2 = SFResourceConstants.bsi(n);
        if (n2 < 0 || n2 >= mapArray.length) {
            return false;
        }
        boolean bl = true;
        int n3 = mapArray.length;
        for (int i = 0; i < n3; ++i) {
            if (i > 11 || n2 == i) continue;
            int n4 = SFResourceConstants.bsj(i);
            this.aah(0, "SFXMLVerifier", "verifyPaperdollItemFiles() ......................");
            this.aah(2, "SFXMLVerifier", "verifyPaperdollItemFiles() Verifying paperdollitemmap for '" + this.ResourceTree.dww(n4) + "'");
            this.aah(0, "SFXMLVerifier", "verifyPaperdollItemFiles() ......................");
            if (this.aae(map2, mapArray[i])) continue;
            bl = false;
        }
        this.aah(2, "SFXMLVerifier", "verifyPaperdollItemFiles() Finished verifying files.");
        return bl;
    }

    public boolean bqa(String string) {
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifyResource() ResourceName is invalid.");
            return false;
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            this.aah(5, "SFXMLVerifier", "verifyResource() ResourceName '" + string + "' is invalid.");
            return false;
        }
        this.ryf();
        return this.dvw(n);
    }

    public boolean abk(String string, int n) {
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifyResourceFiles() DirectoryPath is invalid.");
            return false;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "verifyResourceFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.aah(2, "SFXMLVerifier", "verifyResourceFiles() Starting verifying files..");
        this.ryf();
        lqo[] lqoArray = lqo2.aaa(new mwv(true));
        String string2 = null;
        boolean bl = true;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName().substring(0, lqoArray[i].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "verifyResourceFiles() FileName is invalid.");
                bl = false;
                continue;
            }
            int n2 = this.ResourceTree.arm(string2);
            if (n2 <= 0) {
                this.aah(5, "SFXMLVerifier", "verifyResourceFiles() ResourceName '" + string2 + "' is invalid.");
                continue;
            }
            if (!this.ResourceTree.adz(n2, n)) continue;
            if (!this.dvw(n2)) {
                bl = false;
            }
            this.aah(0, "SFXMLVerifier", "verifyResourceFiles() ......................");
        }
        this.aah(2, "SFXMLVerifier", "verifyResourceFiles() Finished verifying files.");
        return bl;
    }

    public boolean bqb(String string) {
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifySkill() SkillName is invalid.");
            return false;
        }
        int n = SFGamelogicInfo.sbz().arm(string);
        if (n <= 0) {
            this.aah(5, "SFXMLVerifier", "verifySkill() SkillName '" + string + "' is invalid.");
            return false;
        }
        return this.dvx(n);
    }

    public boolean abl(String string, int n) {
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifySkillFiles() DirectoryPath is invalid.");
            return false;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "verifySkillFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.aah(2, "SFXMLVerifier", "verifySkillFiles() Starting verifying files..");
        lqo[] lqoArray = lqo2.aaa(new mwv(false));
        String string2 = null;
        boolean bl = true;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName().substring(0, lqoArray[i].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "verifySkillFiles() FileName is invalid.");
                bl = false;
                continue;
            }
            int n2 = this.kps.arm(string2);
            if (n2 <= 0) {
                this.aah(5, "SFXMLVerifier", "verifySkillFiles() SkillName '" + string2 + "' is invalid.");
                bl = false;
                continue;
            }
            if (!this.kps.adz(n2, n)) {
                this.aah(0, "SFXMLVerifier", "verifySkillFiles() Skipping skill '" + string2 + "'");
                continue;
            }
            if (!this.dvx(n2)) {
                bl = false;
            }
            this.aah(0, "SFXMLVerifier", "verifySkillFiles() ......................");
        }
        this.aah(2, "SFXMLVerifier", "verifySkillFiles() Finished verifying files.");
        return bl;
    }

    public boolean bqc(String string) {
        this.aah(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() DirectoryPath is invalid.");
            return false;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.aah(2, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Starting verifying files..");
        lxd lxd2 = new lxd();
        ceg ceg2 = null;
        lqo[] lqoArray = lqo2.aaa(new mww());
        String string2 = null;
        boolean bl = true;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() FileName is invalid.");
                bl = false;
                continue;
            }
            try {
                ceg2 = lxd2.aae(new lqo(lqoArray[i].getAbsolutePath()), true);
                this.aah(0, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Inventory '" + string2 + "' contains " + ceg2.fmi().fqt().size() + " items.");
                for (cem cem2 : ceg2.fmi().fqr().values()) {
                    if (cem2.frw() instanceof cen) {
                        cen cen2 = (cen)cem2.frw();
                        njb njb2 = (njb)this.ResourceTree.dxj(cen2.getResourceType());
                        if (!this.bhrv.aac(njb2)) {
                            this.aah(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Resource '" + njb2.getName() + "' can't be created.");
                            continue;
                        }
                        if (this.dvw(cen2.getResourceType())) continue;
                        bl = false;
                        continue;
                    }
                    this.aah(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Unhandled itembase found: " + String.valueOf(cem2.frw()));
                }
            }
            catch (acf acf2) {
                this.aah(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Inventory '" + string2 + "' could not be parsed.");
                this.aac("SFXMLVerifier", acf2);
                bl = false;
            }
            this.aah(0, "SFXMLVerifier", "verifyVendorLootInventoryFiles() ......................");
        }
        this.aah(2, "SFXMLVerifier", "verifyVendorLootInventoryFiles() Finished verifying files.");
        return bl;
    }

    private void ryf() {
        SFGamelogicInfo.sdk().clear();
    }

    private boolean aaa(SFMeshItem sFMeshItem, SFMeshItem sFMeshItem2) {
        assert (sFMeshItem != null);
        assert (sFMeshItem2 != null);
        switch (sFMeshItem.grk()) {
            case ATTACHED_MESHITEM: {
                cox cox2 = (cox)sFMeshItem;
                if (sFMeshItem2.grk() != SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM) {
                    this.aah(5, "SFXMLVerifier", "compareMeshItems() Item is not ATTACHED_MESHITEM but " + String.valueOf((Object)sFMeshItem2.grk()));
                    return false;
                }
                cox cox3 = (cox)sFMeshItem2;
                if (cox2.gqm() != cox3.gqm()) {
                    this.aah(5, "SFXMLVerifier", "compareMeshItems() AnswerAMI.PriorityLevel=" + String.valueOf((Object)cox2.gqm()));
                    this.aah(5, "SFXMLVerifier", "compareMeshItems() AMI.PriorityLevel=" + String.valueOf((Object)cox3.gqm()));
                    return false;
                }
                if (cox2.getAttachPointName().equals(cox3.getAttachPointName())) break;
                this.aah(5, "SFXMLVerifier", "compareMeshItems() AnswerAMI.AttachPointName='" + cox2.getAttachPointName() + "'");
                this.aah(5, "SFXMLVerifier", "compareMeshItems() AMI.AttachPointName='" + cox3.getAttachPointName() + "'");
                return false;
            }
            case DUMMY_MESHITEM: {
                cpd cpd2 = (cpd)sFMeshItem;
                if (sFMeshItem2.grk() != SFMeshItem$MeshItemTypes.DUMMY_MESHITEM) {
                    this.aah(5, "SFXMLVerifier", "compareMeshItems() Item is not DUMMY_MESHITEM but " + String.valueOf((Object)sFMeshItem2.grk()));
                    return false;
                }
                cpd cpd3 = (cpd)sFMeshItem2;
                if (cpd2.gqw() == cpd3.gqw()) break;
                this.aah(5, "SFXMLVerifier", "compareMeshItems() AnswerDMI.PriorityLevel=" + String.valueOf((Object)cpd2.gqw()));
                this.aah(5, "SFXMLVerifier", "compareMeshItems() DMI.PriorityLevel=" + String.valueOf((Object)cpd3.gqw()));
                return false;
            }
            case SUBSET_MESHITEM: {
                cqb cqb2 = (cqb)sFMeshItem;
                if (sFMeshItem2.grk() != SFMeshItem$MeshItemTypes.SUBSET_MESHITEM) {
                    this.aah(5, "SFXMLVerifier", "compareMeshItems() Item is not SUBSET_MESHITEM but " + String.valueOf((Object)sFMeshItem2.grk()));
                    return false;
                }
                cqb cqb3 = (cqb)sFMeshItem2;
                if (cqb2.gub() == cqb3.gub()) break;
                this.aah(5, "SFXMLVerifier", "compareMeshItems() AnswerSMI.PriorityLevel=" + String.valueOf((Object)cqb2.gub()));
                this.aah(5, "SFXMLVerifier", "compareMeshItems() SMI.PriorityLevel=" + String.valueOf((Object)cqb3.gub()));
                return false;
            }
            default: {
                this.aah(5, "SFXMLVerifier", "compareMeshItems() Invalid meshtype provided: " + String.valueOf((Object)sFMeshItem.grk()));
                return false;
            }
        }
        return true;
    }

    private boolean aae(Map map2, Map map3) {
        boolean bl = true;
        for (cpo cpo2 : map2.values()) {
            this.aah(0, "SFXMLVerifier", "comparePaperdollItemMaps() Checking paperdollitem for '" + cpo2.gsl() + "'");
            cpp cpp2 = new cpp(cpo2.getResourceType());
            cpo cpo3 = (cpo)map3.get(cpp2);
            if (cpo3 == null) {
                this.aah(3, "SFXMLVerifier", "comparePaperdollItemMaps() Could not find item for '" + cpp2.getResourceName() + "'");
                bl = false;
                continue;
            }
            if (cpo2.gsg().length != cpo3.gsg().length) {
                this.aah(5, "SFXMLVerifier", "comparePaperdollItemMaps() AnswerItem.MeshItems.length=" + cpo2.gsg().length);
                this.aah(5, "SFXMLVerifier", "comparePaperdollItemMaps() Item.MeshItems.length=" + cpo3.gsg().length);
                bl = false;
                continue;
            }
            SFMeshItem[] sFMeshItemArray = cpo2.gsg();
            SFMeshItem[] sFMeshItemArray2 = cpo3.gsg();
            boolean bl2 = true;
            int n = sFMeshItemArray.length;
            for (int i = 0; i < n; ++i) {
                if (this.aaa(sFMeshItemArray[i], sFMeshItemArray2[i])) continue;
                this.aah(5, "SFXMLVerifier", "comparePaperdollItemMaps() MeshItem " + i + " is different.");
                bl2 = false;
            }
            if (bl2) continue;
            this.aah(5, "SFXMLVerifier", "comparePaperdollItemMaps() PaperdollItem for '" + cpp2.getResourceName() + "' is different.");
            bl = false;
        }
        return false;
    }

    private void bqd(String string) {
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() DirectoryPath is invalid.");
            return;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        this.aah(2, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() Checking chest inventory files..");
        lqo[] lqoArray = lqo2.aaa(new mwj());
        String string2 = null;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() FileName is invalid.");
                continue;
            }
            int n = SFResourceConstants.apy(string2);
            if (n > 0) continue;
            this.aah(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() File '" + string2 + "' has invalid name.");
        }
    }

    private void bqe(String string) {
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() DirectoryPath is invalid.");
            return;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        this.aah(2, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() Checking monster inventory files..");
        lqo[] lqoArray = lqo2.aaa(new mwj());
        String string2 = null;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() FileName is invalid.");
                continue;
            }
            int n = SFResourceConstants.aqb(string2);
            if (n > 0) continue;
            this.aah(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() File '" + string2 + "' has invalid name.");
        }
    }

    private void aba(String string, boolean bl) {
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousResourceFiles() DirectoryPath is invalid.");
            return;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousResourceFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        if (bl) {
            this.aah(2, "SFXMLVerifier", "findSuperfluousResourceFiles() Checking client files..");
        } else {
            this.aah(2, "SFXMLVerifier", "findSuperfluousResourceFiles() Checking server files..");
        }
        lqo[] lqoArray = lqo2.aaa(new mwv(true));
        String string2 = null;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName().substring(0, lqoArray[i].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "findSuperfluousResourceFiles() FileName is invalid.");
                continue;
            }
            int n = this.ResourceTree.arm(string2);
            if (n > 0) continue;
            this.aah(5, "SFXMLVerifier", "findSuperfluousResourceFiles() ResourceName '" + string2 + "' is invalid.");
        }
    }

    private void abb(String string, boolean bl) {
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousSkillFiles() DirectoryPath is invalid.");
            return;
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "findSuperfluousSkillFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        if (bl) {
            this.aah(2, "SFXMLVerifier", "findSuperfluousSkillFiles() Checking client files..");
        } else {
            this.aah(2, "SFXMLVerifier", "findSuperfluousSkillFiles() Checking server files..");
        }
        lqo[] lqoArray = lqo2.aaa(new mwv(false));
        String string2 = null;
        for (int i = 0; i < lqoArray.length; ++i) {
            string2 = lqoArray[i].getName().substring(0, lqoArray[i].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "findSuperfluousSkillFiles() FileName is invalid.");
                continue;
            }
            int n = this.kps.arm(string2);
            if (n > 0) continue;
            this.aah(5, "SFXMLVerifier", "findSuperfluousSkillFiles() SkillName '" + string2 + "' is invalid.");
        }
    }

    private Set bqf(String string) {
        if (string == null || string.trim().equals("")) {
            this.aah(5, "SFXMLVerifier", "getAllSkillsInResource() ResourceName is invalid.");
            return null;
        }
        String string2 = "xml-files/server/resource/" + string + ".xml";
        this.aah(0, "SFXMLVerifier", "getAllSkillsInResource() FilePath='" + string2 + "'");
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, lyt.biqa);
            NodeList nodeList = document.getElementsByTagName("SFSkill");
            if (nodeList.getLength() == 0) {
                return null;
            }
            Set set2 = ner.rzl();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                Node node = lrq.aad("SFSkillName", nodeList.item(i));
                String string3 = lrq.aay(node);
                if (string3 == null || string3.trim().equals("")) {
                    this.aah(5, "SFXMLVerifier", "getAllSkillsInResource() SkillName is invalid for skill " + i);
                    continue;
                }
                int n2 = this.kps.arm(string3);
                if (n2 <= 0) {
                    this.aah(5, "SFXMLVerifier", "getAllSkillsInResource() SkillName '" + string3 + "' is invalid for skill " + i);
                    continue;
                }
                set2.add(n2);
            }
            return set2;
        }
        catch (acf acf2) {
            this.aac("SFXMLVerifier", acf2);
            return null;
        }
    }

    private void aah(int n, String string, String string2) {
        if (this.bomh) {
            this.bomi.append("(");
            this.bomi.append(nhv.btjb[n]);
            this.bomi.append(") ");
            this.bomi.append(string);
            this.bomi.append(": ");
            this.bomi.append(string2);
            this.bomi.append("\n");
        }
        nhv.aav(n, string, string2);
    }

    private void aac(String string, Throwable throwable) {
        if (this.bomh) {
            this.bomi.append("(");
            this.bomi.append(nhv.btjb[5]);
            this.bomi.append(") ");
            this.bomi.append(string);
            this.bomi.append(": ");
            this.bomi.append(nhv.aae(string, throwable));
            this.bomi.append("\n");
        }
        nhv.aad(string, throwable);
    }

    private void aad(SFPhysicalObject sFPhysicalObject, int n) {
        sFPhysicalObject.gvx().aac(SFAttributeTypes.aan(n, 2), 1.0f);
        sFPhysicalObject.gvx().aac(SFAttributeTypes.aan(n, 4), 1.0f);
        sFPhysicalObject.gvx().aac(SFAttributeTypes.aan(n, 1), 0.0f);
    }

    private float axq(float f) {
        return (float)Math.round(f * 100.0f) / 100.0f;
    }

    private boolean aaa(SFPhysicalObject sFPhysicalObject, int n, float f, float f2) {
        afu afu2 = sFPhysicalObject.gvx().adb(n);
        if (afu2 == null) {
            return true;
        }
        if (afu2.aom() > f) {
            nhv.aav(5, "SFXMLVerifier", "validateAttribute() Value > MaxValue for attribute '" + afu2.anh() + "'");
            return false;
        }
        if (afu2.aom() < f2) {
            nhv.aav(5, "SFXMLVerifier", "validateAttribute() Value < MinValue for attribute '" + afu2.anh() + "'");
            return false;
        }
        return true;
    }

    private boolean aaz(SFPhysicalObject sFPhysicalObject) {
        int n;
        assert (sFPhysicalObject != null);
        int n2 = dho.bza(sFPhysicalObject.getResourceType());
        if (n2 <= 0) {
            this.aah(5, "SFXMLVerifier", "validateWeapon() WeaponSkillType is invalid for resource '" + sFPhysicalObject.gwa() + "'");
            return false;
        }
        boolean bl = true;
        if (!this.aaa(sFPhysicalObject, 624, 1.0f, 0.0f)) {
            bl = false;
        }
        if (!this.aaa(sFPhysicalObject, 656, 1.0f, 0.0f)) {
            bl = false;
        }
        if (!this.aaa(sFPhysicalObject, 688, 1.0f, 0.0f)) {
            bl = false;
        }
        if (this.ResourceTree.adz(n = sFPhysicalObject.getResourceType(), SFResourceConstants.uge)) {
            if (!this.aaa(sFPhysicalObject, 640, 1.0f, 0.0f)) {
                bl = false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ugr)) {
            if (!this.aaa(sFPhysicalObject, 640, 1.0f, 0.0f)) {
                bl = false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ugo)) {
            if (!this.aaa(sFPhysicalObject, 640, 1.0f, 0.0f)) {
                bl = false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ugq)) {
            if (!this.aaa(sFPhysicalObject, 640, 1.0f, 0.0f)) {
                bl = false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ugn)) {
            if (!this.aaa(sFPhysicalObject, 640, 1.0f, 0.0f)) {
                bl = false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ugp)) {
            if (!this.aaa(sFPhysicalObject, 640, 1.0f, 0.0f)) {
                bl = false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ugj) && !this.aaa(sFPhysicalObject, 640, 25.0f, 0.0f)) {
            bl = false;
        }
        if (!bl) {
            return false;
        }
        if (!SFResourceConstants.brl(n)) {
            return true;
        }
        dex dex2 = (dex)SFGamelogicInfo.scr().get(sFPhysicalObject.gwa());
        if (dex2 == null) {
            this.aah(5, "SFXMLVerifier", "validateWeapon() Could not find weaponpropertyinfo for '" + sFPhysicalObject.gwa() + "'");
            return false;
        }
        if (dex2.vkr < 0.0f || dex2.vkr > 80.0f) {
            this.aah(5, "SFXMLVerifier", "validateWeapon() WeaponRank is invalid for '" + sFPhysicalObject.gwa() + "'");
            return false;
        }
        if (this.ResourceTree.adz(dex2.vkp, SFResourceConstants.ugo) || this.ResourceTree.adz(dex2.vkp, SFResourceConstants.ugq)) {
            if (dex2.vkq <= 0.0f) {
                this.aah(5, "SFXMLVerifier", "validateWeapon() WeaponAngle is invalid for '" + sFPhysicalObject.gwa() + "'");
                return false;
            }
            if (dex2.ikd <= 0.0f) {
                this.aah(5, "SFXMLVerifier", "validateWeapon() WeaponReach is invalid for '" + sFPhysicalObject.gwa() + "'");
                return false;
            }
        }
        return true;
    }

    private boolean aab(dea dea2) {
        int n;
        assert (dea2 != null);
        njb njb2 = (njb)this.ResourceTree.dxj(dea2.ResourceType);
        if (!this.bhrv.aac(njb2)) {
            this.aah(5, "SFXMLVerifier", "verifyLootableItemInfo() Resource '" + njb2.getName() + "' can't be created.");
            return false;
        }
        if (!this.dvw(dea2.ResourceType)) {
            return false;
        }
        boolean bl = true;
        if (dea2.uap != null) {
            ddq[] ddqArray = dea2.uap;
            n = ddqArray.length;
            for (int i = 0; i < n; ++i) {
                SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)ddqArray[i].ifn();
                if (sFRecipeEnchantment == null) {
                    this.aah(5, "SFXMLVerifier", "verifyLootableItemInfo() EnchantmentAttributeInfo " + i + " is invalid for '" + dea2.getResourceName() + "'");
                    this.aah(5, "SFXMLVerifier", "verifyLootableItemInfo() Could not find recipe to create attribute '" + ddqArray[i].getAttributeName() + "'");
                    bl = false;
                    continue;
                }
                SFResourceGroup sFResourceGroup = dho.arc(sFRecipeEnchantment.ResourceGroupName);
                if (sFResourceGroup == null) {
                    this.aah(5, "SFXMLVerifier", "verifyLootableItemInfo() ResourceGroupName '" + sFRecipeEnchantment.ResourceGroupName + "' is invalid.");
                    bl = false;
                    continue;
                }
                if (sFResourceGroup.containsResource(njb2.getType())) continue;
                this.aah(5, "SFXMLVerifier", "verifyLootableItemInfo() Resource '" + njb2.getName() + "' is not part of resourcegroup '" + sFResourceGroup.Name + "'");
                bl = false;
            }
        }
        boolean bl2 = true;
        if (dea2.uaq != null) {
            dea[] deaArray = dea2.uaq;
            int n2 = deaArray.length;
            for (n = 0; n < n2; ++n) {
                njb2 = (njb)this.ResourceTree.dxj(deaArray[n].ResourceType);
                if (!this.bhrv.aac(njb2)) {
                    this.aah(5, "SFXMLVerifier", "verifyLootableItemInfo() Conditional resource '" + njb2.getName() + "' can't be created.");
                    bl2 = false;
                    continue;
                }
                if (this.dvw(deaArray[0].ResourceType)) continue;
                bl2 = false;
            }
        }
        return bl && bl2;
    }

    private boolean aff(List list) {
        assert (list != null);
        assert (!list.isEmpty());
        this.aah(0, "SFXMLVerifier", "verifyLootableItemInfos() Verifying list containing " + list.size() + " items.");
        boolean bl = true;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            Object e = list.get(i);
            if (e instanceof dea) {
                dea dea2 = (dea)e;
                if (this.aab(dea2)) continue;
                this.aah(5, "SFXMLVerifier", "verifyLootableItemInfos() Resource '" + dea2.getResourceName() + "' can't be created.");
                bl = false;
                continue;
            }
            if (this.aff((List)e)) continue;
            this.aah(5, "SFXMLVerifier", "verifyLootableItemInfos() Not all resources can be created.");
            bl = false;
        }
        return bl;
    }

    private boolean bqg(String string) {
        if (string == null || string.trim().equals("")) {
            this.aah(0, "SFXMLVerifier", "verifyObjectStateManagerFiles() DirectoryPath is invalid.");
            return false;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + string);
        if (!lqo2.exists()) {
            this.aah(5, "SFXMLVerifier", "verifyObjectStateManagerFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        lxj lxj2 = new lxj();
        lqo[] lqoArray = lqo2.aaa(new mws());
        boolean bl = true;
        int n = lqoArray.length;
        for (int i = 0; i < n; ++i) {
            String string2 = lqoArray[i].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.aah(5, "SFXMLVerifier", "verifyObjectStateManagerFiles() FileName is invalid.");
                bl = false;
                continue;
            }
            this.aah(0, "SFXMLVerifier", "verifyObjectStateManagerFiles() Parsing file '" + string2 + "'");
            try {
                cok cok2 = new cok(null);
                String string3 = string + string2;
                lxj2.aaa(string3, cok2);
            }
            catch (acf acf2) {
                this.aac("SFXMLVerifier", acf2);
                bl = false;
            }
            this.aah(0, "SFXMLVerifier", "verifyObjectStateManagerFiles() ......................");
        }
        return bl;
    }

    private boolean aab(cuu cuu2) {
        Set set2 = SFGamelogicInfo.sei();
        assert (!set2.isEmpty());
        Set set3 = this.bqf(cuu2.gwa());
        if (set3 == null) {
            this.aah(5, "SFXMLVerifier", "verifyPlayerSkills() SkillSet is null for resource '" + cuu2.gwa() + "'");
            return false;
        }
        boolean bl = true;
        for (Integer n : set2) {
            if (set3.contains(n)) continue;
            this.aah(5, "SFXMLVerifier", "verifyPlayerSkills() Skill '" + this.kps.dww(n) + "' is missing.");
            bl = false;
        }
        for (Integer n : set3) {
            if (set2.contains(n)) continue;
            this.aah(5, "SFXMLVerifier", "verifyPlayerSkills() Skill '" + this.kps.dww(n) + "' should be removed.");
            bl = false;
        }
        return bl;
    }

    private boolean dvw(int n) {
        Object object;
        SFPhysicalObject sFPhysicalObject = this.ewf.aas(n, false);
        if (sFPhysicalObject == null) {
            this.aah(5, "SFXMLVerifier", "verifyResource() Resource '" + this.ResourceTree.dww(n) + "' could not be created.");
            return false;
        }
        this.aah(2, "SFXMLVerifier", "verifyResource() Resource '" + sFPhysicalObject.gwa() + "' was successfully created.");
        if (this.ResourceTree.adz(n, SFResourceConstants.ugx)) {
            return this.aaz(sFPhysicalObject);
        }
        if (this.ResourceTree.adz(n, SFResourceConstants.ucl)) {
            object = SFResourceConstants.bsc(n);
            if (object == null) {
                this.aah(5, "SFXMLVerifier", "verifyResource() MeshFileName is null for resource '" + this.ResourceTree.dww(n) + "'");
                return false;
            }
            if (afl.acb((String)object) == null) {
                this.aah(5, "SFXMLVerifier", "verifyResource() No attachpointmap found for resource '" + this.ResourceTree.dww(n) + "'");
                this.aah(5, "SFXMLVerifier", "verifyResource() MeshFileName='" + (String)object + "'");
                return false;
            }
            if (this.ResourceTree.adz(n, SFResourceConstants.ucw) && sFPhysicalObject.gdz().gat() != SFMeshObjectConstants$MeshTypes.MESH_FOR_WILDLIFE) {
                nhv.aav(5, "SFXMLVerifier", "verifyResource() Invalid meshtype for mesh for '" + sFPhysicalObject.gwa() + "'");
                return false;
            }
        } else if (this.ResourceTree.adz(n, SFResourceConstants.ukd) && !SFResourceConstants.buv(n)) {
            this.aah(5, "SFXMLVerifier", "verifyResource() Resource '" + this.ResourceTree.dww(n) + "' is not stackable.");
            return false;
        }
        if (sFPhysicalObject.gvx().acw(1232)) {
            object = (aga)sFPhysicalObject.gvx().acx(1232);
            float f = ((aga)object).aom();
            if (f <= 2.0f) {
                this.aah(5, "SFXMLVerifier", "verifyResource() Durability is too low: " + f);
                return false;
            }
            if (f > 200.0f) {
                this.aah(5, "SFXMLVerifier", "verifyResource() Durability is too high: " + f);
                return false;
            }
        }
        if (SFResourceConstants.brb(n) && ((njb)(object = (njb)this.ResourceTree.dxj(n))).sjg() < 1.0f) {
            this.aah(5, "SFXMLVerifier", "verifyResource() Resource '" + ((ngx)object).getName() + "' has invalid basecostvalue: " + ((njb)object).sjg());
            return false;
        }
        if (this.ResourceTree.adz(n, SFResourceConstants.ucs)) {
            return this.aab((cuu)sFPhysicalObject);
        }
        return true;
    }

    private boolean dvx(int n) {
        int n2;
        int n3;
        dhf dhf2;
        boolean bl = true;
        dhf dhf3 = this.bena.bxw(n);
        if (dhf3 != null) {
            this.aah(2, "SFXMLVerifier", "verifySkill() Clientskill '" + this.kps.dww(n) + "' was successfully created.");
        } else {
            this.aah(5, "SFXMLVerifier", "verifySkill() Clientskill '" + this.kps.dww(n) + "' could not be created.");
            bl = false;
        }
        dhf dhf4 = this.bemw.bxw(n);
        if (dhf4 != null) {
            this.aah(2, "SFXMLVerifier", "verifySkill() Serverskill '" + this.kps.dww(n) + "' was successfully created.");
        } else {
            this.aah(5, "SFXMLVerifier", "verifySkill() Serverskill '" + this.kps.dww(n) + "' could not be created.");
            bl = false;
        }
        if (dhf4 instanceof SFActiveSkill) {
            boolean bl2;
            dhf2 = (SFActiveSkill)dhf4;
            if (((SFActiveSkill)dhf2).aad(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) && ((SFActiveSkill)dhf2).ilz() != null) {
                axn[] axnArray = ((SFActiveSkill)dhf2).ilz();
                n3 = axnArray.length;
                for (n2 = 0; n2 < n3; ++n2) {
                    if (!axnArray[n2].ceu() || axnArray[n2].ces()) continue;
                    this.aah(3, "SFXMLVerifier", "verifySkill() " + String.valueOf(axnArray[n2]));
                    this.aah(3, "SFXMLVerifier", "verifySkill() Constraint might have invalid checktype: " + String.valueOf((Object)axnArray[n2].cek()));
                }
            }
            if (!(bl2 = this.aaa((SFActiveSkill)dhf3, (SFActiveSkill)dhf4))) {
                bl = false;
            }
        } else {
            dhf2 = (dhe)dhf4;
            njq njq2 = (njq)this.kps.dxj(n);
            if (njq2.ftt()) {
                this.aah(5, "SFXMLVerifier", "verifySkill() Skill '" + this.kps.dww(n) + "' should not be activatable.");
            }
        }
        if (dhf4 instanceof djy) {
            dhf2 = (djy)dhf4;
            djq[] djqArray = ((djy)dhf2).ivj();
            n3 = djqArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                String string;
                if (djqArray[n2].ilv() == SFFunctionConstants.nic) {
                    if (((SFActiveSkill)dhf2).ino()) continue;
                    string = SFGamelogicInfo.sbw().dww(djqArray[n2].ilv());
                    nhv.aav(5, "SFXMLVerifier", "verifySkill() Subskill '" + djqArray[n2].ioq() + "' uses '" + string + "'");
                    nhv.aav(5, "SFXMLVerifier", "verifySkill() Containerskill '" + dhf2.ioq() + "' has no infinite performing timer.");
                    bl = false;
                    continue;
                }
                if (djqArray[n2].ilv() != SFFunctionConstants.nie || !((SFActiveSkill)dhf2).ino()) continue;
                string = SFGamelogicInfo.sbw().dww(djqArray[n2].ilv());
                nhv.aav(5, "SFXMLVerifier", "verifySkill() Subskill '" + djqArray[n2].ioq() + "' uses '" + string + "'");
                nhv.aav(5, "SFXMLVerifier", "verifySkill() Containerskill '" + dhf2.ioq() + "' has an infinite performing timer.");
                bl = false;
            }
        }
        return bl;
    }

    private boolean aaa(SFActiveSkill sFActiveSkill, SFActiveSkill sFActiveSkill2) {
        if (sFActiveSkill.ilw() != sFActiveSkill2.ilw()) {
            this.aah(5, "SFXMLVerifier", "verifySkillProperties() SpecialEffectDuration is different.");
            return false;
        }
        if (sFActiveSkill instanceof dhv) {
            dhv dhv2 = (dhv)sFActiveSkill;
            djv djv2 = (djv)sFActiveSkill2;
            if (dhv2.irc() != djv2.irc()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() BlockingTimerBase is different.");
                return false;
            }
            if (dhv2.ire() != djv2.ire()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() SkillTimerGeneral is different.");
                return false;
            }
            if (dhv2.irf() != djv2.irf()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() StaminaMultiplier is different.");
                return false;
            }
        } else if (sFActiveSkill instanceof dhy) {
            dhy dhy2 = (dhy)sFActiveSkill;
            djz djz2 = (djz)sFActiveSkill2;
            if (dhy2.irc() != djz2.irc()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() BlockingTimerBase is different.");
                return false;
            }
            if (dhy2.irg() != djz2.irg()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() DelayTimerBase is different.");
                return false;
            }
            if (dhy2.ird() != djz2.ird()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() ManaCostMultiplier is different.");
                return false;
            }
        } else if (sFActiveSkill instanceof dia) {
            dia dia2 = (dia)sFActiveSkill;
            djz djz3 = (djz)sFActiveSkill2;
            if (dia2.irc() != djz3.irc()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() BlockingTimerBase is different.");
                return false;
            }
            if (dia2.irg() != djz3.irg()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() DelayTimerBase is different.");
                return false;
            }
            if (dia2.ird() != djz3.ird()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() ManaCostMultiplier is different.");
                return false;
            }
        } else if (sFActiveSkill instanceof dib) {
            dib dib2 = (dib)sFActiveSkill;
            dkc dkc2 = (dkc)sFActiveSkill2;
            if (dib2.irq() != dkc2.iwa()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() DurationSkillModifier is different.");
                return false;
            }
            if (dib2.irr() != dkc2.iwb()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() DurationTimerBase is different.");
                return false;
            }
            if (dib2.irs() != dkc2.iwc()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() SkillCheckAttributeModifier is different.");
                return false;
            }
            if (dib2.irt() != dkc2.iwd()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() SkillCheckBase is different.");
                return false;
            }
            if (dib2.iru() != dkc2.iwe()) {
                this.aah(5, "SFXMLVerifier", "verifySkillProperties() SkillCheckModifier is different.");
                return false;
            }
        }
        return false;
    }

    public static void main(String[] stringArray) {
        System.out.println("NOT IMPLEMENTED. NOTIFY LARS ERIK!");
    }
}

