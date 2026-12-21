// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class gcy
extends awl {
    public static final String heh = "cf_configure";
    public static final String hei = "cf_execute";
    public static final String hej = "cf_quarantine";
    public static final String hek = "cf_add";
    public static final String hel = "cf_remove";
    public static final String hem = "cf_replace";
    public static final SFGUID cxC = new SFGUID(65533, 1800, 1);
    public static krk boi;
    int LL = 0;
    int hen = 0;
    private TreeMap heo = kvs.cgJ();
    private static final int hep = -1;
    private static final int heq = -2;

    private int m(String string, int n2, int n3) {
        String string2 = (String)this.bmO.get("percentlow");
        int n4 = -1;
        if (string2 == null) {
            return -2;
        }
        try {
            n4 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n4 < n2 || n4 > n3) {
            this.cU("Invalid value for '" + string + "'");
            return -1;
        }
        return n4;
    }

    @Override
    public void initialize() {
        super.initialize();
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
        for (SFNodeInfo object2 : sFNodeInfoArray) {
            if (object2 == null || object2.NodeType == null || !object2.NodeType.equals("Frontend")) continue;
            ++this.hen;
        }
        if (this.bmM.equalsIgnoreCase(heh)) {
            boolean bl2;
            dsw dsw2;
            String string = (String)this.bmO.get("function");
            if (string == null) {
                this.cU("Required parameter function is missing");
                return;
            }
            String string2 = string;
            boolean bl22 = false;
            int n2 = -1;
            int n3 = -1;
            int n4 = -1;
            int n5 = -1;
            int n6 = -1;
            int n7 = -1;
            n2 = this.m("percentlow", 0, 100);
            if (n2 == -1) {
                return;
            }
            n5 = this.m("percenthigh", 0, 100);
            if (n5 == -1) {
                return;
            }
            n3 = this.m("delayminlow", 0, 86400);
            if (n3 == -1) {
                return;
            }
            n6 = this.m("delayminhigh", 0, 86400);
            if (n6 == -1) {
                return;
            }
            n4 = this.m("delaymaxlow", 0, 86400);
            if (n4 == -1) {
                return;
            }
            n7 = this.m("delaymaxhigh", 0, 86400);
            if (n7 == -1) {
                return;
            }
            if (n2 != -2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "setpercentlow";
                dsw2.bmM = "configureclientfunc";
                dsw2.eyn = string2 + ":PercentLow:" + n2;
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                boolean numberFormatException = true;
            }
            if (n5 != -2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "setpercenthigh";
                dsw2.bmM = "configureclientfunc";
                dsw2.eyn = string2 + ":PercentHigh:" + n5;
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                boolean bl3 = true;
            }
            if (n3 != -2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "setdelayminlow";
                dsw2.bmM = "configureclientfunc";
                dsw2.eyn = string2 + ":DelayMinLow:" + n3;
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                boolean bl4 = true;
            }
            if (n6 != -2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "setdelayminhigh";
                dsw2.bmM = "configureclientfunc";
                dsw2.eyn = string2 + ":DelayMinHigh:" + n3;
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                boolean bl5 = true;
            }
            if (n4 != -2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "setdelaymaxlow";
                dsw2.bmM = "configureclientfunc";
                dsw2.eyn = string2 + ":DelayMaxLow:" + n4;
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                boolean bl6 = true;
            }
            if (n7 != -2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "setdelaymaxhigh";
                dsw2.bmM = "configureclientfunc";
                dsw2.eyn = string2 + ":DelayMaxHigh:" + n7;
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                bl2 = true;
            }
            if (!bl2) {
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "querypercent";
                dsw2.bmM = "queryclientfunc";
                dsw2.eyn = string2 + ":PercentLow";
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "querydelaymin";
                dsw2.bmM = "queryclientfunc";
                dsw2.eyn = string2 + ":DelayMinLow";
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "querydelaymax";
                dsw2.bmM = "queryclientfunc";
                dsw2.eyn = string2 + ":DelayMaxLow";
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "querypercent";
                dsw2.bmM = "queryclientfunc";
                dsw2.eyn = string2 + ":PercentHigh";
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "querydelaymin";
                dsw2.bmM = "queryclientfunc";
                dsw2.eyn = string2 + ":DelayMinHigh";
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
                dsw2 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw2.ID = "querydelaymax";
                dsw2.bmM = "queryclientfunc";
                dsw2.eyn = string2 + ":DelayMaxHigh";
                dsw2.awP = true;
                this.MessageDelegator.b(dsw2);
                ++this.LL;
            }
            this.LL *= this.hen;
        } else if (this.bmM.equalsIgnoreCase(hei)) {
            String string = (String)this.bmO.get("function");
            if (string == null) {
                this.cU("Required parameter function is missing");
                return;
            }
            String string3 = string;
            string = (String)this.bmO.get("character");
            if (string == null) {
                this.cU("Required parameter character is missing");
                return;
            }
            String string2 = string;
            SFGUID sFGUID = boi.qT(string2);
            if (sFGUID == null) {
                this.cU("Character '" + string2 + "' is not online");
                return;
            }
            int n8 = boi.mk(sFGUID);
            if (n8 <= 0) {
                this.cU("Could not find client node id of Character '" + string2 + "'");
                return;
            }
            dsw dsw3 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
            dsw3.ID = "runclientfunc";
            dsw3.bmM = "runclientfunc";
            dsw3.eyn = string3 + ":" + n8;
            dsw3.awP = true;
            this.MessageDelegator.b(dsw3);
            this.LL += this.hen;
        } else if (this.bmM.equalsIgnoreCase(hej)) {
            String string = (String)this.bmO.get("disable");
            int n9 = 0;
            if (string != null) {
                try {
                    n9 = Integer.parseInt(string);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                if (n9 < 0) {
                    this.cU("Invalid value for 'disable'");
                    return;
                }
                dsw dsw4 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
                dsw4.ID = "quarantineclient";
                dsw4.bmM = "quarantineclient";
                dsw4.eyn = "" + n9;
                dsw4.awP = true;
                this.MessageDelegator.b(dsw4);
                this.LL += this.hen;
            }
        } else if (this.bmM.equalsIgnoreCase(hek)) {
            int n9;
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            int n15;
            String string = (String)this.bmO.get("function");
            if (string == null) {
                this.cU("Required parameter function is missing");
                return;
            }
            String string4 = (String)this.bmO.get("file");
            if (string4 == null) {
                this.cU("Required parameter file is missing");
                return;
            }
            String string3 = (String)this.bmO.get("type");
            if (string3 == null) {
                this.cU("Required parameter type is missing");
                return;
            }
            try {
                n15 = Integer.parseInt(string3);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("type is not a valid integer");
                return;
            }
            String string5 = (String)this.bmO.get("delayminlow");
            if (string5 == null) {
                this.cU("Required parameter delayminlow is missing");
                return;
            }
            try {
                n14 = Integer.parseInt(string5);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("delayminlow is not a valid integer");
                return;
            }
            String string6 = (String)this.bmO.get("delayminhigh");
            if (string6 == null) {
                this.cU("Required parameter delayminhigh is missing");
                return;
            }
            try {
                n13 = Integer.parseInt(string6);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("delayminhigh is not a valid integer");
                return;
            }
            String string7 = (String)this.bmO.get("delaymaxlow");
            if (string7 == null) {
                this.cU("Required parameter delaymaxlow is missing");
                return;
            }
            try {
                n12 = Integer.parseInt(string7);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("delaymaxlow is not a valid integer");
                return;
            }
            String string8 = (String)this.bmO.get("delaymaxhigh");
            if (string8 == null) {
                this.cU("Required parameter delaymaxhigh is missing");
                return;
            }
            try {
                n11 = Integer.parseInt(string8);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("delaymaxhigh is not a valid integer");
                return;
            }
            String string9 = (String)this.bmO.get("percentlow");
            if (string9 == null) {
                this.cU("Required parameter percentlow is missing");
                return;
            }
            try {
                n10 = Integer.parseInt(string9);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("percentlow is not a valid integer");
                return;
            }
            String string10 = (String)this.bmO.get("percenthigh");
            if (string10 == null) {
                this.cU("Required parameter percenthigh is missing");
                return;
            }
            try {
                n9 = Integer.parseInt(string10);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("percenthigh is not a valid integer");
                return;
            }
            dsw dsw5 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
            dsw5.ID = "addfunc";
            dsw5.bmM = "addfunc";
            dsw5.eyn = string + ":" + string4 + ":" + n15 + ":" + n10 + ":" + n14 + ":" + n12 + ":" + n9 + ":" + n13 + ":" + n11;
            dsw5.awP = true;
            this.MessageDelegator.b(dsw5);
            this.LL += this.hen;
        } else if (this.bmM.equalsIgnoreCase(hel)) {
            String string = (String)this.bmO.get("function");
            if (string == null) {
                this.cU("Required parameter function is missing");
                return;
            }
            dsw dsw5 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
            dsw5.ID = "removefunc";
            dsw5.bmM = "removefunc";
            dsw5.eyn = string;
            dsw5.awP = true;
            this.MessageDelegator.b(dsw5);
            this.LL += this.hen;
        } else if (this.bmM.equalsIgnoreCase(hem)) {
            String string = (String)this.bmO.get("function");
            if (string == null) {
                this.cU("Required parameter function is missing");
                return;
            }
            String string5 = (String)this.bmO.get("file");
            if (string5 == null) {
                this.cU("Required parameter file is missing");
                return;
            }
            dsw dsw6 = (dsw)this.MessageDelegator.b(273, this.getGUID(), cxC);
            dsw6.ID = "replacefunc";
            dsw6.bmM = "replacefunc";
            dsw6.eyn = string + ":" + string5;
            dsw6.awP = true;
            this.MessageDelegator.b(dsw6);
            this.LL += this.hen;
        } else {
            this.cU("Unknown command '" + this.bmM + "'");
            return;
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 274: {
                this.a((dpc)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(dpc dpc2) {
        --this.LL;
        HashSet hashSet = (HashSet)this.heo.get(dpc2.cC().getNodeID());
        if (hashSet == null) {
            hashSet = (HashSet)kvs.cgA();
            this.heo.put(dpc2.cC().getNodeID(), hashSet);
        }
        hashSet.add(dpc2);
        if (this.LL == 0) {
            if (this.bmM.equals(heh)) {
                this.bbl();
            } else if (this.bmM.equals(hei)) {
                this.bbm();
            } else if (this.bmM.equals(hej)) {
                this.bbm();
            } else if (this.bmM.equals(hek)) {
                this.bbm();
            } else if (this.bmM.equals(hel)) {
                this.bbm();
            } else if (this.bmM.equals(hem)) {
                this.bbm();
            }
            this.FS();
        }
    }

    private void bbl() {
        TreeMap treeMap = kvs.cgJ();
        for (Serializable serializable : this.heo.keySet()) {
            HashSet hashSet = (HashSet)this.heo.get(serializable);
            TreeMap treeMap2 = kvs.cgJ();
            treeMap.put(serializable, treeMap2);
            treeMap2.put("nodeid", "" + serializable);
            for (dpc dpc2 : hashSet) {
                StringTokenizer stringTokenizer = new StringTokenizer(dpc2.eyo, ":");
                ArrayList arrayList = kvs.cgy();
                while (stringTokenizer.hasMoreTokens()) {
                    arrayList.add(stringTokenizer.nextToken());
                }
                if (arrayList.size() == 3) {
                    treeMap2.put("funcname", arrayList.get(0));
                    treeMap2.put(((String)arrayList.get(1)).toLowerCase(), arrayList.get(2));
                    continue;
                }
                treeMap2.put("response", dpc2.eyo);
            }
        }
        for (Serializable serializable : treeMap.values()) {
            this.c((Map)((Object)serializable));
        }
    }

    private void bbm() {
        TreeMap treeMap = kvs.cgJ();
        for (Serializable serializable : this.heo.keySet()) {
            HashSet hashSet = (HashSet)this.heo.get(serializable);
            TreeMap treeMap2 = kvs.cgJ();
            treeMap.put(serializable, treeMap2);
            treeMap2.put("nodeid", "" + serializable);
            for (dpc dpc2 : hashSet) {
                treeMap2.put("result", dpc2.eyo);
            }
        }
        for (Serializable serializable : treeMap.values()) {
            this.c((Map)((Object)serializable));
        }
    }
}

