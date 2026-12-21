// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class giq {
    private final hhc ly = new hhc(0, 1, 0);
    private final boolean hpr;
    private static dux Xl = hsj.bvK();

    public giq(boolean bl2) {
        this.hpr = bl2;
    }

    public void kx(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("SkillExtension");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    efc efc2 = this.bz(nodeList.item(i2));
                    if (!arc.fi(efc2.SkillType)) {
                        throw new iyg("Skill '" + efc2.getSkillName() + "' doesn't support skillextensions.");
                    }
                    if (lji.Lb(efc2.SkillType)) {
                        throw new iyg("A skillextension for skill '" + efc2.getSkillName() + "' already exists.");
                    }
                    lji.c(efc2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of skillextension " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public efc bz(Node node) {
        String string = jqv.e(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'SkillName' has invalid value.");
        }
        int n2 = Xl.getType(string);
        if (n2 <= 0) {
            throw new fwd("SkillName '" + string + "' is invalid.");
        }
        List list = jqv.h("Extension", node);
        if (list.isEmpty()) {
            throw new fwd("No 'Extension' nodes found for skill '" + string + "'");
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[list.size()];
        int[] nArray = new int[list.size()];
        int n3 = sFSkillExtension$ExtensionTypeArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                String string2 = jqv.e((Node)list.get(i2), "Name");
                if (string2 == null || string2.trim().equals("")) {
                    throw new fwd("Attribute 'Name' has invalid value.");
                }
                int n4 = 1000;
                if (jqv.i((Node)list.get(i2), "Price") && (n4 = jqv.f((Node)list.get(i2), "Price")) <= 0) {
                    throw new fwd("Attribute 'Price' has invalid value.");
                }
                sFSkillExtension$ExtensionTypeArray[i2] = SFSkillExtension$ExtensionType.getExtensionType(string2);
                if (sFSkillExtension$ExtensionTypeArray[i2] == null) {
                    throw new fwd("ExtensionName '" + string2 + "' is invalid.");
                }
                nArray[i2] = n4;
                if (!this.hpr || !this.a(n2, sFSkillExtension$ExtensionTypeArray)) continue;
                throw new fwd("Duplicate extensiontypes found.");
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of extension node " + i2 + " failed for skill '" + string + "'", iyg2);
            }
        }
        return new efc(n2, sFSkillExtension$ExtensionTypeArray, nArray);
    }

    private boolean a(int n2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        int n3 = 0;
        int n4 = 0;
        int n5 = sFSkillExtension$ExtensionTypeArray.length;
        for (int i2 = 0; i2 < n5; ++i2) {
            int n6 = efc.a(n2, sFSkillExtension$ExtensionTypeArray[i2]);
            if (n6 == 1) {
                ++n3;
                continue;
            }
            if (n6 == 2) {
                ++n4;
                continue;
            }
            throw new iyg("Extension " + (Object)((Object)sFSkillExtension$ExtensionTypeArray[i2]) + " has invalid groupnumber: " + n6);
        }
        return n3 > 1 || n4 > 1;
    }
}

