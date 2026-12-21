// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo$NaturalMissileTypes;

public class dpl {
    public static final hhc ly = new hhc(0, 1, 0);

    public void gL(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            NodeList nodeList = document.getElementsByTagName("SFMissileInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bvT();
            Map map3 = hsj.bvU();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                aod aod2 = null;
                try {
                    aod2 = this.aU(nodeList.item(i2));
                    if (!aod2.eB(3)) {
                        throw new iyg("No specialeffect defined for missilestate '" + iuh.DT(3) + "'");
                    }
                    htv htv2 = new htv(aod2.gQ(), aod2.br());
                    if (map2.containsKey(htv2)) {
                        throw new iyg("A missileinfo with missileinfokey " + htv2 + " already exists.");
                    }
                    if (map3.containsKey(aod2.getName())) {
                        throw new iyg("A missileinfo with MissileInfoName='" + aod2.getName() + "' already exists.");
                    }
                    Integer n2 = new Integer(aod2.getType());
                    if (map3.containsKey(n2)) {
                        throw new iyg("A missileinfo with MissileInfoType=" + aod2.getType() + " already exists.");
                    }
                    map2.put(htv2, aod2);
                    map3.put(aod2.getName(), aod2);
                    map3.put(n2, aod2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (aod2 != null && aod2.getName() != null) {
                        throw new iyg("Parsing of missileinfo '" + aod2.getName() + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of missileinfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private aod aU(Node node) {
        Node node2 = jqv.i("SFName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFName' has invalid value.");
        }
        node2 = jqv.i("SFType", node);
        int n2 = jqv.dO(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFType' has invalid value.");
        }
        try {
            md[] mdArray;
            node2 = jqv.i("SFSkillName", node);
            int n3 = gwn.bJ(node2);
            if (n3 < 0) {
                throw new fwd("Node 'SFSkillName' has invalid value.");
            }
            node2 = jqv.i("SFResourceName", node);
            int n4 = keo.es(node2);
            if (n4 < 0) {
                throw new fwd("Node 'SFResourceName' has invalid value.");
            }
            node2 = jqv.i("SFRotateObject", node);
            boolean bl2 = jqv.dQ(node2);
            node2 = jqv.i("SFUsePhysicsVelocityAutoTimer", node);
            boolean bl3 = jqv.dQ(node2);
            node2 = jqv.i("SFLineLength", node);
            float f2 = jqv.dL(node2);
            if (f2 <= 0.0f) {
                throw new fwd("Node 'SFLineLength' has invalid value.");
            }
            node2 = jqv.i("SFUnitAdvancePerSecond", node);
            float f3 = jqv.dL(node2);
            if (f3 < 0.0f) {
                throw new fwd("Node 'SFUnitAdvancePerSecond' has invalid value.");
            }
            if (!bl3 && f3 == 0.0f) {
                throw new fwd("UnitAdvancePerSecond must be > 0.0f if not using PhysicsVelocityAutoTimer.");
            }
            node2 = jqv.i("SFMass", node);
            float f4 = jqv.dL(node2);
            if (f4 < 0.0f) {
                throw new fwd("Node 'SFMass' has invalid value.");
            }
            node2 = jqv.i("SFStartVelocity", node);
            float f5 = jqv.dL(node2);
            if (f5 <= 0.0f) {
                throw new fwd("Node 'SFStartVelocity' has invalid value.");
            }
            node2 = jqv.i("SFMaxVelocity", node);
            float f6 = jqv.dL(node2);
            if (f6 <= 0.0f) {
                throw new fwd("Node 'SFMaxVelocity' has invalid value.");
            }
            node2 = jqv.i("SFMaxDistanceTravel", node);
            float f7 = jqv.dL(node2);
            if (f7 <= 0.0f) {
                throw new fwd("Node 'SFMaxDistanceTravel' has invalid value.");
            }
            aod aod2 = new aod();
            aod2.setName(string);
            aod2.setType(n2);
            aod2.au(n3);
            aod2.S(n4);
            aod2.h(bl2);
            aod2.bp(bl3);
            aod2.q(f2);
            aod2.bt(f3);
            aod2.s(f4);
            aod2.t(f5);
            aod2.setMaxVelocity(f6);
            aod2.p(f7);
            List list = jqv.h("SFMissileSpecialEffect", node);
            if (!list.isEmpty()) {
                mdArray = new md[list.size()];
                for (int i2 = 0; i2 < mdArray.length; ++i2) {
                    try {
                        mdArray[i2] = this.aV((Node)list.get(i2));
                        continue;
                    }
                    catch (iyg iyg2) {
                        throw new iyg("MissileSpecialEffect " + i2 + " could not be parsed.", iyg2);
                    }
                }
                aod2.a(mdArray);
            }
            if ((node2 = jqv.f("SFNaturalMissileInfo", node)) != null) {
                mdArray = this.aW(node2);
                aod2.a((idn)mdArray);
            }
            return aod2;
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of missileinfo '" + string + "' failed.", iyg3);
        }
    }

    private md aV(Node node) {
        Node node2 = jqv.i("SFMissileStateName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFMissileStateName' has invalid value.");
        }
        int n2 = iuh.op(string);
        if (n2 <= 0) {
            throw new fwd("MissileStateName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFSpecialEffectName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFSpecialEffectName' has invalid value.");
        }
        int n3 = lut.Q(string2);
        if (n3 <= 0) {
            throw new fwd("SpecialEffectName '" + string2 + "' is invalid.");
        }
        return new md(n2, n3);
    }

    private idn aW(Node node) {
        String string = jqv.e(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'Name' has invalid value.");
        }
        SFNaturalMissileInfo$NaturalMissileTypes sFNaturalMissileInfo$NaturalMissileTypes = SFNaturalMissileInfo$NaturalMissileTypes.getNaturalMissileTypes(string);
        if (sFNaturalMissileInfo$NaturalMissileTypes == null) {
            throw new fwd("Name '" + string + "' is invalid.");
        }
        String string2 = jqv.e(node, "EffectName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Attribute 'EffectName' has invalid value.");
        }
        int n2 = hsj.bvG().getType(string2);
        if (n2 <= 0) {
            throw new fwd("EffectName '" + string2 + "' is invalid.");
        }
        idn idn2 = new idn();
        idn2.iLA = sFNaturalMissileInfo$NaturalMissileTypes;
        idn2.EffectType = n2;
        return idn2;
    }
}

