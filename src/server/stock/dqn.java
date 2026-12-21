// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorBindstoneLocation;
import spenefett.gamelogic.darkfall.charactercreator.SFStartingTownConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFVector3;

public class dqn {
    private hhc bi = new hhc(0, 1);

    public Map asN() {
        String string = "xml-files/client/cc_config/cc_setup.xml";
        Document document = null;
        Map map2 = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            assert (false);
            return null;
        }
        try {
            map2 = this.a(document, kqo.qK(string));
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
        return map2;
    }

    private Map a(Document document, String string) {
        crv crv2 = new crv();
        kis kis2 = new kis();
        assert (document != null);
        Map map2 = kvs.cgz();
        Node node = jqv.f("CharacterCreatorSetup", document);
        if (node == null) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Vrong Version [" + hhc2 + "]. Supported Version = " + this.bi);
        }
        String string2 = "Race";
        List list = jqv.h(string2, node);
        if (list == null || list.isEmpty()) {
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        for (Node node2 : list) {
            string2 = "Type";
            Node node3 = node2.getAttributes().getNamedItem(string2);
            if (node3 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            String string3 = node3.getNodeValue();
            string2 = "Title";
            Node node4 = node2.getAttributes().getNamedItem(string2);
            if (node4 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            String string4 = node4.getNodeValue();
            gcz gcz2 = new gcz();
            gcz2.kh(string3);
            gcz2.ki(string4);
            string2 = "StartingVillageConfig";
            Node node5 = jqv.f(string2, node2);
            if (node5 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            SFStartingTownConfig sFStartingTownConfig = this.aX(node5);
            assert (sFStartingTownConfig != null);
            gcz2.a(sFStartingTownConfig);
            string2 = "Description";
            Node node6 = jqv.f(string2, node2);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            string2 = "Text";
            if ((node6 = node6.getAttributes().getNamedItem(string2)) == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            gcz2.setDescription(node6.getNodeValue());
            assert (gcz2.getDescription() != null);
            string2 = "FactionDescription";
            node6 = jqv.f(string2, node2);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            string2 = "Text";
            if ((node6 = node6.getAttributes().getNamedItem(string2)) == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            gcz2.kj(node6.getNodeValue());
            assert (gcz2.bbY() != null);
            string2 = "EnvConfig";
            node6 = jqv.f(string2, node2);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            Object object = jqv.dJ(node6);
            Object object2 = new fvx();
            Object object3 = "xml-files/object/environment/" + (String)object;
            btu btu2 = new btu();
            btu2.a((String)object3, (fvx)object2);
            if (((fvx)object2).aWP() == 0) {
                dkh.c(4, this.getClass().getSimpleName(), "handeSetEnvironment() : EnvironmentFile not found: " + (String)object3);
                assert (false) : "Environment does not exist";
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            gcz2.a((fvx)object2);
            string2 = "CamPosRace";
            node6 = jqv.f(string2, node2);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object = jqv.dS(jqv.f("Position", node6));
            object2 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.bz((SFVector3)object);
            gcz2.bE((SFVector3)object2);
            string2 = "Female";
            object = jqv.f(string2, node2);
            if (object == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            string2 = "MeshPosition";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dS(jqv.f("Position", node6));
            object3 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.bF((SFVector3)object2);
            gcz2.bI((SFVector3)object3);
            string2 = "CamPosCloseup";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dS(jqv.f("Position", node6));
            object3 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.bv((SFVector3)object2);
            gcz2.bA((SFVector3)object3);
            string2 = "CamPosCloseupFace";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dS(jqv.f("Position", node6));
            object3 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.bw((SFVector3)object2);
            gcz2.bB((SFVector3)object3);
            string2 = "FeatureSetConfig";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dJ(node6);
            object3 = null;
            try {
                object3 = crv2.fF((String)object2);
            }
            catch (kfc kfc2) {
                kfc2.printStackTrace();
            }
            gcz2.p((Map)object3);
            string2 = "SkillSetConfig";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dJ(node6);
            try {
                kis2.do((String)object2);
                gcz2.az(kis2.cbM());
                gcz2.aD(kis2.cbN());
                gcz2.aB(kis2.cbL());
                gcz2.vB(kis2.cbP());
                gcz2.vD(kis2.cbQ());
                gcz2.vz(kis2.cbO());
            }
            catch (kfc kfc3) {
                kfc3.printStackTrace();
            }
            string2 = "Male";
            object = jqv.f(string2, node2);
            if (object == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            string2 = "MeshPosition";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dS(jqv.f("Position", node6));
            object3 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.bH((SFVector3)object2);
            gcz2.bG((SFVector3)object3);
            string2 = "CamPosCloseup";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dS(jqv.f("Position", node6));
            object3 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.bx((SFVector3)object2);
            gcz2.bC((SFVector3)object3);
            string2 = "CamPosCloseupFace";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dS(jqv.f("Position", node6));
            object3 = jqv.dS(jqv.f("Rotation", node6));
            gcz2.by((SFVector3)object2);
            gcz2.bD((SFVector3)object3);
            string2 = "FeatureSetConfig";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dJ(node6);
            object3 = null;
            try {
                object3 = crv2.fF((String)object2);
            }
            catch (kfc kfc4) {
                kfc4.printStackTrace();
            }
            gcz2.o((Map)object3);
            string2 = "SkillSetConfig";
            node6 = jqv.f(string2, (Node)object);
            if (node6 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            object2 = jqv.dJ(node6);
            try {
                kis2.do((String)object2);
                gcz2.aA(kis2.cbM());
                gcz2.aE(kis2.cbN());
                gcz2.aC(kis2.cbL());
                gcz2.vC(kis2.cbP());
                gcz2.vE(kis2.cbQ());
                gcz2.vA(kis2.cbO());
            }
            catch (kfc kfc5) {
                kfc5.printStackTrace();
            }
            map2.put(string3, gcz2);
        }
        return map2;
    }

    private SFStartingTownConfig aX(Node node) {
        Object object2;
        String string = "texture";
        Node node2 = node.getAttributes().getNamedItem(string);
        if (node2 == null) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        String string2 = node2.getNodeValue();
        string = "StartingVillage";
        List list = jqv.h(string, node);
        if (list == null || list.isEmpty()) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        SFCharacterCreatorBindstoneLocation[] sFCharacterCreatorBindstoneLocationArray = new SFCharacterCreatorBindstoneLocation[list.size()];
        for (Object object2 : list) {
            string = "index";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            Integer n2 = Integer.parseInt(node2.getNodeValue());
            assert (n2 >= 0 && n2 < sFCharacterCreatorBindstoneLocationArray.length) : "Index [" + n2 + "] is invalid!";
            string = "x";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            Integer n3 = Integer.parseInt(node2.getNodeValue());
            string = "y";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            Integer n4 = Integer.parseInt(node2.getNodeValue());
            string = "bindstone_name";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            String string3 = node2.getNodeValue();
            string = "location_name";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            String string4 = node2.getNodeValue();
            string = "texture";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            String string5 = node2.getNodeValue();
            SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation = new SFCharacterCreatorBindstoneLocation();
            sFCharacterCreatorBindstoneLocation.setLocation(new SFPoint(n3, n4));
            sFCharacterCreatorBindstoneLocation.setBindstoneName(string3);
            sFCharacterCreatorBindstoneLocation.setLocationName(string4);
            sFCharacterCreatorBindstoneLocation.setTexture(string5);
            SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation2 = sFCharacterCreatorBindstoneLocationArray[n2];
            assert (sFCharacterCreatorBindstoneLocation2 == null) : "Object already at index [" + n2 + "] = " + sFCharacterCreatorBindstoneLocation2;
            sFCharacterCreatorBindstoneLocationArray[n2.intValue()] = sFCharacterCreatorBindstoneLocation;
        }
        List<SFCharacterCreatorBindstoneLocation> list2 = Arrays.asList(sFCharacterCreatorBindstoneLocationArray);
        object2 = new SFStartingTownConfig(list2, string2);
        return object2;
    }
}

