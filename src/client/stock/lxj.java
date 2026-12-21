// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class lxj {
    private static final nmk biki = new nmk(0, 1, 0);

    public void aaa(String string, cnx cnx2) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, biki);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFStateChangeRule", node);
            if (list.isEmpty()) {
                throw new acf("No 'SFStateChangeRule' nodes found.");
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    coo coo2 = this.aic((Node)list.get(i));
                    cnx2.aaa(coo2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("SFStateChangeRule " + i + " could not be created.", acf2);
                }
            }
            list = lrq.aac("SFOperationRule", node);
            if (list.isEmpty()) {
                throw new acf("No 'SFOperationRule' nodes found.");
            }
            cop cop2 = cnx2.gos();
            int n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    coc coc2 = this.aij((Node)list.get(n));
                    cop2.aaa(coc2);
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("SFOperationRule " + n + " could not be created.", acf3);
                }
            }
        }
        catch (acf acf4) {
            throw new acf("Parsing of file '" + string + "' failed.", acf4);
        }
    }

    private coo aic(Node node) {
        String string = lrq.aaa(node, "EventName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'EventName' has invalid value.");
        }
        SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.getEventType(string);
        if (sFObjectStateConstants$EventTypes == null) {
            throw new aci("EventName '" + string + "' is invalid.");
        }
        List list = lrq.aac("SFRequirement", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFRequirement' nodes was found.");
        }
        col[] colArray = new col[list.size()];
        int n = colArray.length;
        for (int i = 0; i < n; ++i) {
            try {
                colArray[i] = this.aid((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("SFRequirement " + i + " could not be created.", acf2);
            }
        }
        List list2 = lrq.aac("SFStateChange", node);
        if (list2.isEmpty()) {
            throw new aci("No 'SFStateChange' nodes was found.");
        }
        com[] comArray = new com[list2.size()];
        int n2 = comArray.length;
        for (int i = 0; i < n2; ++i) {
            try {
                comArray[i] = this.aii((Node)list2.get(i));
                continue;
            }
            catch (acf acf3) {
                throw new acf("SFStateChange " + i + " could not be created.", acf3);
            }
        }
        coo coo2 = new coo();
        coo2.aac(sFObjectStateConstants$EventTypes);
        coo2.aaa(colArray);
        coo2.aaa(comArray);
        return coo2;
    }

    private col aid(Node node) {
        String string = lrq.aaa(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'Name' has invalid value.");
        }
        int n = SFObjectStateConstants.anv(string);
        col col2 = null;
        switch (n) {
            case 1: {
                col2 = this.aif(node);
                break;
            }
            case 2: {
                col2 = this.aie(node);
                break;
            }
            case 3: {
                col2 = this.aig(node);
                break;
            }
            case 4: {
                col2 = this.aih(node);
                break;
            }
            default: {
                throw new aci("RequirementName '" + string + "' is invalid.");
            }
        }
        boolean bl = lrq.aad(node, "CheckInverse");
        col2.anx(bl);
        return col2;
    }

    private cnz aie(Node node) {
        String string = lrq.aaa(node, "ModeName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'ModeName' has invalid value.");
        }
        int n = SFObjectStateConstants.ann(string);
        if (n <= 0) {
            throw new aci("ModeName '" + string + "' is invalid.");
        }
        String string2 = lrq.aaa(node, "ModeValueName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'ModeValueName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.aaj(n, string2);
        if (n2 <= 0) {
            throw new aci("ModeValueName '" + string2 + "' is invalid.");
        }
        cnz cnz2 = new cnz();
        cnz2.anu(n);
        cnz2.any(n2);
        return cnz2;
    }

    private cno aif(Node node) {
        cno cno2 = new cno();
        boolean bl = lrq.aad(node, "JumpSkillTriggered");
        cno2.anq(bl);
        return cno2;
    }

    private cof aig(Node node) {
        cof cof2 = new cof();
        String string = lrq.aaf(node, "Contact");
        if (string != null) {
            cof2.bgn(1);
            boolean bl = Boolean.parseBoolean(string);
            cof2.anv(bl);
            return cof2;
        }
        string = lrq.aaf(node, "InTheWater");
        if (string != null) {
            cof2.bgn(2);
            boolean bl = Boolean.parseBoolean(string);
            cof2.anv(bl);
            return cof2;
        }
        string = lrq.aaf(node, "LadderContact");
        if (string != null) {
            cof2.bgn(3);
            boolean bl = Boolean.parseBoolean(string);
            cof2.anv(bl);
            return cof2;
        }
        string = lrq.aaf(node, "Rest");
        if (string != null) {
            cof2.bgn(4);
            boolean bl = Boolean.parseBoolean(string);
            cof2.anv(bl);
            return cof2;
        }
        string = lrq.aaf(node, "Stable");
        if (string != null) {
            cof2.bgn(5);
            boolean bl = Boolean.parseBoolean(string);
            cof2.anv(bl);
            return cof2;
        }
        throw new acf("No PhysicsStateRequirements was found.");
    }

    private cnu aih(Node node) {
        cnu cnu2 = new cnu();
        List list = lrq.aac("SFMovementSkillName", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFMovementSkillName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            Node node2 = (Node)list.get(i);
            String string = lrq.aay(node2);
            if (string == null || string.trim().equals("")) {
                throw new aci("Node 'SFMovementSkillName' has invalid value.");
            }
            if (string.equalsIgnoreCase("NULL")) {
                if (list.size() > 1) {
                    throw new aci("NULL should only be used when there is only one 'SFMovementSkillName' node.");
                }
                nArray[i] = 0;
                continue;
            }
            int n2 = lyt.alm(node2);
            if (n2 <= 0) {
                throw new aci("Node 'SFMovementSkillName' has invalid value.");
            }
            nArray[i] = n2;
        }
        cnu2.abd(nArray);
        return cnu2;
    }

    private com aii(Node node) {
        String string = lrq.aaa(node, "ModeName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeName' has invalid value.");
        }
        int n = SFObjectStateConstants.ann(string);
        if (n <= 0) {
            throw new aci("ModeName '" + string + "' is invalid.");
        }
        String string2 = lrq.aaa(node, "ModeValueName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFModeValueName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.aaj(n, string2);
        if (n2 <= 0) {
            throw new aci("ModeValueName '" + string2 + "' is invalid.");
        }
        com com2 = new com();
        com2.anu(n);
        com2.bgl(n2);
        return com2;
    }

    private coc aij(Node node) {
        int n;
        Object object;
        coc coc2 = new coc();
        Node node2 = lrq.aad("SFModeName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.ann(string);
        if (n2 <= 0) {
            throw new aci("ModeName '" + string + "' is invalid.");
        }
        coc2.anu(n2);
        node2 = lrq.aad("SFPreviousModeValueName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFPreviousModeValueName' has invalid value.");
        }
        if (string2.equalsIgnoreCase("Any Value")) {
            coc2.bgk(0);
        } else {
            int n3 = SFObjectStateConstants.aaj(n2, string2);
            if (n3 <= 0) {
                throw new aci("PreviousModeValueName '" + string2 + "' is invalid.");
            }
            coc2.bgk(n3);
        }
        node2 = lrq.aad("SFNewModeValueName", node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFNewModeValueName' has invalid value.");
        }
        if (string3.equalsIgnoreCase("Any Value")) {
            coc2.bgl(0);
        } else {
            int n4 = SFObjectStateConstants.aaj(n2, string3);
            if (n4 <= 0) {
                throw new aci("NewModeValueName '" + string3 + "' is invalid.");
            }
            coc2.bgl(n4);
        }
        List list = lrq.aac("SFOperationRequirement", node);
        if (!list.isEmpty()) {
            object = new cob[list.size()];
            n = ((Object)object).length;
            for (int i = 0; i < n; ++i) {
                try {
                    object[i] = this.aik((Node)list.get(i));
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("'SFOperationRequirement' " + i + " could not be created.", acf2);
                }
            }
            coc2.aaa((cob[])object);
        }
        if ((object = lrq.aac("SFOperationName", node)).isEmpty()) {
            throw new aci("No 'SFOperationName' nodes was found.");
        }
        SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray = new SFObjectStateConstants$OperationTypes[object.size()];
        int n5 = sFObjectStateConstants$OperationTypesArray.length;
        for (n = 0; n < n5; ++n) {
            try {
                String string4 = lrq.aay((Node)object.get(n));
                if (string4 == null || string4.trim().equals("")) {
                    throw new aci("'SFOperationName' " + n + " has invalid value.");
                }
                sFObjectStateConstants$OperationTypesArray[n] = SFObjectStateConstants$OperationTypes.getOperationType(string4);
                if (sFObjectStateConstants$OperationTypesArray[n] != null) continue;
                throw new aci("OperationName '" + string4 + "' is invalid.");
            }
            catch (acf acf3) {
                throw new acf("'SFOperationName' " + n + " could not be created.", acf3);
            }
        }
        coc2.aaa(sFObjectStateConstants$OperationTypesArray);
        List list2 = lrq.aac("SFEventName", node);
        if (!list2.isEmpty()) {
            SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = new SFObjectStateConstants$EventTypes[list2.size()];
            int n6 = sFObjectStateConstants$EventTypesArray.length;
            for (int i = 0; i < n6; ++i) {
                try {
                    String string5 = lrq.aay((Node)list2.get(i));
                    if (string5 == null || string5.trim().equals("")) {
                        throw new aci("'SFEventName' " + i + " has invalid value.");
                    }
                    sFObjectStateConstants$EventTypesArray[i] = SFObjectStateConstants$EventTypes.getEventType(string5);
                    if (sFObjectStateConstants$EventTypesArray[i] != null) continue;
                    throw new aci("EventName '" + string5 + "' is invalid.");
                }
                catch (acf acf4) {
                    throw new acf("'SFEventName' " + i + " could not be created.", acf4);
                }
            }
            coc2.aaa(sFObjectStateConstants$EventTypesArray);
        }
        return coc2;
    }

    private cob aik(Node node) {
        Node node2 = lrq.aad("SFCheckInverse", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFCheckNewModeValue", node);
        boolean bl2 = lrq.abf(node2);
        node2 = lrq.aad("SFModeName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFModeName' has invalid value.");
        }
        int n = SFObjectStateConstants.ann(string);
        if (n <= 0) {
            throw new aci("ModeName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFModeValueName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFModeValueName' has invalid value.");
        }
        int n2 = SFObjectStateConstants.aaj(n, string2);
        if (n2 <= 0) {
            throw new aci("ModeValueName '" + string2 + "' is invalid.");
        }
        cob cob2 = new cob();
        cob2.ans(bl);
        cob2.ant(bl2);
        cob2.any(n2);
        return cob2;
    }
}

