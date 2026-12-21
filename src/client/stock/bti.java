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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bti
extends bte {
    public static final String nav = "cf_configure";
    public static final String naw = "cf_execute";
    public static final String nax = "cf_quarantine";
    public static final String nay = "cf_add";
    public static final String naz = "cf_remove";
    public static final String nba = "cf_replace";
    public static final SFGUID nbb = new SFGUID(65533, 1800, 1);
    public static bsz dgg;
    int fwo = 0;
    int nbc = 0;
    private TreeMap nbd = ner.rzt();
    private static final int nbe = -1;
    private static final int nbf = -2;

    private int aad(String string, int n, int n2) {
        String string2 = (String)this.naq.get("percentlow");
        int n3 = -1;
        if (string2 == null) {
            return -2;
        }
        try {
            n3 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        if (n3 < n || n3 > n2) {
            this.akq("Invalid value for '" + string + "'");
            return -1;
        }
        return n3;
    }

    @Override
    public void initialize() {
        super.initialize();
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
        for (SFNodeInfo object : sFNodeInfoArray) {
            if (object == null || object.NodeType == null || !object.NodeType.equals("Frontend")) continue;
            ++this.nbc;
        }
        if (this.jqk.equalsIgnoreCase(nav)) {
            boolean bl;
            lzn lzn2;
            String string = (String)this.naq.get("function");
            if (string == null) {
                this.akq("Required parameter function is missing");
                return;
            }
            String string2 = string;
            boolean bl2 = false;
            int n = -1;
            int n2 = -1;
            int n3 = -1;
            int n4 = -1;
            int n5 = -1;
            int n6 = -1;
            n = this.aad("percentlow", 0, 100);
            if (n == -1) {
                return;
            }
            n4 = this.aad("percenthigh", 0, 100);
            if (n4 == -1) {
                return;
            }
            n2 = this.aad("delayminlow", 0, 86400);
            if (n2 == -1) {
                return;
            }
            n5 = this.aad("delayminhigh", 0, 86400);
            if (n5 == -1) {
                return;
            }
            n3 = this.aad("delaymaxlow", 0, 86400);
            if (n3 == -1) {
                return;
            }
            n6 = this.aad("delaymaxhigh", 0, 86400);
            if (n6 == -1) {
                return;
            }
            if (n != -2) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "setpercentlow";
                lzn2.jqk = "configureclientfunc";
                lzn2.bitu = string2 + ":PercentLow:" + n;
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                boolean numberFormatException = true;
            }
            if (n4 != -2) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "setpercenthigh";
                lzn2.jqk = "configureclientfunc";
                lzn2.bitu = string2 + ":PercentHigh:" + n4;
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                boolean bl3 = true;
            }
            if (n2 != -2) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "setdelayminlow";
                lzn2.jqk = "configureclientfunc";
                lzn2.bitu = string2 + ":DelayMinLow:" + n2;
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                boolean bl4 = true;
            }
            if (n5 != -2) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "setdelayminhigh";
                lzn2.jqk = "configureclientfunc";
                lzn2.bitu = string2 + ":DelayMinHigh:" + n2;
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                boolean bl5 = true;
            }
            if (n3 != -2) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "setdelaymaxlow";
                lzn2.jqk = "configureclientfunc";
                lzn2.bitu = string2 + ":DelayMaxLow:" + n3;
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                boolean bl6 = true;
            }
            if (n6 != -2) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "setdelaymaxhigh";
                lzn2.jqk = "configureclientfunc";
                lzn2.bitu = string2 + ":DelayMaxHigh:" + n6;
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                bl = true;
            }
            if (!bl) {
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "querypercent";
                lzn2.jqk = "queryclientfunc";
                lzn2.bitu = string2 + ":PercentLow";
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "querydelaymin";
                lzn2.jqk = "queryclientfunc";
                lzn2.bitu = string2 + ":DelayMinLow";
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "querydelaymax";
                lzn2.jqk = "queryclientfunc";
                lzn2.bitu = string2 + ":DelayMaxLow";
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "querypercent";
                lzn2.jqk = "queryclientfunc";
                lzn2.bitu = string2 + ":PercentHigh";
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "querydelaymin";
                lzn2.jqk = "queryclientfunc";
                lzn2.bitu = string2 + ":DelayMinHigh";
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
                lzn2 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn2.acme = "querydelaymax";
                lzn2.jqk = "queryclientfunc";
                lzn2.bitu = string2 + ":DelayMaxHigh";
                lzn2.ajnu = true;
                this.MessageDelegator.aab(lzn2);
                ++this.fwo;
            }
            this.fwo *= this.nbc;
        } else if (this.jqk.equalsIgnoreCase(naw)) {
            String string = (String)this.naq.get("function");
            if (string == null) {
                this.akq("Required parameter function is missing");
                return;
            }
            String string3 = string;
            string = (String)this.naq.get("character");
            if (string == null) {
                this.akq("Required parameter character is missing");
                return;
            }
            String string2 = string;
            SFGUID sFGUID = dgg.akp(string2);
            if (sFGUID == null) {
                this.akq("Character '" + string2 + "' is not online");
                return;
            }
            int n = dgg.aow(sFGUID);
            if (n <= 0) {
                this.akq("Could not find client node id of Character '" + string2 + "'");
                return;
            }
            lzn lzn3 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
            lzn3.acme = "runclientfunc";
            lzn3.jqk = "runclientfunc";
            lzn3.bitu = string3 + ":" + n;
            lzn3.ajnu = true;
            this.MessageDelegator.aab(lzn3);
            this.fwo += this.nbc;
        } else if (this.jqk.equalsIgnoreCase(nax)) {
            String string = (String)this.naq.get("disable");
            int n = 0;
            if (string != null) {
                try {
                    n = Integer.parseInt(string);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                if (n < 0) {
                    this.akq("Invalid value for 'disable'");
                    return;
                }
                lzn lzn4 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
                lzn4.acme = "quarantineclient";
                lzn4.jqk = "quarantineclient";
                lzn4.bitu = "" + n;
                lzn4.ajnu = true;
                this.MessageDelegator.aab(lzn4);
                this.fwo += this.nbc;
            }
        } else if (this.jqk.equalsIgnoreCase(nay)) {
            int n;
            int n7;
            int n8;
            int n9;
            int n10;
            int n11;
            int n12;
            String string = (String)this.naq.get("function");
            if (string == null) {
                this.akq("Required parameter function is missing");
                return;
            }
            String string4 = (String)this.naq.get("file");
            if (string4 == null) {
                this.akq("Required parameter file is missing");
                return;
            }
            String string3 = (String)this.naq.get("type");
            if (string3 == null) {
                this.akq("Required parameter type is missing");
                return;
            }
            try {
                n12 = Integer.parseInt(string3);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("type is not a valid integer");
                return;
            }
            String string5 = (String)this.naq.get("delayminlow");
            if (string5 == null) {
                this.akq("Required parameter delayminlow is missing");
                return;
            }
            try {
                n11 = Integer.parseInt(string5);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("delayminlow is not a valid integer");
                return;
            }
            String string6 = (String)this.naq.get("delayminhigh");
            if (string6 == null) {
                this.akq("Required parameter delayminhigh is missing");
                return;
            }
            try {
                n10 = Integer.parseInt(string6);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("delayminhigh is not a valid integer");
                return;
            }
            String string7 = (String)this.naq.get("delaymaxlow");
            if (string7 == null) {
                this.akq("Required parameter delaymaxlow is missing");
                return;
            }
            try {
                n9 = Integer.parseInt(string7);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("delaymaxlow is not a valid integer");
                return;
            }
            String string8 = (String)this.naq.get("delaymaxhigh");
            if (string8 == null) {
                this.akq("Required parameter delaymaxhigh is missing");
                return;
            }
            try {
                n8 = Integer.parseInt(string8);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("delaymaxhigh is not a valid integer");
                return;
            }
            String string9 = (String)this.naq.get("percentlow");
            if (string9 == null) {
                this.akq("Required parameter percentlow is missing");
                return;
            }
            try {
                n7 = Integer.parseInt(string9);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("percentlow is not a valid integer");
                return;
            }
            String string10 = (String)this.naq.get("percenthigh");
            if (string10 == null) {
                this.akq("Required parameter percenthigh is missing");
                return;
            }
            try {
                n = Integer.parseInt(string10);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("percenthigh is not a valid integer");
                return;
            }
            lzn lzn5 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
            lzn5.acme = "addfunc";
            lzn5.jqk = "addfunc";
            lzn5.bitu = string + ":" + string4 + ":" + n12 + ":" + n7 + ":" + n11 + ":" + n9 + ":" + n + ":" + n10 + ":" + n8;
            lzn5.ajnu = true;
            this.MessageDelegator.aab(lzn5);
            this.fwo += this.nbc;
        } else if (this.jqk.equalsIgnoreCase(naz)) {
            String string = (String)this.naq.get("function");
            if (string == null) {
                this.akq("Required parameter function is missing");
                return;
            }
            lzn lzn5 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
            lzn5.acme = "removefunc";
            lzn5.jqk = "removefunc";
            lzn5.bitu = string;
            lzn5.ajnu = true;
            this.MessageDelegator.aab(lzn5);
            this.fwo += this.nbc;
        } else if (this.jqk.equalsIgnoreCase(nba)) {
            String string = (String)this.naq.get("function");
            if (string == null) {
                this.akq("Required parameter function is missing");
                return;
            }
            String string5 = (String)this.naq.get("file");
            if (string5 == null) {
                this.akq("Required parameter file is missing");
                return;
            }
            lzn lzn6 = (lzn)this.MessageDelegator.aaq(273, this.getGUID(), nbb);
            lzn6.acme = "replacefunc";
            lzn6.jqk = "replacefunc";
            lzn6.bitu = string + ":" + string5;
            lzn6.ajnu = true;
            this.MessageDelegator.aab(lzn6);
            this.fwo += this.nbc;
        } else {
            this.akq("Unknown command '" + this.jqk + "'");
            return;
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 274: {
                this.aaa((lzo)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(lzo lzo2) {
        --this.fwo;
        HashSet hashSet = (HashSet)this.nbd.get(lzo2.aej().getNodeID());
        if (hashSet == null) {
            hashSet = (HashSet)ner.rzl();
            this.nbd.put(lzo2.aej().getNodeID(), hashSet);
        }
        hashSet.add(lzo2);
        if (this.fwo == 0) {
            if (this.jqk.equals(nav)) {
                this.ezl();
            } else if (this.jqk.equals(naw)) {
                this.ezm();
            } else if (this.jqk.equals(nax)) {
                this.ezm();
            } else if (this.jqk.equals(nay)) {
                this.ezm();
            } else if (this.jqk.equals(naz)) {
                this.ezm();
            } else if (this.jqk.equals(nba)) {
                this.ezm();
            }
            this.ezk();
        }
    }

    private void ezl() {
        TreeMap treeMap = ner.rzt();
        for (Serializable serializable : this.nbd.keySet()) {
            HashSet hashSet = (HashSet)this.nbd.get(serializable);
            TreeMap treeMap2 = ner.rzt();
            treeMap.put(serializable, treeMap2);
            treeMap2.put("nodeid", "" + serializable);
            for (lzo lzo2 : hashSet) {
                StringTokenizer stringTokenizer = new StringTokenizer(lzo2.bitv, ":");
                ArrayList arrayList = ner.rzj();
                while (stringTokenizer.hasMoreTokens()) {
                    arrayList.add(stringTokenizer.nextToken());
                }
                if (arrayList.size() == 3) {
                    treeMap2.put("funcname", (String)arrayList.get(0));
                    treeMap2.put(((String)arrayList.get(1)).toLowerCase(), (String)arrayList.get(2));
                    continue;
                }
                treeMap2.put("response", lzo2.bitv);
            }
        }
        for (Serializable serializable : treeMap.values()) {
            this.aal((Map)((Object)serializable));
        }
    }

    private void ezm() {
        TreeMap treeMap = ner.rzt();
        for (Serializable serializable : this.nbd.keySet()) {
            HashSet hashSet = (HashSet)this.nbd.get(serializable);
            TreeMap treeMap2 = ner.rzt();
            treeMap.put(serializable, treeMap2);
            treeMap2.put("nodeid", "" + serializable);
            for (lzo lzo2 : hashSet) {
                treeMap2.put("result", lzo2.bitv);
            }
        }
        for (Serializable serializable : treeMap.values()) {
            this.aal((Map)((Object)serializable));
        }
    }
}

