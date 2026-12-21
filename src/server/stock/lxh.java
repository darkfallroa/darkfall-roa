// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lxh
extends awl {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        this.Active = true;
        String string = (String)this.bmO.get("nodeid");
        String string2 = (String)this.bmO.get("ms");
        if (string == null || string2 == null) {
            this.cU("Required parameters: nodeid=regex ms=milliseconds");
            return;
        }
        int n2 = -1;
        try {
            n2 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("Invalid ms value '" + string2 + "' - not an integer");
            return;
        }
        if (n2 < 0 || n2 > 1000) {
            this.cU("ms value " + n2 + " out of range, [0-1000> accepted");
            return;
        }
        Pattern pattern = null;
        try {
            pattern = Pattern.compile(string);
        }
        catch (PatternSyntaxException patternSyntaxException) {
            this.cU("nodeid regular expression '" + string + "' is invalid");
            return;
        }
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(bvd.cWf);
        if (kof2 == null || !(kof2 instanceof ewj)) {
            this.cU("Could not find SFGamelogicDistributor");
            return;
        }
        ewj ewj2 = (ewj)kof2;
        SFNodeInfo[] sFNodeInfoArray = ewj2.getNodeInfoObjects();
        if (sFNodeInfoArray == null) {
            this.cU("Could not get node info array");
            return;
        }
        TreeSet treeSet = kvs.cgK();
        for (SFNodeInfo object2 : sFNodeInfoArray) {
            if (object2 == null || !pattern.matcher((CharSequence)(object = "" + object2.NodeID)).matches()) continue;
            treeSet.add(object2.NodeID);
        }
        if (pattern.matcher("" + this.getGUID().getNodeID()).matches()) {
            treeSet.add(this.getGUID().getNodeID());
        }
        if (treeSet.isEmpty()) {
            this.cU("No node IDs matches expression '" + string + "'");
            return;
        }
        String string3 = null;
        for (Integer n3 : treeSet) {
            object = (lro)this.MessageDelegator.b(279, this.getGUID(), new SFGUID(n3, 1800, 2));
            ((lro)object).sH = 1;
            ((lro)object).kLq = n2;
            this.MessageDelegator.b((SFMiddlewareMessage)object);
            if (string3 == null) {
                string3 = "" + n3;
                continue;
            }
            string3 = string3 + "," + n3;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("affected", string3);
        this.c(treeMap);
        this.FS();
    }
}

