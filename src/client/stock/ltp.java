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
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.util.SFPoint;
import spenefett.util.SFVector3;

public class ltp {
    private nmk hlo = new nmk(0, 1);

    public Map qoe() {
        String string = "xml-files/client/cc_config/cc_setup.xml";
        Document document = null;
        Map map2 = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            assert (false);
            return null;
        }
        try {
            map2 = this.aai(document, lqq.bfc(string));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
        return map2;
    }

    private Map aai(Document document, String string) {
        ltn ltn2 = new ltn();
        ltq ltq2 = new ltq();
        assert (document != null);
        Map map2 = ner.rzk();
        Node node = lrq.aaa("CharacterCreatorSetup", (Node)document);
        if (node == null) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
        }
        String string2 = "Race";
        List list = lrq.aac(string2, node);
        if (list == null || list.isEmpty()) {
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        for (Node node2 : list) {
            string2 = "Type";
            Node node3 = node2.getAttributes().getNamedItem(string2);
            if (node3 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            String string3 = node3.getNodeValue();
            string2 = "Title";
            Node node4 = node2.getAttributes().getNamedItem(string2);
            if (node4 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            String string4 = node4.getNodeValue();
            string2 = "Name";
            Node node5 = node2.getAttributes().getNamedItem(string2);
            if (node5 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            String string5 = node5.getNodeValue();
            adq adq2 = new adq();
            adq2.abe(string3);
            adq2.abf(string4);
            adq2.abi(string5);
            string2 = "StartingVillageConfig";
            Node node6 = lrq.aaa(string2, node2);
            if (node6 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            SFStartingTownConfig sFStartingTownConfig = this.ads(node6);
            assert (sFStartingTownConfig != null);
            adq2.aaa(sFStartingTownConfig);
            string2 = "Description";
            Node node7 = lrq.aaa(string2, node2);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            string2 = "Text";
            if ((node7 = node7.getAttributes().getNamedItem(string2)) == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            adq2.abg(node7.getNodeValue());
            assert (adq2.getDescription() != null);
            string2 = "FactionDescription";
            node7 = lrq.aaa(string2, node2);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            string2 = "Text";
            if ((node7 = node7.getAttributes().getNamedItem(string2)) == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            adq2.abh(node7.getNodeValue());
            assert (adq2.agq() != null);
            string2 = "EnvConfig";
            node7 = lrq.aaa(string2, node2);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            Object object = lrq.aay(node7);
            Object object2 = new SFEnvironment();
            Object object3 = "xml-files/object/environment/" + (String)object;
            lty lty2 = new lty();
            lty2.aaa((String)object3, (SFEnvironment)object2);
            if (((SFEnvironment)object2).evz() == 0) {
                nhv.aav(4, this.getClass().getSimpleName(), "handeSetEnvironment() : EnvironmentFile not found: " + (String)object3);
                assert (false) : "Environment does not exist";
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            adq2.aaa((SFEnvironment)object2);
            string2 = "CamPosRace";
            node7 = lrq.aaa(string2, node2);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object = lrq.abh(lrq.aaa("Position", node7));
            object2 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aag((SFVector3)object);
            adq2.aal((SFVector3)object2);
            string2 = "Female";
            object = lrq.aaa(string2, node2);
            if (object == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            string2 = "MeshPosition";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.abh(lrq.aaa("Position", node7));
            object3 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aam((SFVector3)object2);
            adq2.aap((SFVector3)object3);
            string2 = "CamPosCloseup";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.abh(lrq.aaa("Position", node7));
            object3 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aac((SFVector3)object2);
            adq2.aah((SFVector3)object3);
            string2 = "CamPosCloseupFace";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.abh(lrq.aaa("Position", node7));
            object3 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aad((SFVector3)object2);
            adq2.aai((SFVector3)object3);
            string2 = "FeatureSetConfig";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.aay(node7);
            object3 = null;
            try {
                object3 = ltn2.bhp((String)object2);
            }
            catch (acn acn2) {
                acn2.printStackTrace();
            }
            adq2.aac((Map)object3);
            string2 = "SkillSetConfig";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.aay(node7);
            try {
                ltq2.bgd((String)object2);
                adq2.aai(ltq2.qog());
                adq2.aam(ltq2.qoh());
                adq2.aak(ltq2.qof());
                adq2.abr(ltq2.qoj());
                adq2.abt(ltq2.qok());
                adq2.abp(ltq2.qoi());
            }
            catch (acn acn3) {
                acn3.printStackTrace();
            }
            string2 = "Male";
            object = lrq.aaa(string2, node2);
            if (object == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            string2 = "MeshPosition";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.abh(lrq.aaa("Position", node7));
            object3 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aao((SFVector3)object2);
            adq2.aan((SFVector3)object3);
            string2 = "CamPosCloseup";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.abh(lrq.aaa("Position", node7));
            object3 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aae((SFVector3)object2);
            adq2.aaj((SFVector3)object3);
            string2 = "CamPosCloseupFace";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.abh(lrq.aaa("Position", node7));
            object3 = lrq.abh(lrq.aaa("Rotation", node7));
            adq2.aaf((SFVector3)object2);
            adq2.aak((SFVector3)object3);
            string2 = "FeatureSetConfig";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.aay(node7);
            object3 = null;
            try {
                object3 = ltn2.bhp((String)object2);
            }
            catch (acn acn4) {
                acn4.printStackTrace();
            }
            adq2.aab((Map)object3);
            string2 = "SkillSetConfig";
            node7 = lrq.aaa(string2, (Node)object);
            if (node7 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            object2 = lrq.aay(node7);
            try {
                ltq2.bgd((String)object2);
                adq2.aaj(ltq2.qog());
                adq2.aan(ltq2.qoh());
                adq2.aal(ltq2.qof());
                adq2.abs(ltq2.qoj());
                adq2.abu(ltq2.qok());
                adq2.abq(ltq2.qoi());
            }
            catch (acn acn5) {
                acn5.printStackTrace();
            }
            map2.put(string3, adq2);
        }
        return map2;
    }

    private SFStartingTownConfig ads(Node node) {
        Object object2;
        String string = "texture";
        Node node2 = node.getAttributes().getNamedItem(string);
        if (node2 == null) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        String string2 = node2.getNodeValue();
        string = "StartingVillage";
        List list = lrq.aac(string, node);
        if (list == null || list.isEmpty()) {
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        SFCharacterCreatorBindstoneLocation[] sFCharacterCreatorBindstoneLocationArray = new SFCharacterCreatorBindstoneLocation[list.size()];
        for (Object object2 : list) {
            string = "index";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            Integer n = Integer.parseInt(node2.getNodeValue());
            assert (n >= 0 && n < sFCharacterCreatorBindstoneLocationArray.length) : "Index [" + n + "] is invalid!";
            string = "x";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            Integer n2 = Integer.parseInt(node2.getNodeValue());
            string = "y";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            Integer n3 = Integer.parseInt(node2.getNodeValue());
            string = "bindstone_name";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            String string3 = node2.getNodeValue();
            string = "location_name";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            String string4 = node2.getNodeValue();
            string = "texture";
            node2 = object2.getAttributes().getNamedItem(string);
            if (node2 == null) {
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            String string5 = node2.getNodeValue();
            SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation = new SFCharacterCreatorBindstoneLocation();
            sFCharacterCreatorBindstoneLocation.setLocation(new SFPoint(n2, n3));
            sFCharacterCreatorBindstoneLocation.setBindstoneName(string3);
            sFCharacterCreatorBindstoneLocation.setLocationName(string4);
            sFCharacterCreatorBindstoneLocation.setTexture(string5);
            SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation2 = sFCharacterCreatorBindstoneLocationArray[n];
            assert (sFCharacterCreatorBindstoneLocation2 == null) : "Object already at index [" + n + "] = " + String.valueOf(sFCharacterCreatorBindstoneLocation2);
            sFCharacterCreatorBindstoneLocationArray[n.intValue()] = sFCharacterCreatorBindstoneLocation;
        }
        List<SFCharacterCreatorBindstoneLocation> list2 = Arrays.asList(sFCharacterCreatorBindstoneLocationArray);
        object2 = new SFStartingTownConfig(list2, string2);
        return object2;
    }
}

