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
import spenefett.gamelogic.message.SFMessageBase;

public class bus
extends bte {
    private int ncq = 0;

    private Float aks(String string) {
        String string2 = (String)this.naq.get(string);
        if (string2 == null) {
            return null;
        }
        Float f = null;
        try {
            f = Float.valueOf(Float.parseFloat(string2));
        }
        catch (NumberFormatException numberFormatException) {
            throw new acf("Invalid value for " + string + " parameter - must be a float");
        }
        return f;
    }

    private Integer akt(String string) {
        String string2 = (String)this.naq.get(string);
        if (string2 == null) {
            return null;
        }
        Integer n = null;
        try {
            n = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new acf("Invalid value for " + string + " parameter - must be an integer");
        }
        return n;
    }

    private Boolean aku(String string) {
        String string2 = (String)this.naq.get(string);
        if (string2 == null) {
            return null;
        }
        if (string2.equalsIgnoreCase("true")) {
            return true;
        }
        if (string2.equalsIgnoreCase("false")) {
            return false;
        }
        throw new acf("Invalid value for " + string + " parameter - must be true or false");
    }

    @Override
    public void initialize() {
        Object object;
        super.initialize();
        this.Active = true;
        String string = (String)this.naq.get("nodeid");
        if (string == null) {
            this.akq("Parameters: nodeid=regex [NodeEnabled=false/true] [NodeMinFPS=F] [NodeHysteresisFPS=F] [NodeObjectCountMin=F] [NodeObjectCountMax=F] [NodeObjectCountReductionPerMinute=F] [NodeObjectCountIncreasePerMinute=F] [NodeMinObjectCountChangePerRun=F] [NodeMaxObjectCountChangePerRun=F] [ClientEnabled=true/false] [ClientInnerAOIMin=F] [ClientInnerAOIMax=F] [ClientAOIReductionPerMinute=F] [ClientAOIIncreasePerMinute=F] [ClientObjectCountHysteresis=F] [ClientMinAOIChangePerRun=F] [ClientMaxAOIChangePerRun=F]");
            return;
        }
        gvb gvb2 = (gvb)this.MessageDelegator.aap(21770, this.getGUID(), this.getGUID());
        try {
            Float f;
            Boolean bl = this.aku("NodeEnabled");
            if (bl != null) {
                gvb2.ajxs = true;
                gvb2.ajxt |= 1;
                gvb2.doe = bl;
            }
            if ((f = this.aks("NodeTargetFPS")) != null) {
                if (f.floatValue() < 5.0f || f.floatValue() > 50.0f) {
                    this.akq("valid range for NodeTargetFPS is [5,50]");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 2;
                gvb2.dof = f.floatValue();
            }
            if ((f = this.aks("NodeHysteresisFPS")) != null) {
                if (f.floatValue() < 0.0f || f.floatValue() > 10.0f) {
                    this.akq("valid range for NodeHysteresisFPS is [0.0, 10.0]");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 4;
                gvb2.dog = f.floatValue();
            }
            if ((f = this.aks("NodeObjectCountMin")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 300.0f) {
                    this.akq("valid range for NodeObjectCountMin is [10.0, 300.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 8;
                gvb2.doh = f.floatValue();
            }
            if ((f = this.aks("UseNodeObjectCountMax")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 500.0f) {
                    this.akq("valid range for NodeObjectCountMax is [10.0, 500.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x10;
                gvb2.doi = f.floatValue();
            }
            if ((f = this.aks("NodeObjectCountReductionPerMinute")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 1000.0f) {
                    this.akq("valid range for NodeObjectCountReductionPerMinute is [10.0f, 1000.0f]");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x20;
                gvb2.doj = f.floatValue();
            }
            if ((f = this.aks("NodeObjectCountIncreasePerMinute")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 1000.0f) {
                    this.akq("valid range for NodeObjectCountIncreasePerMinute is [10.0f, 1000.0]");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x40;
                gvb2.dok = f.floatValue();
            }
            if ((f = this.aks("NodeMinObjectCountChangePerRun")) != null) {
                if (f.floatValue() < 0.0f || f.floatValue() > 10.0f) {
                    this.akq("valid range for NodeMinObjectCountChangePerRun is [0.0, 10.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x80;
                gvb2.dol = f.floatValue();
            }
            if ((f = this.aks("NodeMaxObjectCountChangePerRun")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 200.0f) {
                    this.akq("valid range for NodeMaxObjectCountChangePerRun is [10.0, 200.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x100;
                gvb2.dom = f.floatValue();
            }
            if ((bl = this.aku("ClientEnabled")) != null) {
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x200;
                gvb2.don = bl;
            }
            if ((f = this.aks("ClientInnerAOIMin")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 100.0f) {
                    this.akq("valid range for ClientInnerAOIMin is [10.0, 100.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x400;
                gvb2.doo = f.floatValue();
            }
            if ((f = this.aks("ClientInnerAOIMax")) != null) {
                if (f.floatValue() < 20.0f || f.floatValue() > 300.0f) {
                    this.akq("valid range for ClientInnerAOIMax is [20.0, 300.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x800;
                gvb2.dop = f.floatValue();
            }
            if ((f = this.aks("ClientAOIReductionPerMinute")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 600.0f) {
                    this.akq("valid range for ClientAOIReductionPerMinute is [10.0, 600.0]");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x1000;
                gvb2.doq = f.floatValue();
            }
            if ((f = this.aks("ClientAOIIncreasePerMinute")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 600.0f) {
                    this.akq("valid range for ClientAOIIncreasePerMinute is [10.0, 600.0]");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x2000;
                gvb2.dor = f.floatValue();
            }
            if ((f = this.aks("ClientObjectCountHysteresis")) != null) {
                if (f.floatValue() < 0.0f || f.floatValue() > 30.0f) {
                    this.akq("valid range for ClientObjectCountHysteresis is [0.0, 30.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x4000;
                gvb2.dos = f.floatValue();
            }
            if ((f = this.aks("ClientMinAOIChangePerRun")) != null) {
                if (f.floatValue() < 0.0f || f.floatValue() > 10.0f) {
                    this.akq("valid range for ClientMinAOIChangePerRun is [0.0, 10.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x8000;
                gvb2.dot = f.floatValue();
            }
            if ((f = this.aks("ClientMaxAOIChangePerRun")) != null) {
                if (f.floatValue() < 10.0f || f.floatValue() > 200.0f) {
                    this.akq("valid range for ClientMaxAOIChangePerRun is [10.0, 200.0]!");
                    return;
                }
                gvb2.ajxs = true;
                gvb2.ajxt |= 0x10000;
                gvb2.dou = f.floatValue();
            }
        }
        catch (acf acf2) {
            this.akq(acf2.getMessage());
            return;
        }
        if ((gvb2.ajxt & 0x400) != 0 && (gvb2.ajxt & 0x800) != 0 && gvb2.doo > gvb2.dop) {
            this.akq("ClientInnerAOIMin must be less than or equal to ClientInnerAOIMax!");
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
            if (object2 == null || object2.NodeType == null || !object2.NodeType.equals("GameLogic") || !pattern.matcher((CharSequence)(object = "" + object2.NodeID)).matches()) continue;
            treeSet.add(object2.NodeID);
        }
        if (treeSet.isEmpty()) {
            this.akq("No node IDs matches expression '" + string + "'");
            return;
        }
        String string2 = null;
        for (Integer n : treeSet) {
            object = (gvb)this.MessageDelegator.aap(21770, this.getGUID(), net.acu(net.boyz, n));
            gvb2.aac((gvb)object);
            this.MessageDelegator.abc((SFMessageBase)object);
            if (string2 == null) {
                string2 = "" + n;
                continue;
            }
            string2 = string2 + "," + n;
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("affectednodes", string2);
        this.aal(treeMap);
        this.ncq = treeSet.size();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 21770: {
                this.aab((gvb)sFMessageBase);
                return;
            }
        }
    }

    private final void aab(gvb gvb2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("nodeid", "" + gvb2.aej().getNodeID());
        treeMap.put("NodeEnabled", "" + gvb2.doe);
        treeMap.put("NodeTargetFPS", "" + gvb2.dof);
        treeMap.put("NodeHysteresisFPS", "" + gvb2.dog);
        treeMap.put("NodeObjectCountMin", "" + gvb2.doh);
        treeMap.put("NodeObjectCountMax", "" + gvb2.doi);
        treeMap.put("NodeObjectCountReductionPerMinute", "" + gvb2.doj);
        treeMap.put("NodeObjectCountIncreasePerMinute", "" + gvb2.dok);
        treeMap.put("NodeMinObjectCountChangePerRun", "" + gvb2.dol);
        treeMap.put("NodeMaxObjectCountChangePerRun", "" + gvb2.dom);
        treeMap.put("ClientEnabled", "" + gvb2.don);
        treeMap.put("ClientInnerAOIMin", "" + gvb2.doo);
        treeMap.put("ClientInnerAOIMax", "" + gvb2.dop);
        treeMap.put("ClientAOIReductionPerMinute", "" + gvb2.doq);
        treeMap.put("ClientAOIIncreasePerMinute", "" + gvb2.dor);
        treeMap.put("ClientObjectCountHysteresis", "" + gvb2.dos);
        treeMap.put("ClientMinAOIChangePerRun", "" + gvb2.dot);
        treeMap.put("ClientMaxAOIChangePerRun", "" + gvb2.dou);
        this.aal(treeMap);
        --this.ncq;
        if (this.ncq == 0) {
            this.ezk();
        }
    }
}

