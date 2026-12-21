// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGamelogicInfo;

public class ltb {
    public static final nmk bhtn = new nmk(0, 1, 0);

    public void bhd(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhtn);
        try {
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFStateObjectDefinition", node);
            if (list.isEmpty()) {
                return;
            }
            Map map2 = SFGamelogicInfo.sdb();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    aka aka2 = this.adc((Node)list.get(i));
                    akb akb2 = aka2.bfy();
                    if (map2.containsKey(akb2)) {
                        throw new acf("StateObjectDefinition with key=" + String.valueOf(akb2) + " already exists.");
                    }
                    map2.put(akb2, aka2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of stateobjectdefinition node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private aka adc(Node node) {
        int n;
        int n2;
        ajj ajj2;
        ajj[] ajjArray;
        String string;
        Node node2 = lrq.aad("SFStateObjectName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFStateObjectName' has invalid value.");
        }
        SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes = SFStateObjectConstants$StateObjectTypes.getStateObjectType(string2);
        if (sFStateObjectConstants$StateObjectTypes == null) {
            throw new aci("StateObjectName '" + string2 + "' is invalid.");
        }
        node2 = lrq.aaa("SFObjectName", node);
        int n3 = 0;
        if (node2 != null) {
            string = lrq.aay(node2);
            if (string == null || string.trim().equals("")) {
                throw new aci("Node 'SFObjectName' has invalid value.");
            }
            n3 = bbi.agj(string);
            if (n3 <= 0) {
                throw new aci("ObjectName '" + string + "' is invalid.");
            }
        }
        if ((string = lrq.aay(node2 = lrq.aad("SFKeyName", node))) == null || string.trim().equals("")) {
            throw new aci("Node 'SFKeyName' has invalid value.");
        }
        int n4 = ahw.acr(string);
        if (n4 <= 0) {
            throw new aci("KeyName '" + string + "' is invalid.");
        }
        aka aka2 = null;
        aka2 = ahw.afu(n4) ? new akc() : new aka();
        aka2.ehu = sFStateObjectConstants$StateObjectTypes;
        aka2.ObjectType = n3;
        aka2.ehv = n4;
        List list = lrq.aac("SFPropertyDefinitionGeneral", node);
        if (!list.isEmpty()) {
            ajjArray = new ajk[list.size()];
            ajj2 = null;
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    ajj2 = this.add((Node)list.get(n));
                    if (this.aaa(ajj2, ajjArray)) {
                        throw new acf("PropertyDefinition '" + ((ajk)ajj2).ass() + "' has already been added to GeneralPropertyDefinitions array.");
                    }
                    if (n != ((ajk)ajj2).edw) {
                        throw new acf("i=" + n + " PropertyDefinition.Index=" + ((ajk)ajj2).edw);
                    }
                    ajjArray[n] = ajj2;
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of propertydefinition node " + n + " failed for stateobjectdefinition '" + aka2.bfz() + "'", acf2);
                }
            }
            aka2.ehw = ajjArray;
        }
        if (!(list = lrq.aac("SFPropertyDefinitionSpecific", node)).isEmpty()) {
            ajjArray = new ajl[list.size()];
            ajj2 = null;
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    ajj2 = this.ade((Node)list.get(n));
                    if (this.aaa(ajj2, ajjArray)) {
                        throw new acf("PropertyDefinition has already been added to SpecificPropertyDefinitions array.");
                    }
                    if (n != ((ajl)ajj2).edw) {
                        throw new acf("i=" + n + " PropertyDefinition.Index=" + ((ajl)ajj2).edw);
                    }
                    ajjArray[n] = ajj2;
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("Parsing of propertydefinition node " + n + " failed for stateobjectdefinition '" + aka2.bfz() + "'", acf3);
                }
            }
            aka2.ehx = ajjArray;
        }
        return aka2;
    }

    private ajk add(Node node) {
        ajk ajk2 = new ajk();
        this.aaa(node, ajk2);
        Node node2 = lrq.aad("SFEventPropertyName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEventPropertyName' has invalid value.");
        }
        SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes = SFStateObjectConstants$EventPropertyTypes.getEventPropertyType(string);
        if (sFStateObjectConstants$EventPropertyTypes == null) {
            throw new aci("EventPropertyName '" + string + "' is invalid.");
        }
        ajk2.dhr = sFStateObjectConstants$EventPropertyTypes;
        return ajk2;
    }

    private ajl ade(Node node) {
        ajl ajl2 = new ajl();
        this.aaa(node, ajl2);
        List list = lrq.aac("SFEventPropertySet", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFEventPropertySet' nodes found.");
        }
        ahj[] ahjArray = new ahj[list.size()];
        ahj ahj2 = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                ahj2 = this.adf((Node)list.get(i));
                if (this.aaa(ahj2, ahjArray)) {
                    throw new acf("EventPropertySet " + i + " has already been added to PropertySets array.");
                }
                ahjArray[i] = ahj2;
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of eventpropertysets node " + i + " failed.", acf2);
            }
        }
        ajl2.eea = ahjArray;
        return ajl2;
    }

    private void aaa(Node node, ajj ajj2) {
        Node node2 = lrq.aad("SFIndex", node);
        int n = lrq.abd(node2);
        if (n < 0) {
            throw new aci("Node 'SFIndex' has invalid value.");
        }
        List list = lrq.aac("SFKeyName", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFKeyName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        String string = null;
        int n2 = 0;
        int n3 = list.size();
        for (int i = 0; i < n3; ++i) {
            try {
                string = lrq.aay((Node)list.get(i));
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFKeyName' at index " + i + " has invalid value.");
                }
                n2 = ahw.acr(string);
                if (n2 <= 0) {
                    throw new aci("KeyName '" + string + "' is invalid.");
                }
                if (this.aag(n2, nArray)) {
                    throw new acf("KeyType '" + string + "' has already been added to KeyTypes array.");
                }
                nArray[i] = n2;
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of keyname node " + i + " failed.", acf2);
            }
        }
        ajj2.edw = n;
        ajj2.edx = nArray;
    }

    private ahj adf(Node node) {
        Node node2 = lrq.aad("SFEventPropertyName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEventPropertyName' has invalid value.");
        }
        SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes = SFStateObjectConstants$EventPropertyTypes.getEventPropertyType(string);
        if (sFStateObjectConstants$EventPropertyTypes == null) {
            throw new aci("EventPropertyName '" + string + "' is invalid.");
        }
        List list = lrq.aac("SFPropertyName", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFPropertyName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                String string2 = lrq.aay((Node)list.get(i));
                if (string2 == null || string2.trim().equals("")) {
                    throw new aci("Node 'SFPropertyName' at index " + i + " has invalid value.");
                }
                int n2 = this.aaa(sFStateObjectConstants$EventPropertyTypes, string2);
                if (n2 <= 0) {
                    throw new acf("PropertyName '" + string2 + "' for eventproperty '" + string + "' is invalid.");
                }
                if (this.aag(n2, nArray)) {
                    throw new acf("PropertyID '" + string2 + "' has already been added to PropertyIDs array.");
                }
                nArray[i] = n2;
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of propertyname node " + i + " failed.", acf2);
            }
        }
        return new ahj(sFStateObjectConstants$EventPropertyTypes, nArray);
    }

    private boolean aaa(ahj ahj2, ahj[] ahjArray) {
        assert (ahj2 != null);
        assert (ahjArray != null);
        int n = ahjArray.length;
        for (int i = 0; i < n; ++i) {
            if (ahjArray[i] == null || !ahjArray[i].equals(ahj2)) continue;
            return true;
        }
        return false;
    }

    private boolean aaa(ajj ajj2, ajj[] ajjArray) {
        assert (ajj2 != null);
        assert (ajjArray != null);
        int n = ajjArray.length;
        for (int i = 0; i < n; ++i) {
            if (ajjArray[i] == null || !ajjArray[i].equals(ajj2)) continue;
            return true;
        }
        return false;
    }

    private boolean aag(int n, int[] nArray) {
        assert (n > 0);
        assert (nArray != null);
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            if (nArray[i] != n) continue;
            return true;
        }
        return false;
    }

    private int aaa(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, String string) {
        switch (sFStateObjectConstants$EventPropertyTypes) {
            case ATTRIBUTE: {
                if (SFAttributeTypes.acf(string)) {
                    return SFAttributeTypes.ace(string);
                }
                throw new acf("AttributeName '" + string + "' is invalid.");
            }
        }
        throw new acf("EventPropertyType '" + sFStateObjectConstants$EventPropertyTypes.name() + "' is invalid.");
    }
}

