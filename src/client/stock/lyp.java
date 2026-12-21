// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo;
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo$NaturalMissileTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class lyp {
    public static final nmk bipv = new nmk(0, 1, 0);

    public void bkt(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bipv);
            NodeList nodeList = document.getElementsByTagName("SFMissileInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sch();
            Map map3 = SFGamelogicInfo.sci();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                cku cku2 = null;
                try {
                    cku2 = this.alg(nodeList.item(i));
                    if (!cku2.bet(3)) {
                        throw new acf("No specialeffect defined for missilestate '" + ckt.bes(3) + "'");
                    }
                    ckv ckv2 = new ckv(cku2.aod(), cku2.getResourceType());
                    if (map2.containsKey(ckv2)) {
                        throw new acf("A missileinfo with missileinfokey " + String.valueOf(ckv2) + " already exists.");
                    }
                    if (map3.containsKey(cku2.getName())) {
                        throw new acf("A missileinfo with MissileInfoName='" + cku2.getName() + "' already exists.");
                    }
                    Integer n = new Integer(cku2.getType());
                    if (map3.containsKey(n)) {
                        throw new acf("A missileinfo with MissileInfoType=" + cku2.getType() + " already exists.");
                    }
                    map2.put(ckv2, cku2);
                    map3.put(cku2.getName(), cku2);
                    map3.put(n, cku2);
                    continue;
                }
                catch (acf acf2) {
                    if (cku2 != null && cku2.getName() != null) {
                        throw new acf("Parsing of missileinfo '" + cku2.getName() + "' failed.", acf2);
                    }
                    throw new acf("Parsing of missileinfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private cku alg(Node node) {
        Node node2 = lrq.aad("SFName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFName' has invalid value.");
        }
        node2 = lrq.aad("SFType", node);
        int n = lrq.abd(node2);
        if (n <= 0) {
            throw new aci("Node 'SFType' has invalid value.");
        }
        try {
            ckz[] ckzArray;
            node2 = lrq.aad("SFSkillName", node);
            int n2 = lyt.alm(node2);
            if (n2 < 0) {
                throw new aci("Node 'SFSkillName' has invalid value.");
            }
            node2 = lrq.aad("SFResourceName", node);
            int n3 = lxn.aix(node2);
            if (n3 < 0) {
                throw new aci("Node 'SFResourceName' has invalid value.");
            }
            node2 = lrq.aad("SFRotateObject", node);
            boolean bl = lrq.abf(node2);
            node2 = lrq.aad("SFUsePhysicsVelocityAutoTimer", node);
            boolean bl2 = lrq.abf(node2);
            node2 = lrq.aad("SFLineLength", node);
            float f = lrq.aba(node2);
            if (f <= 0.0f) {
                throw new aci("Node 'SFLineLength' has invalid value.");
            }
            node2 = lrq.aad("SFUnitAdvancePerSecond", node);
            float f2 = lrq.aba(node2);
            if (f2 < 0.0f) {
                throw new aci("Node 'SFUnitAdvancePerSecond' has invalid value.");
            }
            if (!bl2 && f2 == 0.0f) {
                throw new aci("UnitAdvancePerSecond must be > 0.0f if not using PhysicsVelocityAutoTimer.");
            }
            node2 = lrq.aad("SFMass", node);
            float f3 = lrq.aba(node2);
            if (f3 < 0.0f) {
                throw new aci("Node 'SFMass' has invalid value.");
            }
            node2 = lrq.aad("SFStartVelocity", node);
            float f4 = lrq.aba(node2);
            if (f4 <= 0.0f) {
                throw new aci("Node 'SFStartVelocity' has invalid value.");
            }
            node2 = lrq.aad("SFMaxVelocity", node);
            float f5 = lrq.aba(node2);
            if (f5 <= 0.0f) {
                throw new aci("Node 'SFMaxVelocity' has invalid value.");
            }
            node2 = lrq.aad("SFMaxDistanceTravel", node);
            float f6 = lrq.aba(node2);
            if (f6 <= 0.0f) {
                throw new aci("Node 'SFMaxDistanceTravel' has invalid value.");
            }
            cku cku2 = new cku();
            cku2.setName(string);
            cku2.setType(n);
            cku2.aep(n2);
            cku2.aai(n3);
            cku2.ani(bl);
            cku2.anj(bl2);
            cku2.aik(f);
            cku2.aio(f2);
            cku2.aip(f3);
            cku2.abv(f4);
            cku2.setMaxVelocity(f5);
            cku2.abt(f6);
            List list = lrq.aac("SFMissileSpecialEffect", node);
            if (!list.isEmpty()) {
                ckzArray = new ckz[list.size()];
                for (int i = 0; i < ckzArray.length; ++i) {
                    try {
                        ckzArray[i] = this.alh((Node)list.get(i));
                        continue;
                    }
                    catch (acf acf2) {
                        throw new acf("MissileSpecialEffect " + i + " could not be parsed.", acf2);
                    }
                }
                cku2.aaa(ckzArray);
            }
            if ((node2 = lrq.aaa("SFNaturalMissileInfo", node)) != null) {
                ckzArray = this.ali(node2);
                cku2.aaa((SFNaturalMissileInfo)ckzArray);
            }
            return cku2;
        }
        catch (acf acf3) {
            throw new acf("Parsing of missileinfo '" + string + "' failed.", acf3);
        }
    }

    private ckz alh(Node node) {
        Node node2 = lrq.aad("SFMissileStateName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFMissileStateName' has invalid value.");
        }
        int n = ckt.anf(string);
        if (n <= 0) {
            throw new aci("MissileStateName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFSpecialEffectName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFSpecialEffectName' has invalid value.");
        }
        int n2 = SFSpecialEffectConstants.ago(string2);
        if (n2 <= 0) {
            throw new aci("SpecialEffectName '" + string2 + "' is invalid.");
        }
        return new ckz(n, n2);
    }

    private SFNaturalMissileInfo ali(Node node) {
        String string = lrq.aaa(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'Name' has invalid value.");
        }
        SFNaturalMissileInfo$NaturalMissileTypes sFNaturalMissileInfo$NaturalMissileTypes = SFNaturalMissileInfo$NaturalMissileTypes.getNaturalMissileTypes(string);
        if (sFNaturalMissileInfo$NaturalMissileTypes == null) {
            throw new aci("Name '" + string + "' is invalid.");
        }
        String string2 = lrq.aaa(node, "EffectName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'EffectName' has invalid value.");
        }
        int n = SFGamelogicInfo.sbv().arm(string2);
        if (n <= 0) {
            throw new aci("EffectName '" + string2 + "' is invalid.");
        }
        SFNaturalMissileInfo sFNaturalMissileInfo = new SFNaturalMissileInfo();
        sFNaturalMissileInfo.pwv = sFNaturalMissileInfo$NaturalMissileTypes;
        sFNaturalMissileInfo.EffectType = n;
        return sFNaturalMissileInfo;
    }
}

