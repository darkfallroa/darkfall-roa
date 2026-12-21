// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsu {
    private final nmk bhtc = new nmk(0, 1, 0);
    private final boolean bhtd;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public lsu(boolean bl) {
        this.bhtd = bl;
    }

    public void bgx(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhtc);
            NodeList nodeList = document.getElementsByTagName("SkillExtension");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    SFSkillExtension sFSkillExtension = this.acr(nodeList.item(i));
                    if (!SFSkillConstants.bxd(sFSkillExtension.xqv)) {
                        throw new acf("Skill '" + sFSkillExtension.getSkillName() + "' doesn't support skillextensions.");
                    }
                    if (dho.byn(sFSkillExtension.xqv)) {
                        throw new acf("A skillextension for skill '" + sFSkillExtension.getSkillName() + "' already exists.");
                    }
                    dho.aac(sFSkillExtension);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of skillextension " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public SFSkillExtension acr(Node node) {
        String string = lrq.aaa(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'SkillName' has invalid value.");
        }
        int n = kps.arm(string);
        if (n <= 0) {
            throw new aci("SkillName '" + string + "' is invalid.");
        }
        List list = lrq.aac("Extension", node);
        if (list.isEmpty()) {
            throw new aci("No 'Extension' nodes found for skill '" + string + "'");
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[list.size()];
        int[] nArray = new int[list.size()];
        float[] fArray = new float[list.size()];
        int n2 = sFSkillExtension$ExtensionTypeArray.length;
        for (int i = 0; i < n2; ++i) {
            try {
                String string2 = lrq.aaa((Node)list.get(i), "Name");
                if (string2 == null || string2.trim().equals("")) {
                    throw new aci("Attribute 'Name' has invalid value.");
                }
                int n3 = 250;
                if (lrq.aae((Node)list.get(i), "Price") && (n3 = lrq.aab((Node)list.get(i), "Price")) <= 0) {
                    throw new aci("Attribute 'Price' has invalid value.");
                }
                float f = Float.NaN;
                if (lrq.aae((Node)list.get(i), "Magnitude") && (f = lrq.aac((Node)list.get(i), "Magnitude")) <= 0.0f) {
                    throw new aci("Attribute 'Magnitude' has invalid value.");
                }
                sFSkillExtension$ExtensionTypeArray[i] = SFSkillExtension$ExtensionType.getExtensionType(string2);
                if (sFSkillExtension$ExtensionTypeArray[i] == null) {
                    throw new aci("ExtensionName '" + string2 + "' is invalid.");
                }
                nArray[i] = n3;
                fArray[i] = f;
                if (!this.bhtd || !this.aac(n, sFSkillExtension$ExtensionTypeArray)) continue;
                throw new aci("Duplicate extensiontypes found.");
            }
            catch (acf acf2) {
                throw new acf("Parsing of extension node " + i + " failed for skill '" + string + "'", acf2);
            }
        }
        return new SFSkillExtension(n, sFSkillExtension$ExtensionTypeArray, nArray, fArray);
    }

    private boolean aac(int n, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        int n2 = 0;
        int n3 = 0;
        int n4 = sFSkillExtension$ExtensionTypeArray.length;
        for (int i = 0; i < n4; ++i) {
            int n5 = SFSkillExtension.aag(n, sFSkillExtension$ExtensionTypeArray[i]);
            if (n5 == 1) {
                ++n2;
                continue;
            }
            if (n5 == 2) {
                ++n3;
                continue;
            }
            throw new acf("Extension " + String.valueOf((Object)sFSkillExtension$ExtensionTypeArray[i]) + " has invalid groupnumber: " + n5);
        }
        return n2 > 1 || n3 > 1;
    }
}

