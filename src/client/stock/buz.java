// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class buz
extends bte {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        this.Active = true;
        String string = (String)this.naq.get("nodeid");
        String string2 = (String)this.naq.get("ms");
        if (string == null || string2 == null) {
            this.akq("Required parameters: nodeid=regex ms=milliseconds");
            return;
        }
        int n = -1;
        try {
            n = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("Invalid ms value '" + string2 + "' - not an integer");
            return;
        }
        if (n < 0 || n > 1000) {
            this.akq("ms value " + n + " out of range, [0-1000> accepted");
            return;
        }
        Pattern pattern = null;
        try {
            pattern = Pattern.compile(string);
        }
        catch (PatternSyntaxException patternSyntaxException) {
            this.akq("nodeid regular expression '" + string + "' is invalid");
            return;
        }
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(net.aagg);
        if (sFObject == null || !(sFObject instanceof ahn)) {
            this.akq("Could not find SFGamelogicDistributor");
            return;
        }
        ahn ahn2 = (ahn)sFObject;
        SFNodeInfo[] sFNodeInfoArray = ahn2.getNodeInfoObjects();
        if (sFNodeInfoArray == null) {
            this.akq("Could not get node info array");
            return;
        }
        TreeSet treeSet = ner.rzu();
        for (SFNodeInfo object2 : sFNodeInfoArray) {
            if (object2 == null || !pattern.matcher((CharSequence)(object = "" + object2.NodeID)).matches()) continue;
            treeSet.add(object2.NodeID);
        }
        if (pattern.matcher("" + this.getGUID().getNodeID()).matches()) {
            treeSet.add(this.getGUID().getNodeID());
        }
        if (treeSet.isEmpty()) {
            this.akq("No node IDs matches expression '" + string + "'");
            return;
        }
        String string3 = null;
        for (Integer n2 : treeSet) {
            object = (map)this.MessageDelegator.aaq(279, this.getGUID(), new SFGUID(n2, 1800, 2));
            ((map)object).ajxt = 1;
            ((map)object).biun = n;
            this.MessageDelegator.aab((SFMiddlewareMessage)object);
            if (string3 == null) {
                string3 = "" + n2;
                continue;
            }
            string3 = string3 + "," + n2;
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("affected", string3);
        this.aal(treeMap);
        this.ezk();
    }
}

