// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lxp
extends lxe {
    public static final nmk bild = new nmk(0, 1, 0);

    public void qpz() {
        File file = new File(SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/village inventory/");
        String[] stringArray = file.list();
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                if (!stringArray[i].endsWith(".xml")) continue;
                this.bjz(stringArray[i]);
                continue;
            }
            catch (acf acf2) {
                // empty catch block
            }
        }
    }

    private void bjz(String string) {
        String string2 = "xml-files/server/resourcecontainers/village inventory/" + string;
        ArrayList arrayList = ner.rzj();
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, bild);
            NodeList nodeList = document.getElementsByTagName("SFIntervalLootConfig");
            for (int i = 0; i < nodeList.getLength(); ++i) {
                arrayList.add(this.aiz(nodeList.item(i)));
            }
            SFGamelogicInfo.sdo().put(string, arrayList);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    private dak aiz(Node node) {
        float f = lrq.aac(node, "IntervalSeconds");
        if (f <= 0.0f) {
            throw new aci("Attribute 'IntervalSeconds' has invalid value " + f);
        }
        double d = lrq.aac(node, "Probability");
        if (d <= 0.0 || d > 1.0) {
            throw new aci("Attribute 'Probability' has invalid value " + d);
        }
        return new dak(this.ahx(node), f, d);
    }
}

