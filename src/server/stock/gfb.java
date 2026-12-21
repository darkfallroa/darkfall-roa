// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class gfb
extends awl {
    private double aDn = Double.MAX_VALUE;
    private static final double hbu = 10.0;
    private ArrayList hhq = kvs.cgy();

    @Override
    public void initialize() {
        int n2;
        super.initialize();
        String string = (String)this.bmO.get("optype");
        String string2 = (String)this.bmO.get("cityname");
        String string3 = (String)this.bmO.get("word");
        if (string == null || string2 == null || string3 == null) {
            this.cU("Need atleast optype and cityname");
            return;
        }
        if (!string3.equals("iamsure")) {
            this.cU("Need atleast optype and cityname");
            return;
        }
        try {
            n2 = Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("OperationType '" + string + "' is not valid.");
            return;
        }
        switch (n2) {
            case 1: 
            case 2: 
            case 3: {
                break;
            }
            default: {
                this.cU("OperationType not correct");
                return;
            }
        }
        SFGUID sFGUID = new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID());
        lzh lzh2 = (lzh)this.MessageDelegator.a(18725, this.getGUID(), sFGUID);
        lzh2.FO = n2;
        lzh2.fG = string2;
        this.MessageDelegator.w(lzh2);
        this.aDn = this.MessageDelegator.yx().TotalTime + 10.0;
    }

    private void aZO() {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("OperationResultsSize", "" + this.hhq.size());
        int n2 = 0;
        for (ldm ldm2 : this.hhq) {
            treeMap.put("Index: " + n2, "Success: " + ldm2.fm);
            ++n2;
        }
        this.c(treeMap);
        this.aDn = Double.MAX_VALUE;
        this.FS();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aDn < this.MessageDelegator.yx().TotalTime) {
            this.aZO();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18726: {
                this.a((ldm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ldm ldm2) {
        this.hhq.add(ldm2);
    }
}

