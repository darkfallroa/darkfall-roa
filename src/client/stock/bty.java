// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bty
extends bte {
    private double gcg = Double.MAX_VALUE;
    private static final double nbt = 10.0;
    private ArrayList nbu = ner.rzj();

    @Override
    public void initialize() {
        int n;
        super.initialize();
        String string = (String)this.naq.get("optype");
        String string2 = (String)this.naq.get("cityname");
        String string3 = (String)this.naq.get("word");
        if (string == null || string2 == null || string3 == null) {
            this.akq("Need atleast optype and cityname");
            return;
        }
        if (!string3.equals("iamsure")) {
            this.akq("Need atleast optype and cityname");
            return;
        }
        try {
            n = Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("OperationType '" + string + "' is not valid.");
            return;
        }
        switch (n) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                break;
            }
            default: {
                this.akq("OperationType not correct");
                return;
            }
        }
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        evi evi2 = (evi)this.MessageDelegator.aap(18725, this.getGUID(), sFGUID);
        evi2.rjq = n;
        evi2.gql = string2;
        this.MessageDelegator.abd(evi2);
        this.gcg = this.MessageDelegator.fcs().TotalTime + 10.0;
    }

    private void ezp() {
        TreeMap treeMap = ner.rzt();
        treeMap.put("OperationResultsSize", "" + this.nbu.size());
        int n = 0;
        for (evj evj2 : this.nbu) {
            treeMap.put("Index: " + n, "Success: " + evj2.agf);
            ++n;
        }
        this.aal(treeMap);
        this.gcg = Double.MAX_VALUE;
        this.ezk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.gcg < this.MessageDelegator.fcs().TotalTime) {
            this.ezp();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18726: {
                this.aaa((evj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(evj evj2) {
        this.nbu.add(evj2);
    }
}

