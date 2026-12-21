// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bts
extends bte {
    private double gcg = Double.MAX_VALUE;
    private static final double nbn = 10.0;
    private List nbo = ner.rzj();
    private List nbp = ner.rzj();
    private List nbq = ner.rzj();

    @Override
    public void initialize() {
        int n;
        double d;
        double d2;
        super.initialize();
        String string = (String)this.naq.get("optype");
        String string2 = (String)this.naq.get("extensiontime");
        String string3 = (String)this.naq.get("mintimeleft");
        String string4 = (String)this.naq.get("reasonstring");
        if (string == null || string2 == null || string3 == null || string4 == null) {
            this.akq("Need 'optype', 'reason' , 'extensiontime' and 'mintimeleft' ");
            return;
        }
        try {
            d2 = Double.parseDouble(string2);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("'extensiontime' has invalid double value");
            return;
        }
        try {
            d = Double.parseDouble(string3);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("'mintimeleft' has invalid double value");
            return;
        }
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("'optype' needs to be a valid integer");
            return;
        }
        switch (n) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                this.akq("Optype is NOT valid: " + n);
                return;
            }
        }
        if (d < 0.0) {
            this.akq("'mintimeleft' is less that 0");
            return;
        }
        if (d2 <= 0.0) {
            this.akq("'extensiontime' is less or equal to 0");
            return;
        }
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        fhj fhj2 = (fhj)this.MessageDelegator.aap(19989, this.getGUID(), sFGUID);
        fhj2.ahkl = n;
        fhj2.ahkn = d;
        fhj2.ahkm = d2;
        fhj2.fnw = string4;
        this.MessageDelegator.abd(fhj2);
        this.gcg = this.MessageDelegator.fcs().TotalTime + 10.0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.gcg < this.MessageDelegator.fcs().TotalTime) {
            this.ezp();
        }
    }

    private void ezp() {
        TreeMap treeMap = ner.rzt();
        treeMap.put("NonConquestResults", "" + this.nbq.size());
        treeMap.put("In Conquest But not changed", "" + this.nbo.size());
        treeMap.put("InConquest and modified", "" + this.nbp.size());
        int n = 0;
        for (fhk fhk2 : this.nbp) {
            treeMap.put("Index: " + n, "OriginalTime:" + fhk2.ahkq + " NewTime:" + fhk2.ahkr + " Delta: " + (fhk2.ahkr - fhk2.ahkq));
            ++n;
        }
        this.aal(treeMap);
        this.gcg = Double.MAX_VALUE;
        this.ezk();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19990: {
                this.aaa((fhk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fhk fhk2) {
        if (!fhk2.ahko) {
            this.nbq.add(fhk2);
        } else if (fhk2.ahkp) {
            this.nbp.add(fhk2);
        } else {
            this.nbo.add(fhk2);
        }
    }
}

