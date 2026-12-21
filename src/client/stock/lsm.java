// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lsm {
    private static final String bhry = ".dds";
    private static final String bhrz = ".bmp";
    private static final nkh bhsa = new nkh(32, 32, "gui/resources/doom_01.dds");
    private final lwx bhsb = new lwx();
    private final Map bhsc = ner.rzk();
    private final List bhsd = ner.dwb(100);
    private final List bhse = ner.dwb(100);
    private final List bhsf = ner.dwb(100);
    private final int bhsg = 1616;
    private final SFListItemTree bhsh = SFGamelogicInfo.sby();
    private Set bhsi;
    private static String bhsj = null;
    private static final String[] cxgl = new String[]{"_a.dds", "_d.dds", "_h.dds", "_ma.dds", "_mi.dds", "_o.dds"};
    private static final SFRectangle bhsk = new SFRectangle(0, 0, 32, 32);
    private static final boolean bhsl = false;
    private static final boolean bhsm = true;

    public void dlt(int n) {
        if (n <= 0) {
            return;
        }
        int n2 = SFResourceConstants.bso(n);
        if (n2 <= 0) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        njb njb2 = (njb)sFListItemTree.dxj(SFResourceConstants.uja);
        assert (njb2 != null);
        this.aaa(njb2, sFListItemTree, n2);
        njb njb3 = (njb)sFListItemTree.dxj(SFResourceConstants.vcv);
        if (njb3 != null) {
            this.aab(njb3, sFListItemTree, n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void aab(njb njb2, SFListItemTree sFListItemTree, int n) {
        njb njb3 = (njb)sFListItemTree.aag(njb2);
        while (njb3 != null) {
            String string;
            nkh nkh2 = njb3.fja();
            if (nkh2 != null && nkh2.btxv != null && (string = nkh2.btxv.replaceAll("//", "/")).startsWith("gui/blueprints/")) {
                for (int i = 0; i < cxgl.length; ++i) {
                    if (!string.endsWith(cxgl[i])) {
                        continue;
                    }
                    String string2 = string.substring(0, string.length() - cxgl[i].length()) + "_h.dds";
                    String string3 = SFResourceConstants.aad(n, njb3.getType(), string2);
                    if (string3 == null || string3.equals(string)) break;
                    try {
                        if (!this.aaa(string3, njb3)) break;
                    }
                    catch (Exception exception) {}
                    break;
                }
            }
            this.aab(njb3, sFListItemTree, n);
            njb3 = (njb)sFListItemTree.aah(njb3);
        }
        return;
    }

    private void aaa(njb njb2, SFListItemTree sFListItemTree, int n) {
        njb njb3 = (njb)sFListItemTree.aag(njb2);
        while (njb3 != null) {
            if (njb3.getType() != SFResourceConstants.uro && njb3.getType() != SFResourceConstants.ulo && njb3.getType() != SFResourceConstants.ujl) {
                this.aaa(njb3, n);
                this.aaa(njb3, sFListItemTree, n);
            }
            njb3 = (njb)sFListItemTree.aah(njb3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void aaa(njb njb2, int n) {
        nkh nkh2 = njb2.fja();
        if (nkh2 == null) {
            return;
        }
        String string = nkh2.btxv.replaceAll("//", "/");
        if (string.equalsIgnoreCase("gui/resources/doom_01.dds")) {
            return;
        }
        if (string.equalsIgnoreCase("gui/resources/doom_01.dds")) {
            return;
        }
        if (!string.endsWith(bhry)) {
            return;
        }
        String string2 = SFResourceConstants.aad(n, njb2.getType(), string);
        if (string2 == null) {
            return;
        }
        if (nkh2.btxv.equals(string2)) {
            return;
        }
        try {
            boolean bl = this.aaa(string2, njb2);
            if (bl) return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void bgl(String string) {
        this.aaa(string, new nmk(0, 1, 0), 1, SFGamelogicInfo.sbu());
        this.bhsc.clear();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbu();
        lnj.qho();
        lnj.qhq();
    }

    public void bgm(String string) {
        this.aaa(string, new nmk(0, 1, 0), 2, SFGamelogicInfo.sbv());
        this.bhsc.clear();
        bsb.exq();
    }

    public void bgn(String string) {
        this.aaa(string, new nmk(0, 1, 0), 3, SFGamelogicInfo.sbw());
        this.bhsc.clear();
        SFFunctionConstants.fcw();
    }

    public void bgo(String string) {
        this.aaa(string, new nmk(0, 1, 0), 4, SFGamelogicInfo.sbx());
        this.bhsc.clear();
    }

    public void bgp(String string) {
        if (bhsj == null) {
            bhsj = "mesh_of_doom.xml";
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        sFListItemTree.sgh();
        this.aaa(string, new nmk(0, 1, 0), 5, sFListItemTree);
        this.bhsc.clear();
        SFResourceConstants.igi();
    }

    public void aaa(String string, SFListItemTree sFListItemTree) {
        if (bhsj == null) {
            bhsj = "mesh_of_doom.xml";
        } else if (sFListItemTree == null) {
            return;
        }
        sFListItemTree.sgh();
        this.aaa(string, new nmk(0, 1, 0), 5, sFListItemTree);
        this.bhsc.clear();
    }

    public void bgq(String string) {
        this.aaa(string, new nmk(0, 1, 0), 6, SFGamelogicInfo.sbz());
        this.bhsc.clear();
        SFSkillConstants.ipf().initialize();
        if (SFDarkfallConfig.bpmh != 20) {
            dhk.iqe();
        }
    }

    private void aaa(String string, nmk nmk2, int n, SFListItemTree sFListItemTree) {
        if (!lqq.bey(string)) {
            return;
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, nmk2);
            NodeList nodeList = document.getElementsByTagName("SFListItems");
            Node node = null;
            try {
                node = nodeList.item(0);
            }
            catch (Throwable throwable) {
                throw new acm("Node SFListItems was not found.");
            }
            this.aaa(node, n, sFListItemTree);
        }
        catch (Exception exception) {
            throw new acr("Parsing of file '" + string + "' to load " + sFListItemTree.sgg() + " failed.", exception);
        }
    }

    private void aaa(Node node, int n, SFListItemTree sFListItemTree) {
        assert (node != null) : "RootNode is null!";
        assert (sFListItemTree != null) : "Tree is null!";
        ngx ngx2 = null;
        try {
            Node node2 = lrq.aad("SFListItem", node);
            switch (n) {
                case 1: {
                    ngx2 = this.aci(node2);
                    break;
                }
                case 2: {
                    ngx2 = this.acj(node2);
                    break;
                }
                case 3: {
                    ngx2 = this.ack(node2);
                    break;
                }
                case 4: {
                    ngx2 = this.acl(node2);
                    break;
                }
                case 5: {
                    ngx2 = this.acm(node2);
                    break;
                }
                case 6: {
                    ngx2 = this.acn(node2);
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            sFListItemTree.aaa(null, ngx2, null);
            this.aaa(node2, n, ngx2, sFListItemTree);
        }
        catch (acf acf2) {
            throw new acf("Parsing of node failed: " + String.valueOf(ngx2) + ". ListItemType=" + n, acf2);
        }
    }

    private void aaa(Node node, int n, ngx ngx2, SFListItemTree sFListItemTree) {
        int n2;
        assert (node != null) : "ItemNode is null!";
        assert (ngx2 != null) : "ParentItem is null!";
        assert (sFListItemTree != null) : "Tree is null!";
        List list = lrq.aac("SFListItem", node);
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = ner.dwb(list.size());
        Node node2 = null;
        ngx ngx3 = null;
        for (int i = 0; i < list.size(); ++i) {
            node2 = (Node)list.get(i);
            assert (node2 != null) : "ChildItemNode is null!";
            try {
                ngx3 = null;
                switch (n) {
                    case 2: {
                        ngx3 = this.acj(node2);
                        break;
                    }
                    case 1: {
                        ngx3 = this.aci(node2);
                        break;
                    }
                    case 3: {
                        ngx3 = this.ack(node2);
                        break;
                    }
                    case 4: {
                        ngx3 = this.acl(node2);
                        break;
                    }
                    case 5: {
                        ngx3 = this.acm(node2);
                        break;
                    }
                    case 6: {
                        ngx3 = this.acn(node2);
                        break;
                    }
                    default: {
                        assert (false);
                        break;
                    }
                }
            }
            catch (acf acf2) {
                if (ngx3 == null) {
                    throw new acf("Parsing of childnode " + i + " for node '" + ngx2.getName() + "' failed.", acf2);
                }
                throw new acf("Parsing of node failed: " + String.valueOf(ngx3) + ". ListItemType=" + n, acf2);
            }
            assert (ngx3 != null) : "ChildItem is null!";
            arrayList.add(ngx3);
            this.bhsc.put(ngx3, node2);
        }
        Collections.sort(arrayList);
        ngx ngx4 = null;
        for (n2 = arrayList.size() - 1; n2 >= 0; --n2) {
            ngx3 = (ngx)arrayList.get(n2);
            ngx4 = n2 == arrayList.size() - 1 ? null : (ngx)arrayList.get(n2 + 1);
            sFListItemTree.aaa(ngx2, ngx3, ngx4);
        }
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            ngx3 = (ngx)arrayList.get(n2);
            node2 = (Node)this.bhsc.get(ngx3);
            assert (node2 != null);
            this.aaa(node2, n, ngx3, sFListItemTree);
        }
    }

    private ned aci(Node node) {
        assert (node != null);
        ned ned2 = new ned();
        this.aaa(node, ned2);
        Node node2 = lrq.aad("SFBooleanAction", node);
        boolean bl = lrq.abf(node2);
        ned2.bou(bl);
        node2 = lrq.aad("SFDefaultAxisValue", node);
        float f = lrq.aba(node2);
        ned2.axu(f);
        node2 = lrq.aad("SFTriggerOnActionStart", node);
        boolean bl2 = lrq.abf(node2);
        ned2.bov(bl2);
        node2 = lrq.aad("SFTriggerOnActionStop", node);
        boolean bl3 = lrq.abf(node2);
        ned2.bow(bl3);
        node2 = lrq.aad("SFInputTimerLength", node);
        double d = lrq.abc(node2);
        if (d < 0.0 && d != -2.0 && d != -3.0) {
            throw new aci("Node 'SFInputTimerLength' has invalid value.");
        }
        if (!(d != -3.0 || bl2 && bl3)) {
            throw new aci("Action has infinite togglable inputtimer, so it must be triggered both on start and on stop.");
        }
        ned2.aik(d);
        node2 = lrq.aad("SFRepeatAction", node);
        boolean bl4 = lrq.abf(node2);
        ned2.box(bl4);
        return ned2;
    }

    private nfl acj(Node node) {
        List list;
        String string;
        int n;
        assert (node != null) : "ItemNode is null!";
        nfl nfl2 = new nfl();
        Node node2 = lrq.aad("SFName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        nfl2.setName(string2);
        if (string2.equalsIgnoreCase("Effect")) {
            nfl2.setType(0);
        } else {
            n = SFAttributeTypes.ace(string2);
            if (n <= 0) {
                throw new aci("EffectName '" + string2 + "' is invalid.");
            }
            nfl2.setType(n);
        }
        node2 = lrq.aad("SFChildOrder", node);
        n = lrq.abd(node2);
        if (n < 0) {
            throw new aci("Node 'SFChildOrder' has invalid value.");
        }
        nfl2.dxg(n);
        node2 = lrq.aaa("SFProtectionName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFProtectionName' has invalid value for effect '" + nfl2.getName() + "'");
        }
        if (nfl2.getType() > 0) {
            int n2 = SFAttributeTypes.ace(string3);
            if (n2 > 0) {
                nfl2.dwu(n2);
            } else {
                throw new aci("Node 'SFProtectionName' has invalid value for effect '" + nfl2.getName() + "'");
            }
        }
        if ((SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.bpmh == 20) && (string = lrq.aay(node2 = lrq.aad("SFEffectIcon", node))) != null && !string.trim().equals("")) {
            nfl2.bqy(string);
            nfl2.aaa(new nkh(SFDarkfallConfig.bpym, string));
        }
        if ((list = lrq.aac("SFAttributeAlteration", node)) != null && list.size() > 0) {
            neh[] nehArray = new neh[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                Node node3 = (Node)list.get(i);
                try {
                    nehArray[i] = new neh();
                    node2 = lrq.aad("SFAttributeName", node3);
                    nehArray[i].AttributeType = this.bhsb.ahl(node2);
                    node2 = lrq.aad("SFMagnitudeFraction", node3);
                    nehArray[i].bopc = lrq.aba(node2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of AttributeAlteration " + i + " for effect '" + string2 + "' failed.", acf2);
                }
            }
            nfl2.aaa(nehArray);
        }
        return nfl2;
    }

    private nfy ack(Node node) {
        assert (node != null) : "ItemNode is null!";
        nfy nfy2 = new nfy();
        this.aaa(node, nfy2);
        return nfy2;
    }

    private nht acl(Node node) {
        assert (node != null) : "ItemNode is null!";
        nht nht2 = new nht();
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        int n = bbi.agj(string);
        if (n <= 0) {
            throw new aci("ObjectName '" + string + "' is invalid.");
        }
        nht2.setName(string);
        nht2.setType(n);
        return nht2;
    }

    private njb acm(Node node) {
        assert (node != null);
        njb njb2 = new njb();
        this.aaa(node, (ngx)njb2);
        try {
            String string;
            String string2;
            String string3;
            Node node2 = lrq.aad("SFIconFileName", node);
            String string4 = lrq.aay(node2);
            if (string4 == null || string4.trim().equals("")) {
                throw new aci("Node 'SFIconFileName' contains invalid value for resource '" + njb2.getName() + "'");
            }
            njb2.bqy(string4);
            if (string4.equalsIgnoreCase("NULL")) {
                njb2.aaa(bhsa);
                assert (njb2.fja() != null);
            } else if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.bpmh == 20) {
                try {
                    boolean bl = this.aaa(string4, njb2);
                    if (!bl) {
                        throw new aci("Could not create icon SFTexture for resource '" + njb2.getName() + "'");
                    }
                }
                catch (Exception exception) {
                    throw new acf("Creation of icon SFTexture for resource '" + njb2.getName() + " failed.", exception);
                }
                assert (njb2.fja() != null);
            }
            if ((string3 = lrq.aay(node2 = lrq.aad("SFTargetingIconFileName", node))) == null || string3.trim().equals("")) {
                throw new aci("Node 'SFTargetingIconFileName' contains invalid value for resource '" + njb2.getName() + "'");
            }
            if (string3.equalsIgnoreCase("NULL")) {
                string3 = null;
            } else {
                njb2.bss(string3);
                njb2.aal(new nkh(SFDarkfallConfig.bpyw.W, SFDarkfallConfig.bpyw.H, string3));
            }
            node2 = lrq.aad("SFMeshFileName", node);
            String string5 = lrq.aay(node2);
            if (string5 == null || string5.trim().equals("")) {
                throw new aci("Node 'SFMeshFileName' contains invalid value for resource '" + njb2.getName() + "'");
            }
            if (string5.equalsIgnoreCase("NULL")) {
                string5 = bhsj;
            }
            njb2.ata(string5);
            node2 = lrq.aad("SFActivatableActionName", node);
            String string6 = lrq.aay(node2);
            if (string6 == null || string6.trim().equals("")) {
                throw new aci("Node 'SFActivatableActionName' contains invalid value for resource '" + njb2.getName() + "'");
            }
            SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions = SFInventoryConstants$ActivatableActions.getActivatableAction(string6);
            if (sFInventoryConstants$ActivatableActions == null) {
                throw new aci("ActivatableActionName '" + string6 + "' is invalid for resource '" + njb2.getName() + "'");
            }
            njb2.aaa(sFInventoryConstants$ActivatableActions);
            node2 = lrq.aaa("SFAlternateActionName", node);
            if (node2 != null && (string2 = lrq.aay(node2)) != null && !string2.equals("")) {
                SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions2 = SFInventoryConstants$ActivatableActions.getActivatableAction(string2);
                njb2.aab(sFInventoryConstants$ActivatableActions2);
            }
            node2 = lrq.aad("SFHasResourceFile", node);
            boolean bl = lrq.abf(node2);
            njb2.bph(bl);
            node2 = lrq.aad("SFStackable", node);
            boolean bl2 = lrq.abf(node2);
            njb2.bpi(bl2);
            node2 = lrq.aaa("SFConfirmOnTrash", node);
            if (node2 != null) {
                njb2.bvs(lrq.abf(node2));
            }
            if ((string = lrq.aay(node2 = lrq.aad("SFLayerName", node))) == null || string.trim().equals("")) {
                throw new aci("Node 'SFLayerName' contains invalid value for resource " + njb2.getName());
            }
            SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string);
            if (sFPaperdollConstants$LayerTypes == null) {
                throw new aci("LayerName '" + string + "' is invalid for resource '" + njb2.getName() + "'");
            }
            njb2.aac(sFPaperdollConstants$LayerTypes);
            node2 = lrq.aad("SFBaseCostValue", node);
            float f = lrq.aba(node2);
            if (f < 0.0f) {
                throw new aci("BaseCostValue is invalid.");
            }
            njb2.ayd(f);
        }
        catch (acf acf2) {
            throw new acf("Parsing of nodes for resource '" + njb2.getName() + "' failed.", acf2);
        }
        return njb2;
    }

    private ngx acn(Node node) {
        assert (node != null);
        njq njq2 = new njq();
        this.aaa(node, njq2);
        try {
            Node node2 = lrq.aad("SFShowInGui", node);
            boolean bl = lrq.abf(node2);
            njq2.bpj(bl);
            if (!SFDarkfallConfig.sal() || 12 == SFDarkfallConfig.bpmh) {
                node2 = lrq.aad("SFIconDimension", node);
                SFSize sFSize = lrq.abb(node2);
                if (sFSize == null) {
                    throw new aci("Node 'SFIconDimension' has invalid value for skill " + njq2.getName());
                }
                node2 = lrq.aad("SFIconFileName", node);
                String string = lrq.aay(node2);
                njq2.aaa(new nkh(sFSize.W, sFSize.H, string));
            }
            node2 = lrq.aad("SFActivatable", node);
            boolean bl2 = lrq.abf(node2);
            njq2.bpk(bl2);
            node2 = lrq.aad("SFDeselectAfterUse", node);
            boolean bl3 = lrq.abf(node2);
            njq2.bpl(bl3);
            node2 = lrq.aad("SFCategoryName", node);
            String string = lrq.aay(node2);
            if (string == null || string.trim().equals("")) {
                throw new aci("Node 'SFCategoryName' has invalid value.");
            }
            SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes = SFSkillConstants$MagicSkillCategoryTypes.getCategoryType(string);
            if (sFSkillConstants$MagicSkillCategoryTypes == null) {
                throw new aci("CategoryName '" + string + "' is invalid.");
            }
            njq2.aaa(sFSkillConstants$MagicSkillCategoryTypes);
            node2 = lrq.aad("SFModeName", node);
            String string2 = lrq.aay(node2);
            if (string2 == null || string2.trim().equals("")) {
                throw new aci("Node 'SFModeName' has invalid value.");
            }
            SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = SFSkillConstants$MagicSkillModeTypes.getModeType(string2);
            if (sFSkillConstants$MagicSkillModeTypes == null) {
                throw new aci("ModeName '" + string2 + "' is invalid.");
            }
            njq2.aab(sFSkillConstants$MagicSkillModeTypes);
            node2 = lrq.aad("SFEffectImmunity", node);
            float f = lrq.aba(node2);
            if (f < 0.0f) {
                throw new aci("EffectImmunity is invalid.");
            }
            njq2.aye(f);
            node2 = lrq.aad("SFDisableParry", node);
            boolean bl4 = lrq.abf(node2);
            njq2.bpm(bl4);
            node2 = lrq.aaa("SFKickable", node);
            njq2.caw(node2 == null || lrq.abf(node2));
            List list = lrq.aac("SFResistanceInfo", node);
            if (list == null || list.isEmpty()) {
                return njq2;
            }
            boolean bl5 = false;
            boolean bl6 = false;
            dmy[] dmyArray = new dmy[list.size()];
            int n = dmyArray.length;
            for (int i = 0; i < n; ++i) {
                float f2;
                Node node3 = (Node)list.get(i);
                node2 = lrq.aad("SFResistanceName", node3);
                String string3 = lrq.aay(node2);
                if (string3 == null || string3.trim().equals("")) {
                    throw new aci("Node 'SFResistanceName' has invalid value.");
                }
                int n2 = dmy.arg(string3);
                if (n2 <= 0) {
                    throw new aci("ResistanceName '" + string3 + "' is invalid.");
                }
                node2 = lrq.aad("SFResistanceAttributeName", node3);
                int n3 = this.aco(node2);
                if (n3 == 0) {
                    throw new aci("Node 'SFResistanceAttributeName' has invalid value.");
                }
                node2 = lrq.aad("SFResistanceMaxValue", node3);
                float f3 = lrq.aba(node2);
                if (f3 < (f2 = lrq.aba(node2 = lrq.aad("SFResistanceMinValue", node3)))) {
                    throw new aci("ResistanceMaxValue < ResistanceMinValue.");
                }
                dmyArray[i] = new dmy();
                dmyArray[i].xpw = n2;
                dmyArray[i].AttributeType = n3;
                dmyArray[i].gnw = f3;
                dmyArray[i].hbl = f2;
                if (dmyArray[i].xpw == 2) {
                    bl5 = true;
                    if (!bl6) continue;
                    throw new aci("Skill '" + njq2.getName() + "' contains resistanceinfo for both Equal and Magnitude.");
                }
                if (dmyArray[i].xpw != 3) continue;
                bl6 = true;
                if (!bl5) continue;
                throw new aci("Skill '" + njq2.getName() + "' contains resistanceinfo for both Equal and Magnitude.");
            }
            njq2.aaa(dmyArray);
        }
        catch (acf acf2) {
            throw new acf("Parsing of nodes for skill '" + njq2.getName() + "' failed.", acf2);
        }
        return njq2;
    }

    private void aaa(Node node, ngx ngx2) {
        int n;
        assert (node != null);
        assert (ngx2 != null);
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        ngx2.setName(string);
        node2 = lrq.aaa("SFDisplayName", node);
        if (node2 != null) {
            string = lrq.aay(node2);
            ngx2.setDisplayName(string);
        }
        if ((n = lrq.abd(node2 = lrq.aad("SFValue", node))) < 0) {
            throw new aci("Node 'SFValue' has invalid value.");
        }
        ngx2.setType(n);
        node2 = lrq.aad("SFChildOrder", node);
        int n2 = lrq.abd(node2);
        if (n2 < 0) {
            throw new aci("Node 'SFChildOrder' has invalid value.");
        }
        ngx2.dxg(n2);
        node2 = lrq.aad("SFDescription", node);
        String string2 = lrq.aay(node2);
        if (string2 == null) {
            string2 = "";
        }
        ngx2.abg(string2);
    }

    private int aco(Node node) {
        assert (node != null);
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        try {
            int n = this.bhsb.ahl(node);
            return n;
        }
        catch (ach ach2) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.", ach2);
        }
    }

    private boolean aaa(String string, njb njb2) {
        SFRectangle sFRectangle;
        SFRectangle sFRectangle2;
        nei nei2;
        if (string == null || string.trim().equals("")) {
            return false;
        }
        int n = string.lastIndexOf(47);
        if (n == -1) {
            n = string.lastIndexOf(92);
        }
        n = n == -1 ? 0 : ++n;
        int n2 = string.length() - bhry.length();
        if (!(n2 >= 0 && string.substring(n2).equals(bhry) || (n2 = string.length() - bhrz.length()) >= 0 && string.substring(n2).equals(bhrz))) {
            n2 = -1;
        }
        if (n2 < 0) {
            return false;
        }
        String string2 = string.substring(n, n2);
        if (!SFResourceConstants.aqi(string2)) {
            njb2.aaa(new nkh(32, 32, string));
            njb2.aab(SFDarkfallConfig.san());
            SFRectangle sFRectangle3 = new SFRectangle(0, 0, 32, 32);
            njb2.aas(sFRectangle3);
            njb2.aat(sFRectangle3);
            return true;
        }
        String string3 = "bitmap/" + string2 + "_s.bmp";
        try {
            nei2 = nlf.bti(string3);
        }
        catch (FileNotFoundException fileNotFoundException) {
            nei2 = null;
        }
        catch (Exception exception) {
            nei2 = null;
        }
        if (nei2 == null) {
            nei2 = SFDarkfallConfig.san();
            sFRectangle2 = bhsk;
            sFRectangle = bhsk;
        } else {
            sFRectangle2 = this.aaa(nei2);
            sFRectangle = this.aaa(nei2, sFRectangle2);
        }
        njb2.aaa(new nkh(nei2.ovt(), nei2.ovu(), string, true, true));
        njb2.aab(nei2);
        njb2.aas(sFRectangle2);
        njb2.aat(sFRectangle);
        return true;
    }

    private SFRectangle aaa(nei nei2) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5 = nei2.ovt() / 2;
        int n6 = nei2.ovu() / 2;
        int n7 = 0;
        for (n4 = 0; n4 < n6 && (n7 = nei2.aby(n4, false)) >= nei2.ovt(); ++n4) {
        }
        int n8 = 0;
        for (n3 = nei2.ovu() - 1; n3 >= n6 && (n8 = nei2.aby(n3, false)) >= nei2.ovt(); --n3) {
        }
        int n9 = 0;
        for (n2 = 0; n2 < n5 && (n9 = nei2.abz(n2, false)) >= nei2.ovu(); ++n2) {
        }
        int n10 = 0;
        for (n = nei2.ovt() - 1; n >= n5 && (n10 = nei2.abz(n, false)) >= nei2.ovu(); --n) {
        }
        this.aaa(nei2, n7, n4);
        this.aaa(nei2, n8, n3);
        this.aaa(nei2, n2, n9);
        this.aaa(nei2, n, n10);
        return new SFRectangle(n2, n4, n - n2, n3 - n4);
    }

    private SFRectangle aaa(nei nei2, SFRectangle sFRectangle) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5 = nei2.ovt() / 2;
        int n6 = nei2.ovu() / 2;
        for (n4 = sFRectangle.Y; n4 < n6 && nei2.aby(n4, false) >= nei2.ovt(); ++n4) {
        }
        for (n3 = sFRectangle.getY2(); n3 >= n6 && nei2.aby(n3, false) >= nei2.ovt(); --n3) {
        }
        for (n2 = sFRectangle.X; n2 < n5 && nei2.abz(n2, false) >= nei2.ovu(); ++n2) {
        }
        for (n = sFRectangle.getX2(); n >= n5 && nei2.abz(n, false) >= nei2.ovu(); --n) {
        }
        return new SFRectangle(n2, n4, n - n2, n3 - n4);
    }

    private void aaa(nei nei2, int n, int n2) {
        if (n >= nei2.ovt() || n2 >= nei2.ovu()) {
            return;
        }
        if (!this.aab(nei2, n - 1, n2)) {
            return;
        }
        if (!this.aab(nei2, n + 1, n2)) {
            return;
        }
        if (!this.aab(nei2, n, n2 - 1)) {
            return;
        }
        if (!this.aab(nei2, n, n2 + 1)) {
            return;
        }
        nei2.aai(n, n2, true);
    }

    private boolean aab(nei nei2, int n, int n2) {
        if (n < 0 || n >= nei2.ovt()) {
            return true;
        }
        if (n2 < 0 || n2 >= nei2.ovu()) {
            return true;
        }
        return nei2.ajn(n, n2);
    }
}

