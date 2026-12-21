// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class jmk {
    private static final hhc hLo = new hhc(0, 1, 0);

    public void a(String string, bga bga2) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, hLo);
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFStateChangeRule", node);
            if (list.isEmpty()) {
                throw new iyg("No 'SFStateChangeRule' nodes found.");
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    evq evq2 = this.dA((Node)list.get(i2));
                    bga2.a(evq2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("SFStateChangeRule " + i2 + " could not be created.", iyg2);
                }
            }
            list = jqv.h("SFOperationRule", node);
            if (list.isEmpty()) {
                throw new iyg("No 'SFOperationRule' nodes found.");
            }
            biq biq2 = bga2.LC();
            int n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    aqf aqf2 = this.dH((Node)list.get(n2));
                    biq2.a(aqf2);
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("SFOperationRule " + n2 + " could not be created.", iyg3);
                }
            }
        }
        catch (iyg iyg4) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg4);
        }
    }

    private evq dA(Node node) {
        String string = jqv.e(node, "EventName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'EventName' has invalid value.");
        }
        SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes = SFObjectStateConstants$EventTypes.getEventType(string);
        if (sFObjectStateConstants$EventTypes == null) {
            throw new fwd("EventName '" + string + "' is invalid.");
        }
        List list = jqv.h("SFRequirement", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFRequirement' nodes was found.");
        }
        ezg[] ezgArray = new ezg[list.size()];
        int n2 = ezgArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                ezgArray[i2] = this.dB((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("SFRequirement " + i2 + " could not be created.", iyg2);
            }
        }
        List list2 = jqv.h("SFStateChange", node);
        if (list2.isEmpty()) {
            throw new fwd("No 'SFStateChange' nodes was found.");
        }
        oh[] ohArray = new oh[list2.size()];
        int n3 = ohArray.length;
        for (int i3 = 0; i3 < n3; ++i3) {
            try {
                ohArray[i3] = this.dG((Node)list2.get(i3));
                continue;
            }
            catch (iyg iyg3) {
                throw new iyg("SFStateChange " + i3 + " could not be created.", iyg3);
            }
        }
        evq evq2 = new evq();
        evq2.c(sFObjectStateConstants$EventTypes);
        evq2.a(ezgArray);
        evq2.a(ohArray);
        return evq2;
    }

    private ezg dB(Node node) {
        String string = jqv.e(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'Name' has invalid value.");
        }
        int n2 = bwm.eH(string);
        ezg ezg2 = null;
        switch (n2) {
            case 1: {
                ezg2 = this.dD(node);
                break;
            }
            case 2: {
                ezg2 = this.dC(node);
                break;
            }
            case 3: {
                ezg2 = this.dE(node);
                break;
            }
            case 4: {
                ezg2 = this.dF(node);
                break;
            }
            default: {
                throw new fwd("RequirementName '" + string + "' is invalid.");
            }
        }
        boolean bl2 = jqv.h(node, "CheckInverse");
        ezg2.em(bl2);
        return ezg2;
    }

    private bqb dC(Node node) {
        String string = jqv.e(node, "ModeName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'ModeName' has invalid value.");
        }
        int n2 = bwm.ez(string);
        if (n2 <= 0) {
            throw new fwd("ModeName '" + string + "' is invalid.");
        }
        String string2 = jqv.e(node, "ModeValueName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'ModeValueName' has invalid value.");
        }
        int n3 = bwm.o(n2, string2);
        if (n3 <= 0) {
            throw new fwd("ModeValueName '" + string2 + "' is invalid.");
        }
        bqb bqb2 = new bqb();
        bqb2.bC(n2);
        bqb2.iP(n3);
        return bqb2;
    }

    private xs dD(Node node) {
        xs xs2 = new xs();
        boolean bl2 = jqv.h(node, "JumpSkillTriggered");
        xs2.ao(bl2);
        return xs2;
    }

    private llj dE(Node node) {
        llj llj2 = new llj();
        String string = jqv.j(node, "Contact");
        if (string != null) {
            llj2.Ls(1);
            boolean bl2 = Boolean.parseBoolean(string);
            llj2.oZ(bl2);
            return llj2;
        }
        string = jqv.j(node, "InTheWater");
        if (string != null) {
            llj2.Ls(2);
            boolean bl3 = Boolean.parseBoolean(string);
            llj2.oZ(bl3);
            return llj2;
        }
        string = jqv.j(node, "LadderContact");
        if (string != null) {
            llj2.Ls(3);
            boolean bl4 = Boolean.parseBoolean(string);
            llj2.oZ(bl4);
            return llj2;
        }
        string = jqv.j(node, "Rest");
        if (string != null) {
            llj2.Ls(4);
            boolean bl5 = Boolean.parseBoolean(string);
            llj2.oZ(bl5);
            return llj2;
        }
        string = jqv.j(node, "Stable");
        if (string != null) {
            llj2.Ls(5);
            boolean bl6 = Boolean.parseBoolean(string);
            llj2.oZ(bl6);
            return llj2;
        }
        throw new iyg("No PhysicsStateRequirements was found.");
    }

    private hvk dF(Node node) {
        hvk hvk2 = new hvk();
        List list = jqv.h("SFMovementSkillName", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFMovementSkillName' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            Node node2 = (Node)list.get(i2);
            String string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new fwd("Node 'SFMovementSkillName' has invalid value.");
            }
            if (string.equalsIgnoreCase("NULL")) {
                if (list.size() > 1) {
                    throw new fwd("NULL should only be used when there is only one 'SFMovementSkillName' node.");
                }
                nArray[i2] = 0;
                continue;
            }
            int n3 = gwn.bJ(node2);
            if (n3 <= 0) {
                throw new fwd("Node 'SFMovementSkillName' has invalid value.");
            }
            nArray[i2] = n3;
        }
        hvk2.N(nArray);
        return hvk2;
    }

    private oh dG(Node node) {
        String string = jqv.e(node, "ModeName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeName' has invalid value.");
        }
        int n2 = bwm.ez(string);
        if (n2 <= 0) {
            throw new fwd("ModeName '" + string + "' is invalid.");
        }
        String string2 = jqv.e(node, "ModeValueName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName' has invalid value.");
        }
        int n3 = bwm.o(n2, string2);
        if (n3 <= 0) {
            throw new fwd("ModeValueName '" + string2 + "' is invalid.");
        }
        oh oh2 = new oh();
        oh2.bC(n2);
        oh2.bD(n3);
        return oh2;
    }

    private aqf dH(Node node) {
        int n2;
        Object object;
        aqf aqf2 = new aqf();
        Node node2 = jqv.i("SFModeName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeName' has invalid value.");
        }
        int n3 = bwm.ez(string);
        if (n3 <= 0) {
            throw new fwd("ModeName '" + string + "' is invalid.");
        }
        aqf2.bC(n3);
        node2 = jqv.i("SFPreviousModeValueName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFPreviousModeValueName' has invalid value.");
        }
        if (string2.equalsIgnoreCase("Any Value")) {
            aqf2.eS(0);
        } else {
            int n4 = bwm.o(n3, string2);
            if (n4 <= 0) {
                throw new fwd("PreviousModeValueName '" + string2 + "' is invalid.");
            }
            aqf2.eS(n4);
        }
        node2 = jqv.i("SFNewModeValueName", node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFNewModeValueName' has invalid value.");
        }
        if (string3.equalsIgnoreCase("Any Value")) {
            aqf2.bD(0);
        } else {
            int n5 = bwm.o(n3, string3);
            if (n5 <= 0) {
                throw new fwd("NewModeValueName '" + string3 + "' is invalid.");
            }
            aqf2.bD(n5);
        }
        List list = jqv.h("SFOperationRequirement", node);
        if (!list.isEmpty()) {
            object = new cdr[list.size()];
            n2 = ((Object)object).length;
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    object[i2] = this.dI((Node)list.get(i2));
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("'SFOperationRequirement' " + i2 + " could not be created.", iyg2);
                }
            }
            aqf2.a((cdr[])object);
        }
        if ((object = jqv.h("SFOperationName", node)).isEmpty()) {
            throw new fwd("No 'SFOperationName' nodes was found.");
        }
        SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray = new SFObjectStateConstants$OperationTypes[object.size()];
        int n6 = sFObjectStateConstants$OperationTypesArray.length;
        for (n2 = 0; n2 < n6; ++n2) {
            try {
                String string4 = jqv.dJ((Node)object.get(n2));
                if (string4 == null || string4.trim().equals("")) {
                    throw new fwd("'SFOperationName' " + n2 + " has invalid value.");
                }
                sFObjectStateConstants$OperationTypesArray[n2] = SFObjectStateConstants$OperationTypes.getOperationType(string4);
                if (sFObjectStateConstants$OperationTypesArray[n2] != null) continue;
                throw new fwd("OperationName '" + string4 + "' is invalid.");
            }
            catch (iyg iyg3) {
                throw new iyg("'SFOperationName' " + n2 + " could not be created.", iyg3);
            }
        }
        aqf2.a(sFObjectStateConstants$OperationTypesArray);
        List list2 = jqv.h("SFEventName", node);
        if (!list2.isEmpty()) {
            SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = new SFObjectStateConstants$EventTypes[list2.size()];
            int n7 = sFObjectStateConstants$EventTypesArray.length;
            for (int i3 = 0; i3 < n7; ++i3) {
                try {
                    String string5 = jqv.dJ((Node)list2.get(i3));
                    if (string5 == null || string5.trim().equals("")) {
                        throw new fwd("'SFEventName' " + i3 + " has invalid value.");
                    }
                    sFObjectStateConstants$EventTypesArray[i3] = SFObjectStateConstants$EventTypes.getEventType(string5);
                    if (sFObjectStateConstants$EventTypesArray[i3] != null) continue;
                    throw new fwd("EventName '" + string5 + "' is invalid.");
                }
                catch (iyg iyg4) {
                    throw new iyg("'SFEventName' " + i3 + " could not be created.", iyg4);
                }
            }
            aqf2.a(sFObjectStateConstants$EventTypesArray);
        }
        return aqf2;
    }

    private cdr dI(Node node) {
        Node node2 = jqv.i("SFCheckInverse", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFCheckNewModeValue", node);
        boolean bl3 = jqv.dQ(node2);
        node2 = jqv.i("SFModeName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFModeName' has invalid value.");
        }
        int n2 = bwm.ez(string);
        if (n2 <= 0) {
            throw new fwd("ModeName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFModeValueName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFModeValueName' has invalid value.");
        }
        int n3 = bwm.o(n2, string2);
        if (n3 <= 0) {
            throw new fwd("ModeValueName '" + string2 + "' is invalid.");
        }
        cdr cdr2 = new cdr();
        cdr2.em(bl2);
        cdr2.en(bl3);
        cdr2.iP(n3);
        return cdr2;
    }
}

