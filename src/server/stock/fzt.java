// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class fzt
extends awl {
    private double aDn = Double.MAX_VALUE;
    private static final double hbu = 10.0;
    private List hbv = kvs.cgy();
    private List hbw = kvs.cgy();
    private List hbx = kvs.cgy();

    @Override
    public void initialize() {
        int n2;
        double d2;
        double d3;
        super.initialize();
        String string = (String)this.bmO.get("optype");
        String string2 = (String)this.bmO.get("extensiontime");
        String string3 = (String)this.bmO.get("mintimeleft");
        String string4 = (String)this.bmO.get("reasonstring");
        if (string == null || string2 == null || string3 == null || string4 == null) {
            this.cU("Need 'optype', 'reason' , 'extensiontime' and 'mintimeleft' ");
            return;
        }
        try {
            d3 = Double.parseDouble(string2);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("'extensiontime' has invalid double value");
            return;
        }
        try {
            d2 = Double.parseDouble(string3);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("'mintimeleft' has invalid double value");
            return;
        }
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("'optype' needs to be a valid integer");
            return;
        }
        switch (n2) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                this.cU("Optype is NOT valid: " + n2);
                return;
            }
        }
        if (d2 < 0.0) {
            this.cU("'mintimeleft' is less that 0");
            return;
        }
        if (d3 <= 0.0) {
            this.cU("'extensiontime' is less or equal to 0");
            return;
        }
        SFGUID sFGUID = new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID());
        kvc kvc2 = (kvc)this.MessageDelegator.a(19989, this.getGUID(), sFGUID);
        kvc2.kLm = n2;
        kvc2.kLo = d2;
        kvc2.kLn = d3;
        kvc2.elf = string4;
        this.MessageDelegator.w(kvc2);
        this.aDn = this.MessageDelegator.yx().TotalTime + 10.0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aDn < this.MessageDelegator.yx().TotalTime) {
            this.aZO();
        }
    }

    private void aZO() {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("NonConquestResults", "" + this.hbx.size());
        treeMap.put("In Conquest But not changed", "" + this.hbv.size());
        treeMap.put("InConquest and modified", "" + this.hbw.size());
        int n2 = 0;
        for (lhe lhe2 : this.hbw) {
            treeMap.put("Index: " + n2, "OriginalTime:" + lhe2.liX + " NewTime:" + lhe2.kTI + " Delta: " + (lhe2.kTI - lhe2.liX));
            ++n2;
        }
        this.c(treeMap);
        this.aDn = Double.MAX_VALUE;
        this.FS();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19990: {
                this.a((lhe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lhe lhe2) {
        if (!lhe2.liV) {
            this.hbx.add(lhe2);
        } else if (lhe2.liW) {
            this.hbw.add(lhe2);
        } else {
            this.hbv.add(lhe2);
        }
    }
}

