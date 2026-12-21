// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;

public class fkc
extends awl {
    private int gfU = 0;

    private Float jg(String string) {
        String string2 = (String)this.bmO.get(string);
        if (string2 == null) {
            return null;
        }
        Float f2 = null;
        try {
            f2 = Float.valueOf(Float.parseFloat(string2));
        }
        catch (NumberFormatException numberFormatException) {
            throw new iyg("Invalid value for " + string + " parameter - must be a float");
        }
        return f2;
    }

    private Integer jh(String string) {
        String string2 = (String)this.bmO.get(string);
        if (string2 == null) {
            return null;
        }
        Integer n2 = null;
        try {
            n2 = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new iyg("Invalid value for " + string + " parameter - must be an integer");
        }
        return n2;
    }

    private Boolean ji(String string) {
        String string2 = (String)this.bmO.get(string);
        if (string2 == null) {
            return null;
        }
        if (string2.equalsIgnoreCase("true")) {
            return true;
        }
        if (string2.equalsIgnoreCase("false")) {
            return false;
        }
        throw new iyg("Invalid value for " + string + " parameter - must be true or false");
    }

    @Override
    public void initialize() {
        Object object;
        super.initialize();
        this.Active = true;
        String string = (String)this.bmO.get("nodeid");
        if (string == null) {
            this.cU("Parameters: nodeid=regex [NodeEnabled=false/true] [NodeMinFPS=F] [NodeHysteresisFPS=F] [NodeObjectCountMin=F] [NodeObjectCountMax=F] [NodeObjectCountReductionPerMinute=F] [NodeObjectCountIncreasePerMinute=F] [NodeMinObjectCountChangePerRun=F] [NodeMaxObjectCountChangePerRun=F] [ClientEnabled=true/false] [ClientInnerAOIMin=F] [ClientInnerAOIMax=F] [ClientAOIReductionPerMinute=F] [ClientAOIIncreasePerMinute=F] [ClientObjectCountHysteresis=F] [ClientMinAOIChangePerRun=F] [ClientMaxAOIChangePerRun=F]");
            return;
        }
        lv lv2 = (lv)this.MessageDelegator.a(21770, this.getGUID(), this.getGUID());
        try {
            Float f2;
            Boolean bl2 = this.ji("NodeEnabled");
            if (bl2 != null) {
                lv2.sG = true;
                lv2.sH |= 1;
                lv2.sI = bl2;
            }
            if ((f2 = this.jg("NodeTargetFPS")) != null) {
                if (f2.floatValue() < 5.0f || f2.floatValue() > 50.0f) {
                    this.cU("valid range for NodeTargetFPS is [5,50]");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 2;
                lv2.sJ = f2.floatValue();
            }
            if ((f2 = this.jg("NodeHysteresisFPS")) != null) {
                if (f2.floatValue() < 0.0f || f2.floatValue() > 10.0f) {
                    this.cU("valid range for NodeHysteresisFPS is [0.0, 10.0]");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 4;
                lv2.sK = f2.floatValue();
            }
            if ((f2 = this.jg("NodeObjectCountMin")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 300.0f) {
                    this.cU("valid range for NodeObjectCountMin is [10.0, 300.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 8;
                lv2.sL = f2.floatValue();
            }
            if ((f2 = this.jg("UseNodeObjectCountMax")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 500.0f) {
                    this.cU("valid range for NodeObjectCountMax is [10.0, 500.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x10;
                lv2.sM = f2.floatValue();
            }
            if ((f2 = this.jg("NodeObjectCountReductionPerMinute")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 1000.0f) {
                    this.cU("valid range for NodeObjectCountReductionPerMinute is [10.0f, 1000.0f]");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x20;
                lv2.sN = f2.floatValue();
            }
            if ((f2 = this.jg("NodeObjectCountIncreasePerMinute")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 1000.0f) {
                    this.cU("valid range for NodeObjectCountIncreasePerMinute is [10.0f, 1000.0]");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x40;
                lv2.sO = f2.floatValue();
            }
            if ((f2 = this.jg("NodeMinObjectCountChangePerRun")) != null) {
                if (f2.floatValue() < 0.0f || f2.floatValue() > 10.0f) {
                    this.cU("valid range for NodeMinObjectCountChangePerRun is [0.0, 10.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x80;
                lv2.sP = f2.floatValue();
            }
            if ((f2 = this.jg("NodeMaxObjectCountChangePerRun")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 200.0f) {
                    this.cU("valid range for NodeMaxObjectCountChangePerRun is [10.0, 200.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x100;
                lv2.sQ = f2.floatValue();
            }
            if ((bl2 = this.ji("ClientEnabled")) != null) {
                lv2.sG = true;
                lv2.sH |= 0x200;
                lv2.sR = bl2;
            }
            if ((f2 = this.jg("ClientInnerAOIMin")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 100.0f) {
                    this.cU("valid range for ClientInnerAOIMin is [10.0, 100.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x400;
                lv2.sS = f2.floatValue();
            }
            if ((f2 = this.jg("ClientInnerAOIMax")) != null) {
                if (f2.floatValue() < 20.0f || f2.floatValue() > 300.0f) {
                    this.cU("valid range for ClientInnerAOIMax is [20.0, 300.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x800;
                lv2.sT = f2.floatValue();
            }
            if ((f2 = this.jg("ClientAOIReductionPerMinute")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 600.0f) {
                    this.cU("valid range for ClientAOIReductionPerMinute is [10.0, 600.0]");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x1000;
                lv2.sU = f2.floatValue();
            }
            if ((f2 = this.jg("ClientAOIIncreasePerMinute")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 600.0f) {
                    this.cU("valid range for ClientAOIIncreasePerMinute is [10.0, 600.0]");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x2000;
                lv2.sV = f2.floatValue();
            }
            if ((f2 = this.jg("ClientObjectCountHysteresis")) != null) {
                if (f2.floatValue() < 0.0f || f2.floatValue() > 30.0f) {
                    this.cU("valid range for ClientObjectCountHysteresis is [0.0, 30.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x4000;
                lv2.sW = f2.floatValue();
            }
            if ((f2 = this.jg("ClientMinAOIChangePerRun")) != null) {
                if (f2.floatValue() < 0.0f || f2.floatValue() > 10.0f) {
                    this.cU("valid range for ClientMinAOIChangePerRun is [0.0, 10.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x8000;
                lv2.sX = f2.floatValue();
            }
            if ((f2 = this.jg("ClientMaxAOIChangePerRun")) != null) {
                if (f2.floatValue() < 10.0f || f2.floatValue() > 200.0f) {
                    this.cU("valid range for ClientMaxAOIChangePerRun is [10.0, 200.0]!");
                    return;
                }
                lv2.sG = true;
                lv2.sH |= 0x10000;
                lv2.sY = f2.floatValue();
            }
        }
        catch (iyg iyg2) {
            this.cU(iyg2.getMessage());
            return;
        }
        if ((lv2.sH & 0x400) != 0 && (lv2.sH & 0x800) != 0 && lv2.sS > lv2.sT) {
            this.cU("ClientInnerAOIMin must be less than or equal to ClientInnerAOIMax!");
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
            if (object2 == null || object2.NodeType == null || !object2.NodeType.equals("GameLogic") || !pattern.matcher((CharSequence)(object = "" + object2.NodeID)).matches()) continue;
            treeSet.add(object2.NodeID);
        }
        if (treeSet.isEmpty()) {
            this.cU("No node IDs matches expression '" + string + "'");
            return;
        }
        String string2 = null;
        for (Integer n2 : treeSet) {
            object = (lv)this.MessageDelegator.a(21770, this.getGUID(), bvd.i(bvd.cVZ, n2));
            lv2.a((lv)object);
            this.MessageDelegator.d((SFMessageBase)object);
            if (string2 == null) {
                string2 = "" + n2;
                continue;
            }
            string2 = string2 + "," + n2;
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("affectednodes", string2);
        this.c(treeMap);
        this.gfU = treeSet.size();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 21770: {
                this.b((lv)sFMessageBase);
                return;
            }
        }
    }

    private final void b(lv lv2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("nodeid", "" + lv2.cC().getNodeID());
        treeMap.put("NodeEnabled", "" + lv2.sI);
        treeMap.put("NodeTargetFPS", "" + lv2.sJ);
        treeMap.put("NodeHysteresisFPS", "" + lv2.sK);
        treeMap.put("NodeObjectCountMin", "" + lv2.sL);
        treeMap.put("NodeObjectCountMax", "" + lv2.sM);
        treeMap.put("NodeObjectCountReductionPerMinute", "" + lv2.sN);
        treeMap.put("NodeObjectCountIncreasePerMinute", "" + lv2.sO);
        treeMap.put("NodeMinObjectCountChangePerRun", "" + lv2.sP);
        treeMap.put("NodeMaxObjectCountChangePerRun", "" + lv2.sQ);
        treeMap.put("ClientEnabled", "" + lv2.sR);
        treeMap.put("ClientInnerAOIMin", "" + lv2.sS);
        treeMap.put("ClientInnerAOIMax", "" + lv2.sT);
        treeMap.put("ClientAOIReductionPerMinute", "" + lv2.sU);
        treeMap.put("ClientAOIIncreasePerMinute", "" + lv2.sV);
        treeMap.put("ClientObjectCountHysteresis", "" + lv2.sW);
        treeMap.put("ClientMinAOIChangePerRun", "" + lv2.sX);
        treeMap.put("ClientMaxAOIChangePerRun", "" + lv2.sY);
        this.c(treeMap);
        --this.gfU;
        if (this.gfU == 0) {
            this.FS();
        }
    }
}

