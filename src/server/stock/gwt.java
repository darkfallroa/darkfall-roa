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
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class gwt {
    private static final String hLt = ".dds";
    private static final String hLu = ".bmp";
    private static final lzk hLv = new lzk(32, 32, "gui/resources/doom_01.dds");
    private final kkn sh = new kkn();
    private final Map eHx = kvs.cgz();
    private final List hLw = kvs.Il(100);
    private final List hLx = kvs.Il(100);
    private final List hLy = kvs.Il(100);
    private final int AttributeType = 1616;
    private final dux ResourceTree = hsj.bvJ();
    private Set hLz;
    private static String hLA = null;
    private static final SFRectangle hLB = new SFRectangle(0, 0, 32, 32);
    private static final boolean hLC = false;
    private static final boolean hLD = true;

    public void xU(int n2) {
        if (n2 <= 0) {
            return;
        }
        int n3 = lft.JE(n2);
        if (n3 <= 0) {
            return;
        }
        dux dux2 = hsj.bvJ();
        cex cex2 = (cex)dux2.pi(lft.kZT);
        assert (cex2 != null);
        this.a(cex2, dux2, n3);
    }

    private void a(cex cex2, dux dux2, int n2) {
        cex cex3 = (cex)dux2.d(cex2);
        while (cex3 != null) {
            if (cex3.getType() != lft.lcu && cex3.getType() != lft.laG && cex3.getType() != lft.kZX) {
                this.a(cex3, n2);
                this.a(cex3, dux2, n2);
            }
            cex3 = (cex)dux2.e(cex3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(cex cex2, int n2) {
        lzk lzk2 = cex2.kS();
        if (lzk2 == null) {
            return;
        }
        String string = lzk2.Name.replaceAll("//", "/");
        if (string.equalsIgnoreCase("gui/resources/doom_01.dds")) {
            return;
        }
        if (string.equalsIgnoreCase("gui/resources/doom_01.dds")) {
            return;
        }
        if (!string.endsWith(hLt)) {
            return;
        }
        String string2 = lft.e(n2, cex2.getType(), string);
        if (string2 == null) {
            return;
        }
        if (lzk2.Name.equals(string2)) {
            return;
        }
        try {
            boolean bl2 = this.a(string2, cex2);
            if (bl2) return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void lc(String string) {
        this.a(string, new hhc(0, 1, 0), 1, hsj.bvF());
        this.eHx.clear();
        crm.iu();
        crm.aiW();
    }

    public void ld(String string) {
        this.a(string, new hhc(0, 1, 0), 2, hsj.bvG());
        this.eHx.clear();
        mk.iu();
    }

    public void le(String string) {
        this.a(string, new hhc(0, 1, 0), 3, hsj.bvH());
        this.eHx.clear();
        lmr.iu();
    }

    public void lf(String string) {
        this.a(string, new hhc(0, 1, 0), 4, hsj.bvI());
        this.eHx.clear();
    }

    public void lg(String string) {
        if (hLA == null) {
            hLA = "mesh_of_doom.xml";
        }
        this.a(string, new hhc(0, 1, 0), 5, hsj.bvJ());
        this.eHx.clear();
        lft.iu();
    }

    public void a(String string, dux dux2) {
        if (hLA == null) {
            hLA = "mesh_of_doom.xml";
        } else if (dux2 == null) {
            return;
        }
        dux2.clear();
        this.a(string, new hhc(0, 1, 0), 5, dux2);
        this.eHx.clear();
    }

    public void lh(String string) {
        this.a(string, new hhc(0, 1, 0), 6, hsj.bvK());
        this.eHx.clear();
        arc.Cf().initialize();
        if (hip.ieO != 20) {
            djw.aqq();
        }
    }

    private void a(String string, hhc hhc2, int n2, dux dux2) {
        if (!kqo.qG(string)) {
            return;
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, hhc2);
            NodeList nodeList = document.getElementsByTagName("SFListItems");
            Node node = null;
            try {
                node = nodeList.item(0);
            }
            catch (Throwable throwable) {
                throw new ely("Node SFListItems was not found.");
            }
            this.a(node, n2, dux2);
        }
        catch (Exception exception) {
            throw new haf("Parsing of file '" + string + "' to load " + dux2.awe() + " failed.", exception);
        }
    }

    private void a(Node node, int n2, dux dux2) {
        assert (node != null) : "RootNode is null!";
        assert (dux2 != null) : "Tree is null!";
        fcv fcv2 = null;
        try {
            Node node2 = jqv.i("SFListItem", node);
            switch (n2) {
                case 1: {
                    fcv2 = this.bW(node2);
                    break;
                }
                case 2: {
                    fcv2 = this.bX(node2);
                    break;
                }
                case 3: {
                    fcv2 = this.bY(node2);
                    break;
                }
                case 4: {
                    fcv2 = this.bZ(node2);
                    break;
                }
                case 5: {
                    fcv2 = this.ca(node2);
                    break;
                }
                case 6: {
                    fcv2 = this.cb(node2);
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            dux2.a(null, fcv2, null);
            this.a(node2, n2, fcv2, dux2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of node failed: " + fcv2 + ". ListItemType=" + n2, iyg2);
        }
    }

    private void a(Node node, int n2, fcv fcv2, dux dux2) {
        int n3;
        assert (node != null) : "ItemNode is null!";
        assert (fcv2 != null) : "ParentItem is null!";
        assert (dux2 != null) : "Tree is null!";
        List list = jqv.h("SFListItem", node);
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = kvs.Il(list.size());
        Node node2 = null;
        fcv fcv3 = null;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            node2 = (Node)list.get(i2);
            assert (node2 != null) : "ChildItemNode is null!";
            try {
                fcv3 = null;
                switch (n2) {
                    case 2: {
                        fcv3 = this.bX(node2);
                        break;
                    }
                    case 1: {
                        fcv3 = this.bW(node2);
                        break;
                    }
                    case 3: {
                        fcv3 = this.bY(node2);
                        break;
                    }
                    case 4: {
                        fcv3 = this.bZ(node2);
                        break;
                    }
                    case 5: {
                        fcv3 = this.ca(node2);
                        break;
                    }
                    case 6: {
                        fcv3 = this.cb(node2);
                        break;
                    }
                    default: {
                        assert (false);
                        break;
                    }
                }
            }
            catch (iyg iyg2) {
                if (fcv3 == null) {
                    throw new iyg("Parsing of childnode " + i2 + " for node '" + fcv2.getName() + "' failed.", iyg2);
                }
                throw new iyg("Parsing of node failed: " + fcv3 + ". ListItemType=" + n2, iyg2);
            }
            assert (fcv3 != null) : "ChildItem is null!";
            arrayList.add(fcv3);
            this.eHx.put(fcv3, node2);
        }
        Collections.sort(arrayList);
        fcv fcv4 = null;
        for (n3 = arrayList.size() - 1; n3 >= 0; --n3) {
            fcv3 = (fcv)arrayList.get(n3);
            fcv4 = n3 == arrayList.size() - 1 ? null : (fcv)arrayList.get(n3 + 1);
            dux2.a(fcv2, fcv3, fcv4);
        }
        for (n3 = 0; n3 < arrayList.size(); ++n3) {
            fcv3 = (fcv)arrayList.get(n3);
            node2 = (Node)this.eHx.get(fcv3);
            assert (node2 != null);
            this.a(node2, n2, fcv3, dux2);
        }
    }

    private fdk bW(Node node) {
        assert (node != null);
        fdk fdk2 = new fdk();
        this.a(node, fdk2);
        Node node2 = jqv.i("SFBooleanAction", node);
        boolean bl2 = jqv.dQ(node2);
        fdk2.ix(bl2);
        node2 = jqv.i("SFDefaultAxisValue", node);
        float f2 = jqv.dL(node2);
        fdk2.gc(f2);
        node2 = jqv.i("SFTriggerOnActionStart", node);
        boolean bl3 = jqv.dQ(node2);
        fdk2.iy(bl3);
        node2 = jqv.i("SFTriggerOnActionStop", node);
        boolean bl4 = jqv.dQ(node2);
        fdk2.iz(bl4);
        node2 = jqv.i("SFInputTimerLength", node);
        double d2 = jqv.dN(node2);
        if (d2 < 0.0 && d2 != -2.0 && d2 != -3.0) {
            throw new fwd("Node 'SFInputTimerLength' has invalid value.");
        }
        if (!(d2 != -3.0 || bl3 && bl4)) {
            throw new fwd("Action has infinite togglable inputtimer, so it must be triggered both on start and on stop.");
        }
        fdk2.av(d2);
        node2 = jqv.i("SFRepeatAction", node);
        boolean bl5 = jqv.dQ(node2);
        fdk2.iA(bl5);
        return fdk2;
    }

    private bei bX(Node node) {
        List list;
        String string;
        int n2;
        assert (node != null) : "ItemNode is null!";
        bei bei2 = new bei();
        Node node2 = jqv.i("SFName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        bei2.setName(string2);
        if (string2.equalsIgnoreCase("Effect")) {
            bei2.setType(0);
        } else {
            n2 = nc.ai(string2);
            if (n2 <= 0) {
                throw new fwd("EffectName '" + string2 + "' is invalid.");
            }
            bei2.setType(n2);
        }
        node2 = jqv.i("SFChildOrder", node);
        n2 = jqv.dO(node2);
        if (n2 < 0) {
            throw new fwd("Node 'SFChildOrder' has invalid value.");
        }
        bei2.sC(n2);
        node2 = jqv.f("SFProtectionName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFProtectionName' has invalid value for effect '" + bei2.getName() + "'");
        }
        if (bei2.getType() > 0) {
            int n3 = nc.ai(string3);
            if (n3 > 0) {
                bei2.hi(n3);
            } else {
                throw new fwd("Node 'SFProtectionName' has invalid value for effect '" + bei2.getName() + "'");
            }
        }
        if ((hip.bqz() || hip.bqA() || hip.ieO == 20) && (string = jqv.dJ(node2 = jqv.i("SFEffectIcon", node))) != null && !string.trim().equals("")) {
            bei2.dF(string);
            bei2.b(new lzk(hip.ikj, string));
        }
        if ((list = jqv.h("SFAttributeAlteration", node)) != null && list.size() > 0) {
            abm[] abmArray = new abm[list.size()];
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Node node3 = (Node)list.get(i2);
                try {
                    abmArray[i2] = new abm();
                    node2 = jqv.i("SFAttributeName", node3);
                    abmArray[i2].AttributeType = this.sh.bP(node2);
                    node2 = jqv.i("SFMagnitudeFraction", node3);
                    abmArray[i2].ado = jqv.dL(node2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of AttributeAlteration " + i2 + " for effect '" + string2 + "' failed.", iyg2);
                }
            }
            bei2.a(abmArray);
        }
        return bei2;
    }

    private kwd bY(Node node) {
        assert (node != null) : "ItemNode is null!";
        kwd kwd2 = new kwd();
        this.a(node, kwd2);
        return kwd2;
    }

    private gdj bZ(Node node) {
        assert (node != null) : "ItemNode is null!";
        gdj gdj2 = new gdj();
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        int n2 = kiv.aB(string);
        if (n2 <= 0) {
            throw new fwd("ObjectName '" + string + "' is invalid.");
        }
        gdj2.setName(string);
        gdj2.setType(n2);
        return gdj2;
    }

    private cex ca(Node node) {
        assert (node != null);
        cex cex2 = new cex();
        this.a(node, (fcv)cex2);
        try {
            String string;
            Node node2 = jqv.i("SFIconFileName", node);
            String string2 = jqv.dJ(node2);
            if (string2 == null || string2.trim().equals("")) {
                throw new fwd("Node 'SFIconFileName' contains invalid value for resource '" + cex2.getName() + "'");
            }
            cex2.dF(string2);
            if (string2.equalsIgnoreCase("NULL")) {
                cex2.b(hLv);
                assert (cex2.kS() != null);
            } else if (hip.bqz() || hip.bqA() || hip.ieO == 20) {
                try {
                    boolean bl2 = this.a(string2, cex2);
                    if (!bl2) {
                        throw new fwd("Could not create icon SFTexture for resource '" + cex2.getName() + "'");
                    }
                }
                catch (Exception exception) {
                    throw new iyg("Creation of icon SFTexture for resource '" + cex2.getName() + " failed.", exception);
                }
                assert (cex2.kS() != null);
            }
            if ((string = jqv.dJ(node2 = jqv.i("SFTargetingIconFileName", node))) == null || string.trim().equals("")) {
                throw new fwd("Node 'SFTargetingIconFileName' contains invalid value for resource '" + cex2.getName() + "'");
            }
            if (string.equalsIgnoreCase("NULL")) {
                string = null;
            } else {
                cex2.fg(string);
                cex2.c(new lzk(hip.ikt.W, hip.ikt.H, string));
            }
            node2 = jqv.i("SFMeshFileName", node);
            String string3 = jqv.dJ(node2);
            if (string3 == null || string3.trim().equals("")) {
                throw new fwd("Node 'SFMeshFileName' contains invalid value for resource '" + cex2.getName() + "'");
            }
            if (string3.equalsIgnoreCase("NULL")) {
                string3 = hLA;
            }
            cex2.o(string3);
            node2 = jqv.i("SFActivatableActionName", node);
            String string4 = jqv.dJ(node2);
            if (string4 == null || string4.trim().equals("")) {
                throw new fwd("Node 'SFActivatableActionName' contains invalid value for resource '" + cex2.getName() + "'");
            }
            SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions = SFInventoryConstants$ActivatableActions.getActivatableAction(string4);
            if (sFInventoryConstants$ActivatableActions == null) {
                throw new fwd("ActivatableActionName '" + string4 + "' is invalid for resource '" + cex2.getName() + "'");
            }
            cex2.a(sFInventoryConstants$ActivatableActions);
            node2 = jqv.i("SFHasResourceFile", node);
            boolean bl3 = jqv.dQ(node2);
            cex2.eq(bl3);
            node2 = jqv.i("SFStackable", node);
            boolean bl4 = jqv.dQ(node2);
            cex2.er(bl4);
            node2 = jqv.i("SFLayerName", node);
            String string5 = jqv.dJ(node2);
            if (string5 == null || string5.trim().equals("")) {
                throw new fwd("Node 'SFLayerName' contains invalid value for resource " + cex2.getName());
            }
            SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string5);
            if (sFPaperdollConstants$LayerTypes == null) {
                throw new fwd("LayerName '" + string5 + "' is invalid for resource '" + cex2.getName() + "'");
            }
            cex2.a(sFPaperdollConstants$LayerTypes);
            node2 = jqv.i("SFBaseCostValue", node);
            float f2 = jqv.dL(node2);
            if (f2 < 0.0f) {
                throw new fwd("BaseCostValue is invalid.");
            }
            cex2.dy(f2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of nodes for resource '" + cex2.getName() + "' failed.", iyg2);
        }
        return cex2;
    }

    private fcv cb(Node node) {
        assert (node != null);
        big big2 = new big();
        this.a(node, big2);
        try {
            Node node2 = jqv.i("SFShowInGui", node);
            boolean bl2 = jqv.dQ(node2);
            big2.cC(bl2);
            if (!hip.bqD() || 12 == hip.ieO) {
                node2 = jqv.i("SFIconDimension", node);
                SFSize sFSize = jqv.dM(node2);
                if (sFSize == null) {
                    throw new fwd("Node 'SFIconDimension' has invalid value for skill " + big2.getName());
                }
                node2 = jqv.i("SFIconFileName", node);
                String string = jqv.dJ(node2);
                big2.b(new lzk(sFSize.W, sFSize.H, string));
            }
            node2 = jqv.i("SFActivatable", node);
            boolean bl3 = jqv.dQ(node2);
            big2.cD(bl3);
            node2 = jqv.i("SFDeselectAfterUse", node);
            boolean bl4 = jqv.dQ(node2);
            big2.cE(bl4);
            node2 = jqv.i("SFCategoryName", node);
            String string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new fwd("Node 'SFCategoryName' has invalid value.");
            }
            SFSkillConstants$MagicSkillCategoryTypes sFSkillConstants$MagicSkillCategoryTypes = SFSkillConstants$MagicSkillCategoryTypes.getCategoryType(string);
            if (sFSkillConstants$MagicSkillCategoryTypes == null) {
                throw new fwd("CategoryName '" + string + "' is invalid.");
            }
            big2.a(sFSkillConstants$MagicSkillCategoryTypes);
            node2 = jqv.i("SFModeName", node);
            String string2 = jqv.dJ(node2);
            if (string2 == null || string2.trim().equals("")) {
                throw new fwd("Node 'SFModeName' has invalid value.");
            }
            SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = SFSkillConstants$MagicSkillModeTypes.getModeType(string2);
            if (sFSkillConstants$MagicSkillModeTypes == null) {
                throw new fwd("ModeName '" + string2 + "' is invalid.");
            }
            big2.a(sFSkillConstants$MagicSkillModeTypes);
            node2 = jqv.i("SFEffectImmunity", node);
            float f2 = jqv.dL(node2);
            if (f2 < 0.0f) {
                throw new fwd("EffectImmunity is invalid.");
            }
            big2.cp(f2);
            node2 = jqv.i("SFDisableParry", node);
            boolean bl5 = jqv.dQ(node2);
            big2.cF(bl5);
            List list = jqv.h("SFResistanceInfo", node);
            if (list == null || list.isEmpty()) {
                return big2;
            }
            boolean bl6 = false;
            boolean bl7 = false;
            lig[] ligArray = new lig[list.size()];
            int n2 = ligArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                float f3;
                Node node3 = (Node)list.get(i2);
                node2 = jqv.i("SFResistanceName", node3);
                String string3 = jqv.dJ(node2);
                if (string3 == null || string3.trim().equals("")) {
                    throw new fwd("Node 'SFResistanceName' has invalid value.");
                }
                int n3 = lig.rE(string3);
                if (n3 <= 0) {
                    throw new fwd("ResistanceName '" + string3 + "' is invalid.");
                }
                node2 = jqv.i("SFResistanceAttributeName", node3);
                int n4 = this.cc(node2);
                if (n4 == 0) {
                    throw new fwd("Node 'SFResistanceAttributeName' has invalid value.");
                }
                node2 = jqv.i("SFResistanceMaxValue", node3);
                float f4 = jqv.dL(node2);
                if (f4 < (f3 = jqv.dL(node2 = jqv.i("SFResistanceMinValue", node3)))) {
                    throw new fwd("ResistanceMaxValue < ResistanceMinValue.");
                }
                ligArray[i2] = new lig();
                ligArray[i2].lkv = n3;
                ligArray[i2].AttributeType = n4;
                ligArray[i2].akd = f4;
                ligArray[i2].erV = f3;
                if (ligArray[i2].lkv == 2) {
                    bl6 = true;
                    if (!bl7) continue;
                    throw new fwd("Skill '" + big2.getName() + "' contains resistanceinfo for both Equal and Magnitude.");
                }
                if (ligArray[i2].lkv != 3) continue;
                bl7 = true;
                if (!bl6) continue;
                throw new fwd("Skill '" + big2.getName() + "' contains resistanceinfo for both Equal and Magnitude.");
            }
            big2.a(ligArray);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of nodes for skill '" + big2.getName() + "' failed.", iyg2);
        }
        return big2;
    }

    private void a(Node node, fcv fcv2) {
        assert (node != null);
        assert (fcv2 != null);
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        fcv2.setName(string);
        node2 = jqv.i("SFValue", node);
        int n2 = jqv.dO(node2);
        if (n2 < 0) {
            throw new fwd("Node 'SFValue' has invalid value.");
        }
        fcv2.setType(n2);
        node2 = jqv.i("SFChildOrder", node);
        int n3 = jqv.dO(node2);
        if (n3 < 0) {
            throw new fwd("Node 'SFChildOrder' has invalid value.");
        }
        fcv2.sC(n3);
        node2 = jqv.i("SFDescription", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null) {
            string2 = "";
        }
        fcv2.setDescription(string2);
    }

    private int cc(Node node) {
        assert (node != null);
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        try {
            int n2 = this.sh.bP(node);
            return n2;
        }
        catch (cml cml2) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.", cml2);
        }
    }

    private boolean a(String string, cex cex2) {
        SFRectangle sFRectangle;
        SFRectangle sFRectangle2;
        kyi kyi2;
        if (string == null || string.trim().equals("")) {
            return false;
        }
        int n2 = string.lastIndexOf(47);
        if (n2 == -1) {
            n2 = string.lastIndexOf(92);
        }
        n2 = n2 == -1 ? 0 : ++n2;
        int n3 = string.length() - hLt.length();
        if (!(n3 >= 0 && string.substring(n3).equals(hLt) || (n3 = string.length() - hLu.length()) >= 0 && string.substring(n3).equals(hLu))) {
            n3 = -1;
        }
        if (n3 < 0) {
            return false;
        }
        String string2 = string.substring(n2, n3);
        if (!lft.rA(string2)) {
            cex2.b(new lzk(32, 32, string));
            cex2.a(hip.bqF());
            SFRectangle sFRectangle3 = new SFRectangle(0, 0, 32, 32);
            cex2.e(sFRectangle3);
            cex2.f(sFRectangle3);
            return true;
        }
        String string3 = "bitmap/" + string2 + "_s.bmp";
        try {
            kyi2 = ayv.df(string3);
        }
        catch (FileNotFoundException fileNotFoundException) {
            kyi2 = null;
        }
        catch (Exception exception) {
            kyi2 = null;
        }
        if (kyi2 == null) {
            kyi2 = hip.bqF();
            sFRectangle2 = hLB;
            sFRectangle = hLB;
        } else {
            sFRectangle2 = this.b(kyi2);
            sFRectangle = this.a(kyi2, sFRectangle2);
        }
        cex2.b(new lzk(kyi2.getWidth(), kyi2.getHeight(), string));
        cex2.a(kyi2);
        cex2.e(sFRectangle2);
        cex2.f(sFRectangle);
        return true;
    }

    private SFRectangle b(kyi kyi2) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6 = kyi2.getWidth() / 2;
        int n7 = kyi2.getHeight() / 2;
        int n8 = 0;
        for (n5 = 0; n5 < n7 && (n8 = kyi2.R(n5, false)) >= kyi2.getWidth(); ++n5) {
        }
        int n9 = 0;
        for (n4 = kyi2.getHeight() - 1; n4 >= n7 && (n9 = kyi2.R(n4, false)) >= kyi2.getWidth(); --n4) {
        }
        int n10 = 0;
        for (n3 = 0; n3 < n6 && (n10 = kyi2.S(n3, false)) >= kyi2.getHeight(); ++n3) {
        }
        int n11 = 0;
        for (n2 = kyi2.getWidth() - 1; n2 >= n6 && (n11 = kyi2.S(n2, false)) >= kyi2.getHeight(); --n2) {
        }
        this.a(kyi2, n8, n5);
        this.a(kyi2, n9, n4);
        this.a(kyi2, n3, n10);
        this.a(kyi2, n2, n11);
        return new SFRectangle(n3, n5, n2 - n3, n4 - n5);
    }

    private SFRectangle a(kyi kyi2, SFRectangle sFRectangle) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6 = kyi2.getWidth() / 2;
        int n7 = kyi2.getHeight() / 2;
        for (n5 = sFRectangle.Y; n5 < n7 && kyi2.R(n5, false) >= kyi2.getWidth(); ++n5) {
        }
        for (n4 = sFRectangle.getY2(); n4 >= n7 && kyi2.R(n4, false) >= kyi2.getWidth(); --n4) {
        }
        for (n3 = sFRectangle.X; n3 < n6 && kyi2.S(n3, false) >= kyi2.getHeight(); ++n3) {
        }
        for (n2 = sFRectangle.getX2(); n2 >= n6 && kyi2.S(n2, false) >= kyi2.getHeight(); --n2) {
        }
        return new SFRectangle(n3, n5, n2 - n3, n4 - n5);
    }

    private void a(kyi kyi2, int n2, int n3) {
        if (n2 >= kyi2.getWidth() || n3 >= kyi2.getHeight()) {
            return;
        }
        if (!this.b(kyi2, n2 - 1, n3)) {
            return;
        }
        if (!this.b(kyi2, n2 + 1, n3)) {
            return;
        }
        if (!this.b(kyi2, n2, n3 - 1)) {
            return;
        }
        if (!this.b(kyi2, n2, n3 + 1)) {
            return;
        }
        kyi2.d(n2, n3, true);
    }

    private boolean b(kyi kyi2, int n2, int n3) {
        if (n2 < 0 || n2 >= kyi2.getWidth()) {
            return true;
        }
        if (n3 < 0 || n3 >= kyi2.getHeight()) {
            return true;
        }
        return kyi2.aA(n2, n3);
    }
}

