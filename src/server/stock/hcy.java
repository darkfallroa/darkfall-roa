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
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;

public class hcy {
    private hdl hqc = null;
    private bhk hTV = null;
    private bhk hTW = null;
    private fve hTX = new fve();
    private dux ResourceTree = hsj.bvJ();
    private dux Xl = hsj.bvK();
    private boolean hTY = false;
    private StringBuilder hTZ = new StringBuilder();

    public hcy(boolean bl2) {
        this.hTY = bl2;
        if (hip.bqA()) {
            lp lp2 = lp.hR();
            dkh.c(5, "SFXMLVerifier", "SFXMLVerifier() WTF are we changing the NodeID for? OldNodeID=" + lp2.getNodeID() + " New will be 3.");
            lp2.setNodeID(3);
        }
        this.hqc = new hdl(true);
        this.hTV = new bhk(false);
        this.hTW = new bhk(true);
    }

    public boolean y(String string, int n2) {
        this.c(5, "SFXMLVerifier", "changeResourceContent() Only used for testing.");
        assert (false);
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "changeResourceContent() DirectoryPath is invalid.");
            return false;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "changeResourceContent() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.c(2, "SFXMLVerifier", "changeResourceContent() Starting changing content..");
        bpk bpk2 = new bpk();
        jtz[] jtzArray = jtz2.a(new ipt(true));
        String string2 = null;
        boolean bl2 = true;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName().substring(0, jtzArray[i2].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "changeResourceContent() FileName is invalid.");
                bl2 = false;
                continue;
            }
            int n3 = this.ResourceTree.getType(string2);
            if (n3 <= 0) {
                this.c(5, "SFXMLVerifier", "changeResourceContent() ResourceName '" + string2 + "' is invalid.");
                bl2 = false;
                continue;
            }
            if (!this.ResourceTree.isDescendant(n3, n2)) continue;
            gcu gcu2 = this.hqc.E(n3, false);
            if (gcu2 == null) {
                this.c(5, "SFXMLVerifier", "changeResourceContent() Resource '" + this.ResourceTree.getName(n3) + "' could not be created.");
                continue;
            }
            this.c(0, "SFXMLVerifier", "changeResourceContent() Created resource '" + gcu2.getResourceName() + "'");
            fmy fmy2 = (fmy)hsj.bwd().get(gcu2.getResourceName());
            if (fmy2 == null) {
                this.c(5, "SFXMLVerifier", "changeResourceContent() Could not find weaponuseinfo for '" + gcu2.getResourceName() + "'");
                continue;
            }
            float f2 = fmy2.exq;
            float f3 = (f2 - 0.8f) / 1.1f;
            fmy2.exq = this.gZ(f3);
            float f4 = fmy2.ghT;
            float f5 = (f4 - 90.0f) / 90.0f;
            fmy2.ghT = this.gZ(f5);
            this.c(0, "SFXMLVerifier", "verifyResourceFiles() ......................");
        }
        gpz gpz2 = new gpz();
        gpz2.a(hsj.bwd(), 1.0f);
        this.c(2, "SFXMLVerifier", "verifyResourceFiles() Finished verifying files.");
        return bl2;
    }

    public void boo() {
        this.c(0, "Modules::Application", "Instance ID");
        String string = hip.igT;
        String string2 = string + hip.iii;
        this.o(string2, true);
        this.c(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + hip.iiF;
        this.o(string2, false);
        this.c(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/client/resource/";
        this.n(string2, true);
        this.c(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/server/resource/";
        this.n(string2, false);
        this.c(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/server/resourcecontainers/chest inventory/";
        this.lt(string2);
        this.c(0, "SFXMLVerifier", "findSuperfluousFiles() ......................");
        string2 = string + "xml-files/server/resourcecontainers/monster inventory/";
        this.lu(string2);
        this.c(2, "SFXMLVerifier", "findSuperfluousFiles() Finished checking files.");
    }

    public String getErrorString() {
        String string = this.hTZ.toString();
        this.hTZ.delete(0, this.hTZ.length());
        return string;
    }

    public boolean P(String string, String string2) {
        this.c(3, "SFXMLVerifier", "verifyBackupResource() FileName='" + string2 + "'");
        this.c(0, "Modules::Application", "Instance ID");
        if (string2 == null || string2.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifyResource() ResourceName is invalid.");
            return false;
        }
        gcu gcu2 = this.hqc.Q(string, string2);
        if (gcu2 != null) {
            this.c(2, "SFXMLVerifier", "verifyResource() Resource '" + gcu2.getResourceName() + "' was successfully created.");
            return true;
        }
        this.c(5, "SFXMLVerifier", "verifyResource() Resource '" + string2 + "' in directory '" + string + "' could not be created.");
        return false;
    }

    public boolean lp(String string) {
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() DirectoryPath is invalid.");
            return false;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.c(2, "SFXMLVerifier", "verifyMonsterInventoryFiles() Starting verifying files..");
        this.bor();
        hst hst2 = new hst();
        jtz[] jtzArray = jtz2.a(new ggs());
        boolean bl2 = true;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            String string2 = jtzArray[i2].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() FileName is invalid.");
                bl2 = false;
                continue;
            }
            try {
                csg csg2 = hst2.mE(string2);
                if (csg2.dYz != null) {
                    this.c(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() Verifying loot items in monsterinventory '" + string2 + "'");
                    if (!this.aM(csg2.dYz)) {
                        this.c(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() One or more loot items could not be created.");
                        bl2 = false;
                    }
                }
                this.c(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() Verifying skinning items in monsterinventory '" + string2 + "'");
                if (!this.aM(csg2.dYA)) {
                    this.c(5, "SFXMLVerifier", "verifyMonsterInventoryFiles() One or more skinning items could not be created.");
                    bl2 = false;
                }
            }
            catch (iyg iyg2) {
                this.b("SFXMLVerifier", iyg2);
                bl2 = false;
            }
            this.c(0, "SFXMLVerifier", "verifyMonsterInventoryFiles() ......................");
        }
        this.c(2, "SFXMLVerifier", "verifyMonsterInventoryFiles() Finished verifying files.");
        return bl2;
    }

    public boolean bop() {
        this.c(0, "Modules::Application", "Instance ID");
        this.c(2, "SFXMLVerifier", "verifyObjectStateManagerFiles() Starting verifying client files..");
        String string = "xml-files/client/resource/";
        boolean bl2 = this.lw(string);
        this.c(2, "SFXMLVerifier", "verifyObjectStateManagerFiles() Starting verifying server files..");
        String string2 = "xml-files/server/resource/";
        boolean bl3 = this.lw(string2);
        this.c(2, "SFXMLVerifier", "verifyObjectStateManagerFiles() Finished verifying files.");
        return bl2 && bl3;
    }

    public boolean boq() {
        this.c(0, "Modules::Application", "Instance ID");
        this.c(2, "SFXMLVerifier", "verifyPaperdollItemFiles() Starting verifying files..");
        int n2 = lft.kYQ;
        Map map2 = hsj.AL(n2);
        if (map2 == null) {
            this.c(5, "SFXMLVerifier", "verifyPaperdollItemFiles() Could not find paperdollitemmap for '" + this.ResourceTree.getName(n2) + "'");
            return false;
        }
        Map[] mapArray = hsj.bwf();
        int n3 = lft.Jy(n2);
        if (n3 < 0 || n3 >= mapArray.length) {
            return false;
        }
        boolean bl2 = true;
        int n4 = mapArray.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            if (i2 > 11 || n3 == i2) continue;
            int n5 = lft.Jz(i2);
            this.c(0, "SFXMLVerifier", "verifyPaperdollItemFiles() ......................");
            this.c(2, "SFXMLVerifier", "verifyPaperdollItemFiles() Verifying paperdollitemmap for '" + this.ResourceTree.getName(n5) + "'");
            this.c(0, "SFXMLVerifier", "verifyPaperdollItemFiles() ......................");
            if (this.c(map2, mapArray[i2])) continue;
            bl2 = false;
        }
        this.c(2, "SFXMLVerifier", "verifyPaperdollItemFiles() Finished verifying files.");
        return bl2;
    }

    public boolean lq(String string) {
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifyResource() ResourceName is invalid.");
            return false;
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            this.c(5, "SFXMLVerifier", "verifyResource() ResourceName '" + string + "' is invalid.");
            return false;
        }
        this.bor();
        return this.yN(n2);
    }

    public boolean z(String string, int n2) {
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifyResourceFiles() DirectoryPath is invalid.");
            return false;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "verifyResourceFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.c(2, "SFXMLVerifier", "verifyResourceFiles() Starting verifying files..");
        this.bor();
        jtz[] jtzArray = jtz2.a(new ipt(true));
        String string2 = null;
        boolean bl2 = true;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName().substring(0, jtzArray[i2].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "verifyResourceFiles() FileName is invalid.");
                bl2 = false;
                continue;
            }
            int n3 = this.ResourceTree.getType(string2);
            if (n3 <= 0) {
                this.c(5, "SFXMLVerifier", "verifyResourceFiles() ResourceName '" + string2 + "' is invalid.");
                continue;
            }
            if (!this.ResourceTree.isDescendant(n3, n2)) continue;
            if (!this.yN(n3)) {
                bl2 = false;
            }
            this.c(0, "SFXMLVerifier", "verifyResourceFiles() ......................");
        }
        this.c(2, "SFXMLVerifier", "verifyResourceFiles() Finished verifying files.");
        return bl2;
    }

    public boolean lr(String string) {
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifySkill() SkillName is invalid.");
            return false;
        }
        int n2 = hsj.bvK().getType(string);
        if (n2 <= 0) {
            this.c(5, "SFXMLVerifier", "verifySkill() SkillName '" + string + "' is invalid.");
            return false;
        }
        return this.yO(n2);
    }

    public boolean A(String string, int n2) {
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifySkillFiles() DirectoryPath is invalid.");
            return false;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "verifySkillFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.c(2, "SFXMLVerifier", "verifySkillFiles() Starting verifying files..");
        jtz[] jtzArray = jtz2.a(new ipt(false));
        String string2 = null;
        boolean bl2 = true;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName().substring(0, jtzArray[i2].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "verifySkillFiles() FileName is invalid.");
                bl2 = false;
                continue;
            }
            int n3 = this.Xl.getType(string2);
            if (n3 <= 0) {
                this.c(5, "SFXMLVerifier", "verifySkillFiles() SkillName '" + string2 + "' is invalid.");
                bl2 = false;
                continue;
            }
            if (!this.Xl.isDescendant(n3, n2)) {
                this.c(0, "SFXMLVerifier", "verifySkillFiles() Skipping skill '" + string2 + "'");
                continue;
            }
            if (!this.yO(n3)) {
                bl2 = false;
            }
            this.c(0, "SFXMLVerifier", "verifySkillFiles() ......................");
        }
        this.c(2, "SFXMLVerifier", "verifySkillFiles() Finished verifying files.");
        return bl2;
    }

    public boolean ls(String string) {
        this.c(0, "Modules::Application", "Instance ID");
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() DirectoryPath is invalid.");
            return false;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        this.c(2, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Starting verifying files..");
        eph eph2 = new eph();
        hzz hzz2 = null;
        jtz[] jtzArray = jtz2.a(new efu());
        String string2 = null;
        boolean bl2 = true;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() FileName is invalid.");
                bl2 = false;
                continue;
            }
            try {
                hzz2 = eph2.d(new jtz(jtzArray[i2].getAbsolutePath()), true);
                this.c(0, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Inventory '" + string2 + "' contains " + hzz2.ccW().aoZ().size() + " items.");
                for (aji aji2 : hzz2.ccW().aoX().values()) {
                    if (aji2.xA() instanceof jzy) {
                        jzy jzy2 = (jzy)aji2.xA();
                        cex cex2 = (cex)this.ResourceTree.pi(jzy2.br());
                        if (!this.hTX.d(cex2)) {
                            this.c(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Resource '" + cex2.getName() + "' can't be created.");
                            continue;
                        }
                        if (this.yN(jzy2.br())) continue;
                        bl2 = false;
                        continue;
                    }
                    this.c(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Unhandled itembase found: " + aji2.xA());
                }
            }
            catch (iyg iyg2) {
                this.c(5, "SFXMLVerifier", "verifyVendorShopInventoryFiles() Inventory '" + string2 + "' could not be parsed.");
                this.b("SFXMLVerifier", iyg2);
                bl2 = false;
            }
            this.c(0, "SFXMLVerifier", "verifyVendorLootInventoryFiles() ......................");
        }
        this.c(2, "SFXMLVerifier", "verifyVendorLootInventoryFiles() Finished verifying files.");
        return bl2;
    }

    private void bor() {
        hsj.bwv().clear();
    }

    private boolean a(jie jie2, jie jie3) {
        assert (jie2 != null);
        assert (jie3 != null);
        switch (jie2.bQk()) {
            case ATTACHED_MESHITEM: {
                gxi gxi2 = (gxi)jie2;
                if (jie3.bQk() != SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM) {
                    this.c(5, "SFXMLVerifier", "compareMeshItems() Item is not ATTACHED_MESHITEM but " + (Object)((Object)jie3.bQk()));
                    return false;
                }
                gxi gxi3 = (gxi)jie3;
                if (gxi2.aKc() != gxi3.aKc()) {
                    this.c(5, "SFXMLVerifier", "compareMeshItems() AnswerAMI.PriorityLevel=" + (Object)((Object)gxi2.aKc()));
                    this.c(5, "SFXMLVerifier", "compareMeshItems() AMI.PriorityLevel=" + (Object)((Object)gxi3.aKc()));
                    return false;
                }
                if (gxi2.getAttachPointName().equals(gxi3.getAttachPointName())) break;
                this.c(5, "SFXMLVerifier", "compareMeshItems() AnswerAMI.AttachPointName='" + gxi2.getAttachPointName() + "'");
                this.c(5, "SFXMLVerifier", "compareMeshItems() AMI.AttachPointName='" + gxi3.getAttachPointName() + "'");
                return false;
            }
            case DUMMY_MESHITEM: {
                hdh hdh2 = (hdh)jie2;
                if (jie3.bQk() != SFMeshItem$MeshItemTypes.DUMMY_MESHITEM) {
                    this.c(5, "SFXMLVerifier", "compareMeshItems() Item is not DUMMY_MESHITEM but " + (Object)((Object)jie3.bQk()));
                    return false;
                }
                hdh hdh3 = (hdh)jie3;
                if (hdh2.boL() == hdh3.boL()) break;
                this.c(5, "SFXMLVerifier", "compareMeshItems() AnswerDMI.PriorityLevel=" + (Object)((Object)hdh2.boL()));
                this.c(5, "SFXMLVerifier", "compareMeshItems() DMI.PriorityLevel=" + (Object)((Object)hdh3.boL()));
                return false;
            }
            case SUBSET_MESHITEM: {
                cca cca2 = (cca)jie2;
                if (jie3.bQk() != SFMeshItem$MeshItemTypes.SUBSET_MESHITEM) {
                    this.c(5, "SFXMLVerifier", "compareMeshItems() Item is not SUBSET_MESHITEM but " + (Object)((Object)jie3.bQk()));
                    return false;
                }
                cca cca3 = (cca)jie3;
                if (cca2.abu() == cca3.abu()) break;
                this.c(5, "SFXMLVerifier", "compareMeshItems() AnswerSMI.PriorityLevel=" + (Object)((Object)cca2.abu()));
                this.c(5, "SFXMLVerifier", "compareMeshItems() SMI.PriorityLevel=" + (Object)((Object)cca3.abu()));
                return false;
            }
            default: {
                this.c(5, "SFXMLVerifier", "compareMeshItems() Invalid meshtype provided: " + (Object)((Object)jie2.bQk()));
                return false;
            }
        }
        return true;
    }

    private boolean c(Map map2, Map map3) {
        boolean bl2 = true;
        for (kzt kzt2 : map2.values()) {
            this.c(0, "SFXMLVerifier", "comparePaperdollItemMaps() Checking paperdollitem for '" + kzt2.getResourceName() + "'");
            irl irl2 = new irl(kzt2.br());
            kzt kzt3 = (kzt)map3.get(irl2);
            if (kzt3 == null) {
                this.c(3, "SFXMLVerifier", "comparePaperdollItemMaps() Could not find item for '" + irl2.getResourceName() + "'");
                bl2 = false;
                continue;
            }
            if (kzt2.cjh().length != kzt3.cjh().length) {
                this.c(5, "SFXMLVerifier", "comparePaperdollItemMaps() AnswerItem.MeshItems.length=" + kzt2.cjh().length);
                this.c(5, "SFXMLVerifier", "comparePaperdollItemMaps() Item.MeshItems.length=" + kzt3.cjh().length);
                bl2 = false;
                continue;
            }
            jie[] jieArray = kzt2.cjh();
            jie[] jieArray2 = kzt3.cjh();
            boolean bl3 = true;
            int n2 = jieArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.a(jieArray[i2], jieArray2[i2])) continue;
                this.c(5, "SFXMLVerifier", "comparePaperdollItemMaps() MeshItem " + i2 + " is different.");
                bl3 = false;
            }
            if (bl3) continue;
            this.c(5, "SFXMLVerifier", "comparePaperdollItemMaps() PaperdollItem for '" + irl2.getResourceName() + "' is different.");
            bl2 = false;
        }
        return false;
    }

    private void lt(String string) {
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() DirectoryPath is invalid.");
            return;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        this.c(2, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() Checking chest inventory files..");
        jtz[] jtzArray = jtz2.a(new ggs());
        String string2 = null;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() FileName is invalid.");
                continue;
            }
            int n2 = lft.ru(string2);
            if (n2 > 0) continue;
            this.c(5, "SFXMLVerifier", "findSuperfluousChestInventoryFiles() File '" + string2 + "' has invalid name.");
        }
    }

    private void lu(String string) {
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() DirectoryPath is invalid.");
            return;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        this.c(2, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() Checking monster inventory files..");
        jtz[] jtzArray = jtz2.a(new ggs());
        String string2 = null;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() FileName is invalid.");
                continue;
            }
            int n2 = lft.rw(string2);
            if (n2 > 0) continue;
            this.c(5, "SFXMLVerifier", "findSuperfluousMonsterInventoryFiles() File '" + string2 + "' has invalid name.");
        }
    }

    private void n(String string, boolean bl2) {
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "findSuperfluousResourceFiles() DirectoryPath is invalid.");
            return;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "findSuperfluousResourceFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        if (bl2) {
            this.c(2, "SFXMLVerifier", "findSuperfluousResourceFiles() Checking client files..");
        } else {
            this.c(2, "SFXMLVerifier", "findSuperfluousResourceFiles() Checking server files..");
        }
        jtz[] jtzArray = jtz2.a(new ipt(true));
        String string2 = null;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName().substring(0, jtzArray[i2].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "findSuperfluousResourceFiles() FileName is invalid.");
                continue;
            }
            int n2 = this.ResourceTree.getType(string2);
            if (n2 > 0) continue;
            this.c(5, "SFXMLVerifier", "findSuperfluousResourceFiles() ResourceName '" + string2 + "' is invalid.");
        }
    }

    private void o(String string, boolean bl2) {
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "findSuperfluousSkillFiles() DirectoryPath is invalid.");
            return;
        }
        jtz jtz2 = new jtz(string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "findSuperfluousSkillFiles() DirectoryPath '" + string + "' does not exist.");
            return;
        }
        if (bl2) {
            this.c(2, "SFXMLVerifier", "findSuperfluousSkillFiles() Checking client files..");
        } else {
            this.c(2, "SFXMLVerifier", "findSuperfluousSkillFiles() Checking server files..");
        }
        jtz[] jtzArray = jtz2.a(new ipt(false));
        String string2 = null;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            string2 = jtzArray[i2].getName().substring(0, jtzArray[i2].getName().length() - 4);
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "findSuperfluousSkillFiles() FileName is invalid.");
                continue;
            }
            int n2 = this.Xl.getType(string2);
            if (n2 > 0) continue;
            this.c(5, "SFXMLVerifier", "findSuperfluousSkillFiles() SkillName '" + string2 + "' is invalid.");
        }
    }

    private Set lv(String string) {
        if (string == null || string.trim().equals("")) {
            this.c(5, "SFXMLVerifier", "getAllSkillsInResource() ResourceName is invalid.");
            return null;
        }
        String string2 = "xml-files/server/resource/" + string + ".xml";
        this.c(0, "SFXMLVerifier", "getAllSkillsInResource() FilePath='" + string2 + "'");
        try {
            Document document = jqv.pK(string2);
            jqv.c(document, gwn.hLo);
            NodeList nodeList = document.getElementsByTagName("SFSkill");
            if (nodeList.getLength() == 0) {
                return null;
            }
            Set set = kvs.cgA();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                Node node = jqv.i("SFSkillName", nodeList.item(i2));
                String string3 = jqv.dJ(node);
                if (string3 == null || string3.trim().equals("")) {
                    this.c(5, "SFXMLVerifier", "getAllSkillsInResource() SkillName is invalid for skill " + i2);
                    continue;
                }
                int n3 = this.Xl.getType(string3);
                if (n3 <= 0) {
                    this.c(5, "SFXMLVerifier", "getAllSkillsInResource() SkillName '" + string3 + "' is invalid for skill " + i2);
                    continue;
                }
                set.add(n3);
            }
            return set;
        }
        catch (iyg iyg2) {
            this.b("SFXMLVerifier", iyg2);
            return null;
        }
    }

    private void c(int n2, String string, String string2) {
        if (this.hTY) {
            this.hTZ.append("(");
            this.hTZ.append(dkh.etx[n2]);
            this.hTZ.append(") ");
            this.hTZ.append(string);
            this.hTZ.append(": ");
            this.hTZ.append(string2);
            this.hTZ.append("\n");
        }
        dkh.c(n2, string, string2);
    }

    private void b(String string, Throwable throwable) {
        if (this.hTY) {
            this.hTZ.append("(");
            this.hTZ.append(dkh.etx[5]);
            this.hTZ.append(") ");
            this.hTZ.append(string);
            this.hTZ.append(": ");
            this.hTZ.append(dkh.a(string, throwable));
            this.hTZ.append("\n");
        }
        dkh.log(string, throwable);
    }

    private void a(gcu gcu2, int n2) {
        gcu2.aup().l(nc.k(n2, 2), 1.0f);
        gcu2.aup().l(nc.k(n2, 4), 1.0f);
        gcu2.aup().l(nc.k(n2, 1), 0.0f);
    }

    private float gZ(float f2) {
        return (float)Math.round(f2 * 100.0f) / 100.0f;
    }

    private boolean a(gcu gcu2, int n2, float f2, float f3) {
        efr efr2 = gcu2.aup().jt(n2);
        if (efr2 == null) {
            return true;
        }
        if (efr2.OX() > f2) {
            dkh.c(5, "SFXMLVerifier", "validateAttribute() Value > MaxValue for attribute '" + efr2.getName() + "'");
            return false;
        }
        if (efr2.OX() < f3) {
            dkh.c(5, "SFXMLVerifier", "validateAttribute() Value < MinValue for attribute '" + efr2.getName() + "'");
            return false;
        }
        return true;
    }

    private boolean m(gcu gcu2) {
        int n2;
        assert (gcu2 != null);
        int n3 = lji.Ln(gcu2.br());
        if (n3 <= 0) {
            this.c(5, "SFXMLVerifier", "validateWeapon() WeaponSkillType is invalid for resource '" + gcu2.getResourceName() + "'");
            return false;
        }
        boolean bl2 = true;
        if (!this.a(gcu2, 624, 1.0f, 0.0f)) {
            bl2 = false;
        }
        if (!this.a(gcu2, 656, 1.0f, 0.0f)) {
            bl2 = false;
        }
        if (!this.a(gcu2, 688, 1.0f, 0.0f)) {
            bl2 = false;
        }
        if (this.ResourceTree.isDescendant(n2 = gcu2.br(), lft.kZf)) {
            if (!this.a(gcu2, 640, 1.0f, 0.0f)) {
                bl2 = false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.kZq)) {
            if (!this.a(gcu2, 640, 1.0f, 0.0f)) {
                bl2 = false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.kZn)) {
            if (!this.a(gcu2, 640, 1.0f, 0.0f)) {
                bl2 = false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.kZp)) {
            if (!this.a(gcu2, 640, 1.0f, 0.0f)) {
                bl2 = false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.kZm)) {
            if (!this.a(gcu2, 640, 1.0f, 0.0f)) {
                bl2 = false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.kZo)) {
            if (!this.a(gcu2, 640, 1.0f, 0.0f)) {
                bl2 = false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.kZk) && !this.a(gcu2, 640, 25.0f, 0.0f)) {
            bl2 = false;
        }
        if (!bl2) {
            return false;
        }
        if (!lft.Ji(n2)) {
            return true;
        }
        fmy fmy2 = (fmy)hsj.bwd().get(gcu2.getResourceName());
        if (fmy2 == null) {
            this.c(5, "SFXMLVerifier", "validateWeapon() Could not find weaponpropertyinfo for '" + gcu2.getResourceName() + "'");
            return false;
        }
        if (fmy2.ghU < 0.0f || fmy2.ghU > 80.0f) {
            this.c(5, "SFXMLVerifier", "validateWeapon() WeaponRank is invalid for '" + gcu2.getResourceName() + "'");
            return false;
        }
        if (this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZn) || this.ResourceTree.isDescendant(fmy2.ResourceType, lft.kZp)) {
            if (fmy2.ghT <= 0.0f) {
                this.c(5, "SFXMLVerifier", "validateWeapon() WeaponAngle is invalid for '" + gcu2.getResourceName() + "'");
                return false;
            }
            if (fmy2.exq <= 0.0f) {
                this.c(5, "SFXMLVerifier", "validateWeapon() WeaponReach is invalid for '" + gcu2.getResourceName() + "'");
                return false;
            }
        }
        return true;
    }

    private boolean a(imr imr2) {
        int n2;
        assert (imr2 != null);
        cex cex2 = (cex)this.ResourceTree.pi(imr2.ResourceType);
        if (!this.hTX.d(cex2)) {
            this.c(5, "SFXMLVerifier", "verifyLootableItemInfo() Resource '" + cex2.getName() + "' can't be created.");
            return false;
        }
        if (!this.yN(imr2.ResourceType)) {
            return false;
        }
        boolean bl2 = true;
        if (imr2.iXz != null) {
            s[] sArray = imr2.iXz;
            n2 = sArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)sArray[i2].i();
                if (sFRecipeEnchantment == null) {
                    this.c(5, "SFXMLVerifier", "verifyLootableItemInfo() EnchantmentAttributeInfo " + i2 + " is invalid for '" + imr2.getResourceName() + "'");
                    this.c(5, "SFXMLVerifier", "verifyLootableItemInfo() Could not find recipe to create attribute '" + sArray[i2].getAttributeName() + "'");
                    bl2 = false;
                    continue;
                }
                SFResourceGroup sFResourceGroup = lji.rJ(sFRecipeEnchantment.ResourceGroupName);
                if (sFResourceGroup == null) {
                    this.c(5, "SFXMLVerifier", "verifyLootableItemInfo() ResourceGroupName '" + sFRecipeEnchantment.ResourceGroupName + "' is invalid.");
                    bl2 = false;
                    continue;
                }
                if (sFResourceGroup.containsResource(cex2.getType())) continue;
                this.c(5, "SFXMLVerifier", "verifyLootableItemInfo() Resource '" + cex2.getName() + "' is not part of resourcegroup '" + sFResourceGroup.Name + "'");
                bl2 = false;
            }
        }
        boolean bl3 = true;
        if (imr2.iXA != null) {
            imr[] imrArray = imr2.iXA;
            int n3 = imrArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                cex2 = (cex)this.ResourceTree.pi(imrArray[n2].ResourceType);
                if (!this.hTX.d(cex2)) {
                    this.c(5, "SFXMLVerifier", "verifyLootableItemInfo() Conditional resource '" + cex2.getName() + "' can't be created.");
                    bl3 = false;
                    continue;
                }
                if (this.yN(imrArray[0].ResourceType)) continue;
                bl3 = false;
            }
        }
        return bl2 && bl3;
    }

    private boolean aM(List list) {
        assert (list != null);
        assert (!list.isEmpty());
        this.c(0, "SFXMLVerifier", "verifyLootableItemInfos() Verifying list containing " + list.size() + " items.");
        boolean bl2 = true;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            Object e2 = list.get(i2);
            if (e2 instanceof imr) {
                imr imr2 = (imr)e2;
                if (this.a(imr2)) continue;
                this.c(5, "SFXMLVerifier", "verifyLootableItemInfos() Resource '" + imr2.getResourceName() + "' can't be created.");
                bl2 = false;
                continue;
            }
            if (this.aM((List)e2)) continue;
            this.c(5, "SFXMLVerifier", "verifyLootableItemInfos() Not all resources can be created.");
            bl2 = false;
        }
        return bl2;
    }

    private boolean lw(String string) {
        if (string == null || string.trim().equals("")) {
            this.c(0, "SFXMLVerifier", "verifyObjectStateManagerFiles() DirectoryPath is invalid.");
            return false;
        }
        jtz jtz2 = new jtz(hip.igT + string);
        if (!jtz2.exists()) {
            this.c(5, "SFXMLVerifier", "verifyObjectStateManagerFiles() DirectoryPath '" + string + "' does not exist.");
            return false;
        }
        jmk jmk2 = new jmk();
        jtz[] jtzArray = jtz2.a(new hxc());
        boolean bl2 = true;
        int n2 = jtzArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            String string2 = jtzArray[i2].getName();
            if (string2 == null || string2.trim().equals("")) {
                this.c(5, "SFXMLVerifier", "verifyObjectStateManagerFiles() FileName is invalid.");
                bl2 = false;
                continue;
            }
            this.c(0, "SFXMLVerifier", "verifyObjectStateManagerFiles() Parsing file '" + string2 + "'");
            try {
                ksu ksu2 = new ksu(null);
                String string3 = string + string2;
                jmk2.a(string3, ksu2);
            }
            catch (iyg iyg2) {
                this.b("SFXMLVerifier", iyg2);
                bl2 = false;
            }
            this.c(0, "SFXMLVerifier", "verifyObjectStateManagerFiles() ......................");
        }
        return bl2;
    }

    private boolean a(knc knc2) {
        Set set = hsj.bwI();
        assert (!set.isEmpty());
        Set set2 = this.lv(knc2.getResourceName());
        if (set2 == null) {
            this.c(5, "SFXMLVerifier", "verifyPlayerSkills() SkillSet is null for resource '" + knc2.getResourceName() + "'");
            return false;
        }
        boolean bl2 = true;
        for (Integer n2 : set) {
            if (set2.contains(n2)) continue;
            this.c(5, "SFXMLVerifier", "verifyPlayerSkills() Skill '" + this.Xl.getName(n2) + "' is missing.");
            bl2 = false;
        }
        for (Integer n2 : set2) {
            if (set.contains(n2)) continue;
            this.c(5, "SFXMLVerifier", "verifyPlayerSkills() Skill '" + this.Xl.getName(n2) + "' should be removed.");
            bl2 = false;
        }
        return bl2;
    }

    private boolean yN(int n2) {
        Object object;
        gcu gcu2 = this.hqc.E(n2, false);
        if (gcu2 == null) {
            this.c(5, "SFXMLVerifier", "verifyResource() Resource '" + this.ResourceTree.getName(n2) + "' could not be created.");
            return false;
        }
        this.c(2, "SFXMLVerifier", "verifyResource() Resource '" + gcu2.getResourceName() + "' was successfully created.");
        if (this.ResourceTree.isDescendant(n2, lft.kZw)) {
            return this.m(gcu2);
        }
        if (this.ResourceTree.isDescendant(n2, lft.kYb)) {
            object = lft.Jv(n2);
            if (object == null) {
                this.c(5, "SFXMLVerifier", "verifyResource() MeshFileName is null for resource '" + this.ResourceTree.getName(n2) + "'");
                return false;
            }
            if (ezk.iG((String)object) == null) {
                this.c(5, "SFXMLVerifier", "verifyResource() No attachpointmap found for resource '" + this.ResourceTree.getName(n2) + "'");
                this.c(5, "SFXMLVerifier", "verifyResource() MeshFileName='" + (String)object + "'");
                return false;
            }
            if (this.ResourceTree.isDescendant(n2, lft.kYk) && gcu2.bu().Jq() != SFMeshObjectConstants$MeshTypes.MESH_FOR_WILDLIFE) {
                dkh.c(5, "SFXMLVerifier", "verifyResource() Invalid meshtype for mesh for '" + gcu2.getResourceName() + "'");
                return false;
            }
        } else if (this.ResourceTree.isDescendant(n2, lft.lak) && !lft.Kr(n2)) {
            this.c(5, "SFXMLVerifier", "verifyResource() Resource '" + this.ResourceTree.getName(n2) + "' is not stackable.");
            return false;
        }
        if (gcu2.aup().jr(1232)) {
            object = (bka)gcu2.aup().js(1232);
            float f2 = ((bka)object).OX();
            if (f2 <= 2.0f) {
                this.c(5, "SFXMLVerifier", "verifyResource() Durability is too low: " + f2);
                return false;
            }
            if (f2 > 200.0f) {
                this.c(5, "SFXMLVerifier", "verifyResource() Durability is too high: " + f2);
                return false;
            }
        }
        if (lft.Jc(n2) && ((cex)(object = (cex)this.ResourceTree.pi(n2))).acZ() < 1.0f) {
            this.c(5, "SFXMLVerifier", "verifyResource() Resource '" + ((fcv)object).getName() + "' has invalid basecostvalue: " + ((cex)object).acZ());
            return false;
        }
        if (this.ResourceTree.isDescendant(n2, lft.kYg)) {
            return this.a((knc)gcu2);
        }
        return true;
    }

    private boolean yO(int n2) {
        int n3;
        int n4;
        kor kor2;
        boolean bl2 = true;
        kor kor3 = this.hTV.hG(n2);
        if (kor3 != null) {
            this.c(2, "SFXMLVerifier", "verifySkill() Clientskill '" + this.Xl.getName(n2) + "' was successfully created.");
        } else {
            this.c(5, "SFXMLVerifier", "verifySkill() Clientskill '" + this.Xl.getName(n2) + "' could not be created.");
            bl2 = false;
        }
        kor kor4 = this.hTW.hG(n2);
        if (kor4 != null) {
            this.c(2, "SFXMLVerifier", "verifySkill() Serverskill '" + this.Xl.getName(n2) + "' was successfully created.");
        } else {
            this.c(5, "SFXMLVerifier", "verifySkill() Serverskill '" + this.Xl.getName(n2) + "' could not be created.");
            bl2 = false;
        }
        if (kor4 instanceof loa) {
            boolean bl3;
            kor2 = (loa)kor4;
            if (((loa)kor2).j(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) && ((loa)kor2).cnT() != null) {
                lfn[] lfnArray = ((loa)kor2).cnT();
                n4 = lfnArray.length;
                for (n3 = 0; n3 < n4; ++n3) {
                    if (!lfnArray[n3].clc() || lfnArray[n3].cla()) continue;
                    this.c(3, "SFXMLVerifier", "verifySkill() " + lfnArray[n3]);
                    this.c(3, "SFXMLVerifier", "verifySkill() Constraint might have invalid checktype: " + (Object)((Object)lfnArray[n3].ckT()));
                }
            }
            if (!(bl3 = this.a((loa)kor3, (loa)kor4))) {
                bl2 = false;
            }
        } else {
            kor2 = (aml)kor4;
            big big2 = (big)this.Xl.pi(n2);
            if (big2.kT()) {
                this.c(5, "SFXMLVerifier", "verifySkill() Skill '" + this.Xl.getName(n2) + "' should not be activatable.");
            }
        }
        if (kor4 instanceof bib) {
            kor2 = (bib)kor4;
            fgx[] fgxArray = ((bib)kor2).Nb();
            n4 = fgxArray.length;
            for (n3 = 0; n3 < n4; ++n3) {
                String string;
                if (fgxArray[n3].getFunctionType() == lmr.lnH) {
                    if (((loa)kor2).cop()) continue;
                    string = hsj.bvH().getName(fgxArray[n3].getFunctionType());
                    dkh.c(5, "SFXMLVerifier", "verifySkill() Subskill '" + fgxArray[n3].getName() + "' uses '" + string + "'");
                    dkh.c(5, "SFXMLVerifier", "verifySkill() Containerskill '" + kor2.getName() + "' has no infinite performing timer.");
                    bl2 = false;
                    continue;
                }
                if (fgxArray[n3].getFunctionType() != lmr.lnJ || !((loa)kor2).cop()) continue;
                string = hsj.bvH().getName(fgxArray[n3].getFunctionType());
                dkh.c(5, "SFXMLVerifier", "verifySkill() Subskill '" + fgxArray[n3].getName() + "' uses '" + string + "'");
                dkh.c(5, "SFXMLVerifier", "verifySkill() Containerskill '" + kor2.getName() + "' has an infinite performing timer.");
                bl2 = false;
            }
        }
        return bl2;
    }

    private boolean a(loa loa2, loa loa3) {
        if (loa2.cnR() != loa3.cnR()) {
            this.c(5, "SFXMLVerifier", "verifySkillProperties() SpecialEffectDuration is different.");
            return false;
        }
        if (loa2 instanceof cvb) {
            cvb cvb2 = (cvb)loa2;
            dcm dcm2 = (dcm)loa3;
            if (cvb2.Zs() != dcm2.Zs()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() BlockingTimerBase is different.");
                return false;
            }
            if (cvb2.ajO() != dcm2.ajO()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() SkillTimerGeneral is different.");
                return false;
            }
            if (cvb2.ajP() != dcm2.ajP()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() StaminaMultiplier is different.");
                return false;
            }
        } else if (loa2 instanceof cbq) {
            cbq cbq2 = (cbq)loa2;
            drk drk2 = (drk)loa3;
            if (cbq2.Zs() != drk2.Zs()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() BlockingTimerBase is different.");
                return false;
            }
            if (cbq2.abf() != drk2.abf()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() DelayTimerBase is different.");
                return false;
            }
            if (cbq2.Zt() != drk2.Zt()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() ManaCostMultiplier is different.");
                return false;
            }
        } else if (loa2 instanceof fnc) {
            fnc fnc2 = (fnc)loa2;
            drk drk3 = (drk)loa3;
            if (fnc2.Zs() != drk3.Zs()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() BlockingTimerBase is different.");
                return false;
            }
            if (fnc2.abf() != drk3.abf()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() DelayTimerBase is different.");
                return false;
            }
            if (fnc2.Zt() != drk3.Zt()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() ManaCostMultiplier is different.");
                return false;
            }
        } else if (loa2 instanceof dvj) {
            dvj dvj2 = (dvj)loa2;
            lzt lzt2 = (lzt)loa3;
            if (dvj2.atr() != lzt2.atr()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() DurationSkillModifier is different.");
                return false;
            }
            if (dvj2.awl() != lzt2.awl()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() DurationTimerBase is different.");
                return false;
            }
            if (dvj2.cb() != lzt2.cb()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() SkillCheckAttributeModifier is different.");
                return false;
            }
            if (dvj2.cc() != lzt2.cc()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() SkillCheckBase is different.");
                return false;
            }
            if (dvj2.cd() != lzt2.cd()) {
                this.c(5, "SFXMLVerifier", "verifySkillProperties() SkillCheckModifier is different.");
                return false;
            }
        }
        return false;
    }

    public static void main(String[] stringArray) {
        System.out.println("NOT IMPLEMENTED. NOTIFY LARS ERIK!");
    }
}

