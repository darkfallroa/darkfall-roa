// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class hvw {
    public static final hhc ly = new hhc(0, 1, 0);

    public void mP(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFStateObjectDefinition", node);
            if (list.isEmpty()) {
                return;
            }
            Map map2 = hsj.bwn();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    kzn kzn2 = this.da((Node)list.get(i2));
                    ckn ckn2 = kzn2.ciQ();
                    if (map2.containsKey(ckn2)) {
                        throw new iyg("StateObjectDefinition with key=" + ckn2 + " already exists.");
                    }
                    map2.put(ckn2, kzn2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of stateobjectdefinition node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private kzn da(Node node) {
        int n2;
        int n3;
        aat aat2;
        aat[] aatArray;
        String string;
        Node node2 = jqv.i("SFStateObjectName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFStateObjectName' has invalid value.");
        }
        SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes = SFStateObjectConstants$StateObjectTypes.getStateObjectType(string2);
        if (sFStateObjectConstants$StateObjectTypes == null) {
            throw new fwd("StateObjectName '" + string2 + "' is invalid.");
        }
        node2 = jqv.f("SFObjectName", node);
        int n4 = 0;
        if (node2 != null) {
            string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new fwd("Node 'SFObjectName' has invalid value.");
            }
            n4 = kiv.aB(string);
            if (n4 <= 0) {
                throw new fwd("ObjectName '" + string + "' is invalid.");
            }
        }
        if ((string = jqv.dJ(node2 = jqv.i("SFKeyName", node))) == null || string.trim().equals("")) {
            throw new fwd("Node 'SFKeyName' has invalid value.");
        }
        int n5 = awq.cV(string);
        if (n5 <= 0) {
            throw new fwd("KeyName '" + string + "' is invalid.");
        }
        kzn kzn2 = null;
        kzn2 = awq.gn(n5) ? new bns() : new kzn();
        kzn2.dHG = sFStateObjectConstants$StateObjectTypes;
        kzn2.ObjectType = n4;
        kzn2.gYN = n5;
        List list = jqv.h("SFPropertyDefinitionGeneral", node);
        if (!list.isEmpty()) {
            aatArray = new kjw[list.size()];
            aat2 = null;
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    aat2 = this.db((Node)list.get(n2));
                    if (this.a(aat2, aatArray)) {
                        throw new iyg("PropertyDefinition '" + ((kjw)aat2).getEventPropertyName() + "' has already been added to GeneralPropertyDefinitions array.");
                    }
                    if (n2 != ((kjw)aat2).dG) {
                        throw new iyg("i=" + n2 + " PropertyDefinition.Index=" + ((kjw)aat2).dG);
                    }
                    aatArray[n2] = aat2;
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of propertydefinition node " + n2 + " failed for stateobjectdefinition '" + kzn2.afP() + "'", iyg2);
                }
            }
            kzn2.kRc = aatArray;
        }
        if (!(list = jqv.h("SFPropertyDefinitionSpecific", node)).isEmpty()) {
            aatArray = new gfa[list.size()];
            aat2 = null;
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    aat2 = this.dc((Node)list.get(n2));
                    if (this.a(aat2, aatArray)) {
                        throw new iyg("PropertyDefinition has already been added to SpecificPropertyDefinitions array.");
                    }
                    if (n2 != ((gfa)aat2).dG) {
                        throw new iyg("i=" + n2 + " PropertyDefinition.Index=" + ((gfa)aat2).dG);
                    }
                    aatArray[n2] = aat2;
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("Parsing of propertydefinition node " + n2 + " failed for stateobjectdefinition '" + kzn2.afP() + "'", iyg3);
                }
            }
            kzn2.kRd = aatArray;
        }
        return kzn2;
    }

    private kjw db(Node node) {
        kjw kjw2 = new kjw();
        this.a(node, kjw2);
        Node node2 = jqv.i("SFEventPropertyName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEventPropertyName' has invalid value.");
        }
        SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes = SFStateObjectConstants$EventPropertyTypes.getEventPropertyType(string);
        if (sFStateObjectConstants$EventPropertyTypes == null) {
            throw new fwd("EventPropertyName '" + string + "' is invalid.");
        }
        kjw2.NM = sFStateObjectConstants$EventPropertyTypes;
        return kjw2;
    }

    private gfa dc(Node node) {
        gfa gfa2 = new gfa();
        this.a(node, gfa2);
        List list = jqv.h("SFEventPropertySet", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFEventPropertySet' nodes found.");
        }
        se[] seArray = new se[list.size()];
        se se2 = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                se2 = this.dd((Node)list.get(i2));
                if (this.a(se2, seArray)) {
                    throw new iyg("EventPropertySet " + i2 + " has already been added to PropertySets array.");
                }
                seArray[i2] = se2;
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of eventpropertysets node " + i2 + " failed.", iyg2);
            }
        }
        gfa2.hhp = seArray;
        return gfa2;
    }

    private void a(Node node, aat aat2) {
        Node node2 = jqv.i("SFIndex", node);
        int n2 = jqv.dO(node2);
        if (n2 < 0) {
            throw new fwd("Node 'SFIndex' has invalid value.");
        }
        List list = jqv.h("SFKeyName", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFKeyName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        String string = null;
        int n3 = 0;
        int n4 = list.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            try {
                string = jqv.dJ((Node)list.get(i2));
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFKeyName' at index " + i2 + " has invalid value.");
                }
                n3 = awq.cV(string);
                if (n3 <= 0) {
                    throw new fwd("KeyName '" + string + "' is invalid.");
                }
                if (this.d(n3, nArray)) {
                    throw new iyg("KeyType '" + string + "' has already been added to KeyTypes array.");
                }
                nArray[i2] = n3;
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of keyname node " + i2 + " failed.", iyg2);
            }
        }
        aat2.dG = n2;
        aat2.acy = nArray;
    }

    private se dd(Node node) {
        Node node2 = jqv.i("SFEventPropertyName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEventPropertyName' has invalid value.");
        }
        SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes = SFStateObjectConstants$EventPropertyTypes.getEventPropertyType(string);
        if (sFStateObjectConstants$EventPropertyTypes == null) {
            throw new fwd("EventPropertyName '" + string + "' is invalid.");
        }
        List list = jqv.h("SFPropertyName", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFPropertyName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                String string2 = jqv.dJ((Node)list.get(i2));
                if (string2 == null || string2.trim().equals("")) {
                    throw new fwd("Node 'SFPropertyName' at index " + i2 + " has invalid value.");
                }
                int n3 = this.a(sFStateObjectConstants$EventPropertyTypes, string2);
                if (n3 <= 0) {
                    throw new iyg("PropertyName '" + string2 + "' for eventproperty '" + string + "' is invalid.");
                }
                if (this.d(n3, nArray)) {
                    throw new iyg("PropertyID '" + string2 + "' has already been added to PropertyIDs array.");
                }
                nArray[i2] = n3;
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of propertyname node " + i2 + " failed.", iyg2);
            }
        }
        return new se(sFStateObjectConstants$EventPropertyTypes, nArray);
    }

    private boolean a(se se2, se[] seArray) {
        assert (se2 != null);
        assert (seArray != null);
        int n2 = seArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (seArray[i2] == null || !seArray[i2].equals(se2)) continue;
            return true;
        }
        return false;
    }

    private boolean a(aat aat2, aat[] aatArray) {
        assert (aat2 != null);
        assert (aatArray != null);
        int n2 = aatArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (aatArray[i2] == null || !aatArray[i2].equals(aat2)) continue;
            return true;
        }
        return false;
    }

    private boolean d(int n2, int[] nArray) {
        assert (n2 > 0);
        assert (nArray != null);
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (nArray[i2] != n2) continue;
            return true;
        }
        return false;
    }

    private int a(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, String string) {
        switch (sFStateObjectConstants$EventPropertyTypes) {
            case ATTRIBUTE: {
                if (nc.aj(string)) {
                    return nc.ai(string);
                }
                throw new iyg("AttributeName '" + string + "' is invalid.");
            }
        }
        throw new iyg("EventPropertyType '" + sFStateObjectConstants$EventPropertyTypes.name() + "' is invalid.");
    }
}

