// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.tools.crafting.SFFilterRule;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.jni.SFJNIUtils;

public class mub {
    public static final nmk bnhd = new nmk(0, 1, 0);
    private static final String bnhe = "SFAttributeInfoHarvester [-f:<filename>] [-w]";
    private final lwx bnhf = new lwx();
    private final SFListItemTree bnhg = SFGamelogicInfo.sby();
    private final lrs bnhh = new lrs();
    private final lxr bnhi = new lxr();
    private final lxy bnhj = new lxy();
    private Map bnhk = ner.rzk();
    private final Map bnhl = ner.rzk();
    private final Map bnhm = ner.rzk();
    private boolean bnhn = false;
    private final StringBuilder bnho = new StringBuilder();

    public mub(boolean bl) {
        this.bnhn = bl;
    }

    public static void main(String[] stringArray) {
        SFDarkfallConfig.bpmh = 20;
        nhv.sgx().aaa(SFOutSocket$OutSocketTypes.ATTRIBUTEINFOHARVESTER);
        Object object = SFJNIUtils.getBasePath();
        if (!((String)object).endsWith("\\")) {
            object = (String)object + "/";
        }
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
        nhv.aav(0, "SFAttributeInfoHarvester", "main() '" + SFDarkfallConfig.bprh + "'");
        try {
            String string = SFDarkfallConfig.bprh + "xml-files/server/resource/";
            boolean bl = false;
            boolean bl2 = true;
            String string2 = null;
            if (stringArray != null) {
                int n = stringArray.length;
                for (int i = 0; i < n; ++i) {
                    if (stringArray[i].startsWith("-f")) {
                        bl2 = false;
                        string2 = stringArray[i].substring(3, stringArray[i].length());
                        continue;
                    }
                    if (stringArray[i].startsWith("-w")) {
                        bl = true;
                        continue;
                    }
                    nhv.aav(5, "SFAttributeInfoHarvester", "main() Invalid arguments provided.");
                    nhv.aav(5, "", bnhe);
                    return;
                }
            }
            mub mub2 = new mub(false);
            if (bl2) {
                mub2.aab(string, bl, true);
            } else {
                mub2.bmw(string2);
            }
        }
        catch (Exception exception) {
            nhv.aad("SFAttributeInfoHarvester", exception);
        }
        try {
            Thread.sleep(1000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
        nhv.aav(0, "SFAttributeInfoHarvester", "main() Done..");
    }

    public String ezv() {
        String string = this.bnho.toString();
        this.bnho.delete(0, this.bnho.length());
        return string;
    }

    public void bmw(String string) {
        this.aah(2, "SFAttributeInfoHarvester", "harvestDataFromFile() Starting harvester...");
        this.bof(true);
        try {
            this.bgd(string);
        }
        catch (acf acf2) {
            throw new acr("Parsing of file '" + string + "' failed.", acf2);
        }
        this.aah(2, "SFAttributeInfoHarvester", "harvestDataFromFile() Finished harvesting");
    }

    public void aab(String string, boolean bl, boolean bl2) {
        this.aah(2, "SFAttributeInfoHarvester", "harvestDataFromDirectory() Starting harvester...");
        this.bof(bl2);
        try {
            this.aay(string, !bl);
        }
        catch (acf acf2) {
            throw new acr("Parsing of directory '" + string + "' failed.", acf2);
        }
        if (bl) {
            String string2 = SFDarkfallConfig.bprh + "xml-files/common/crafting/resourceattributeinfo.xml";
            this.bmx(string2);
            string2 = SFDarkfallConfig.bprh + "xml-files/common/crafting/resourcevendorinfo.xml";
            this.bmy(string2);
        }
        this.aah(2, "SFAttributeInfoHarvester", "harvestDataFromDirectory() Finished harvesting");
    }

    private void aay(String string, boolean bl) {
        if (string == null || string.trim().equals("")) {
            throw new acf("DirectoryPath is invalid.");
        }
        lqo lqo2 = new lqo(string);
        if (!lqo2.exists()) {
            throw new acf("DirectoryPath '" + string + "' is invalid.");
        }
        lqo[] lqoArray = lqo2.aaa(new muc(this));
        this.aaa(lqoArray, bl);
    }

    private void bgd(String object) {
        String string;
        lqo lqo2;
        if (object == null || ((String)object).trim().equals("")) {
            throw new acf("DirectoryPath is invalid.");
        }
        if (!((String)object).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        if (!(lqo2 = new lqo(string = SFDarkfallConfig.bprh + "xml-files/server/resource/" + ((String)object).trim())).exists()) {
            throw new acf("FilePath '" + string + "' is invalid.");
        }
        this.aaa(new lqo[]{lqo2}, false);
    }

    private void aah(int n, String string, String string2) {
        if (this.bnhn) {
            this.bnho.append("(");
            this.bnho.append(nhv.btjb[n]);
            this.bnho.append(") ");
            this.bnho.append(string);
            this.bnho.append(": ");
            this.bnho.append(string2);
            this.bnho.append("\n");
        }
        nhv.aav(n, string, string2);
    }

    private void aac(String string, Throwable throwable) {
        if (this.bnhn) {
            this.bnho.append("(");
            this.bnho.append(nhv.btjb[5]);
            this.bnho.append(") ");
            this.bnho.append(string);
            this.bnho.append(": ");
            this.bnho.append(nhv.aae(string, throwable));
            this.bnho.append("\n");
        }
        nhv.aad(string, throwable);
    }

    private boolean aaj(int n, List list) {
        assert (n > 0);
        assert (list != null);
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            afm afm2 = (afm)list.get(i);
            if (afm2.getType() != n) continue;
            return true;
        }
        return false;
    }

    private boolean afe(List list) {
        Map map2 = ner.rzk();
        for (afm afm2 : list) {
            if (map2.containsKey(afm2.getType())) {
                this.aah(5, "SFAttributeInfoHarvester", "containsDuplicateAttributes() Duplicate attribute found: '" + afm2.anh() + "'");
                return true;
            }
            map2.put(afm2.getType(), afm2);
        }
        return false;
    }

    private void aaa(int n, SFFilterRule sFFilterRule, List list) {
        assert (n > 0);
        assert (sFFilterRule != null);
        assert (list != null);
        assert (!list.isEmpty());
        muj[] mujArray = list.iterator();
        block5: while (mujArray.hasNext()) {
            afm afm2 = (afm)mujArray.next();
            if (sFFilterRule.duw(afm2.getType())) continue;
            mujArray.remove();
            if (!SFAttributeTypes.adq(afm2.getType())) continue;
            if (afm2.ane() == 1) {
                if (SFResourceConstants.brh(n)) continue;
                throw new acf("Resource '" + this.bnhg.dww(n) + " contains illegal enchantment attribute.");
            }
            switch (sFFilterRule.bnhs) {
                case ALL_ATTRIBUTES: {
                    continue block5;
                }
                case ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES: {
                    if (SFAttributeTypes.aeh(afm2.getType())) continue block5;
                    this.aah(5, "SFAttributeInfoHarvester", "filterAttributeList() Attribute '" + afm2.anh() + "' should be removed.");
                    continue block5;
                }
                case ONLY_REQUIRED_ATTRIBUTES: {
                    this.aah(5, "SFAttributeInfoHarvester", "filterAttributeList() Attribute '" + afm2.anh() + "' should be removed.");
                    continue block5;
                }
            }
            throw new acf("Invalid attributeconfigtype found: " + String.valueOf((Object)sFFilterRule.bnhs));
        }
        if (list.isEmpty()) {
            throw new acf("AttributeList is empty after filtering.");
        }
        if (!sFFilterRule.rqe() && list.size() != sFFilterRule.bnht.length) {
            this.aah(5, "SFAttributeInfoHarvester", "filterAttributeList() AttList.size=" + list.size() + " RuleForProperties.Length=" + sFFilterRule.bnht.length);
        }
        mujArray = sFFilterRule.bnht;
        int n2 = mujArray.length;
        for (int i = 0; i < n2; ++i) {
            boolean bl = false;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                afm afm3 = (afm)iterator.next();
                if (!mujArray[i].duw(afm3.getType())) continue;
                bl = true;
                if (mujArray[i].bnhx) break;
                iterator.remove();
                break;
            }
            if (bl) continue;
            this.aah(5, "SFAttributeInfoHarvester", "filterAttributeList() Attribute '" + mujArray[i].ccy() + "' was not found.");
        }
    }

    private List aaa(int n, SFFilterRule sFFilterRule, lqo lqo2) {
        assert (n > 0);
        assert (sFFilterRule != null);
        if (lqo2 == null) {
            throw new acf("ResourceFile is null.");
        }
        if (!lqo2.exists()) {
            throw new acf("SFFile '" + String.valueOf(lqo2) + "' was not found.");
        }
        try {
            Document document = lrq.aan(lqo2);
            lrq.aaa(document, bnhd);
            Node node = lrq.aad("SFResource", document);
            List list = this.bnhf.ahk(node);
            if (list == null || list.isEmpty()) {
                this.aah(0, "SFAttributeInfoHarvester", "getAttributes() Resource '" + this.bnhg.dww(n) + "' contains no attributes.");
                return ner.dwb(0);
            }
            if (this.afe(list)) {
                throw new acf("Resource '" + this.bnhg.dww(n) + "' contains a duplicate attribute.");
            }
            this.aaa(n, sFFilterRule, list);
            return list;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + lqo2.getName() + "' failed.", acf2);
        }
    }

    private SFFilterRule duu(int n) {
        int n2 = n;
        do {
            Integer n3;
            SFFilterRule sFFilterRule;
            if ((sFFilterRule = (SFFilterRule)this.bnhk.get(n3 = new Integer(n2))) == null || sFFilterRule.dux(n2)) continue;
            return sFFilterRule;
        } while ((n2 = this.bnhg.dxi(n2)) > 0);
        return null;
    }

    private int aaa(int n, lqo lqo2) {
        assert (n > 0);
        if (lqo2 == null) {
            throw new acf("ResourceFile is null.");
        }
        if (!lqo2.exists()) {
            throw new acf("SFFile '" + String.valueOf(lqo2) + "' was not found.");
        }
        try {
            Document document = lrq.aan(lqo2);
            lrq.aaa(document, bnhd);
            Node node = lrq.aad("SFResource", document);
            Node node2 = lrq.aad("SFQuantity", node);
            int n2 = lrq.abd(node2);
            if (n2 <= 0) {
                throw new acf("Resource '" + this.bnhg.dww(n) + "' has invalid quantity.");
            }
            return n2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + lqo2.getName() + "' failed.", acf2);
        }
    }

    private void bof(boolean bl) {
        Object object;
        Object object2;
        if (bl) {
            object2 = "xml-files/gamelogicinfo/effecttree.xml";
            object = new lsm();
            ((lsm)object).bgm((String)object2);
            object2 = "xml-files/gamelogicinfo/resourcetree.xml";
            ((lsm)object).bgp((String)object2);
            object2 = "xml-files/gamelogicinfo/skilltree.xml";
            ((lsm)object).bgq((String)object2);
            try {
                object2 = "xml-files/common/enchanting/enchanting info list.xml";
                lyl lyl2 = new lyl();
                lyl2.bkj((String)object2);
            }
            catch (acf acf2) {
                throw new acr("Parsing of file '" + (String)object2 + "' failed.", acf2);
            }
        }
        object2 = SFDarkfallConfig.bprh + "xml-files/common/crafting/attribute harvester rules.xml";
        try {
            object = new muf();
            this.bnhk = ((muf)object).bhp((String)object2);
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + (String)object2 + "' failed.", acf3);
        }
    }

    private void aaa(lqo[] lqoArray, boolean bl) {
        if (lqoArray == null || lqoArray.length == 0) {
            throw new acf("Files array is null or empty.");
        }
        List list = ner.rzj();
        String string = null;
        int n = lqoArray.length;
        for (int i = 0; i < n; ++i) {
            try {
                string = lqoArray[i].getName();
                string = string.substring(0, string.length() - 4);
                int n2 = this.bnhg.arm(string);
                if (n2 <= 0) {
                    this.aah(1, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Skipping file '" + string + "'");
                    continue;
                }
                if (this.bnhg.adz(n2, SFResourceConstants.vhe)) {
                    this.aah(1, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Skipping file '" + string + "'");
                    continue;
                }
                njb njb2 = (njb)this.bnhg.dxj(n2);
                if (!njb2.sjf()) {
                    nhv.aav(5, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Resource '" + njb2.getName() + "' should not have a resourcefile.");
                    continue;
                }
                if (this.duv(n2)) continue;
                SFFilterRule sFFilterRule = this.duu(n2);
                if (sFFilterRule == null) {
                    throw new acf("No filterrule defined for resource '" + this.bnhg.dww(n2) + "'");
                }
                assert (sFFilterRule.bnht != null);
                list = this.aaa(n2, sFFilterRule, lqoArray[i]);
                boolean bl2 = true;
                if (list.isEmpty() && (bl2 = sFFilterRule.rqd())) {
                    throw new acf("Resource '" + string + "' contains no attributes.");
                }
                Integer n3 = new Integer(n2);
                if (this.bnhl.containsKey(n3)) {
                    throw new acf("ResourceAttributeInfoMap already contains info for resource '" + string + "'");
                }
                afm[] afmArray = new afm[list.size()];
                int n4 = 0;
                Object object = list.iterator();
                while (object.hasNext()) {
                    afmArray[n4] = (afm)object.next();
                    if (afmArray[n4] instanceof aga) {
                        afmArray[n4] = afmArray[n4].ank();
                    }
                    ++n4;
                }
                if (bl2) {
                    object = new dem(n2);
                    ((dem)object).aai(afmArray);
                    this.bnhl.put(n3, object);
                    this.aah(0, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Added " + String.valueOf(object));
                } else {
                    this.aah(2, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Checked resource '" + this.bnhg.dww(n2) + "'");
                }
                int n5 = this.aaa(n2, lqoArray[i]);
                if (n5 <= 1) continue;
                if (this.bnhm.containsKey(n3)) {
                    throw new acf("ResourceVendorInfoMap already contains info for resource '" + string + "'");
                }
                det det2 = new det(n2, n5);
                this.bnhm.put(n3, det2);
                this.aah(0, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Added " + String.valueOf(det2));
                continue;
            }
            catch (acf acf2) {
                if (bl) {
                    this.aah(5, "SFAttributeInfoHarvester", "loadResourceAttributeInfoMap() Parsing of file '" + string + "' failed.");
                    this.aac("SFAttributeInfoHarvester", acf2);
                    continue;
                }
                throw new acf("Parsing of file '" + string + "' failed.", acf2);
            }
        }
    }

    private boolean duv(int n) {
        return n < 0;
    }

    private Element aaa(Document document, dem dem2) {
        assert (dem2.bpj() != null);
        assert (dem2.bpj().length > 0);
        Element element = document.createElement("SFResourceAttributeInfo");
        element.appendChild(this.bnhj.aae(document, dem2.ubt));
        int n = dem2.bpj().length;
        for (int i = 0; i < n; ++i) {
            element.appendChild(this.bnhi.aaa(document, dem2.bpj()[i]));
        }
        return element;
    }

    private Element aaa(Document document, det det2) {
        assert (det2.vjt > 0);
        assert (det2.vju > 0);
        Element element = document.createElement("ResourceVendorInfo");
        element.setAttribute("ResourceName", det2.igv());
        element.setAttribute("Quantity", Integer.toString(det2.vju));
        return element;
    }

    private void bmx(String string) {
        assert (string != null);
        this.aah(1, "SFAttributeInfoHarvester", "writeResourceAttributeInfoMap() FilePath='" + string + "'");
        Document document = this.bnhh.qnj();
        Element element = this.bnhh.aaa(document, "XML", bnhd);
        document.appendChild(element);
        for (dem dem2 : this.bnhl.values()) {
            element.appendChild(this.aaa(document, dem2));
        }
        lrr.aaa(document, new lqo(string));
    }

    private void bmy(String string) {
        assert (string != null);
        this.aah(1, "SFAttributeInfoHarvester", "writeResourceVendorInfoMap() FilePath='" + string + "'");
        Document document = this.bnhh.qnj();
        Element element = this.bnhh.aaa(document, "XML", bnhd);
        document.appendChild(element);
        for (det det2 : this.bnhm.values()) {
            element.appendChild(this.aaa(document, det2));
        }
        lrr.aaa(document, new lqo(string));
    }
}

