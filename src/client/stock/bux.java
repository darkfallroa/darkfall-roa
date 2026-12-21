// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bux
extends bte {
    private double gcg = Double.MAX_VALUE;
    private static final double ndg = 10.0;
    private List nbo = ner.rzj();
    private List nbp = ner.rzj();
    private List nbq = ner.rzj();

    @Override
    public void initialize() {
        int n;
        super.initialize();
        this.Active = true;
        String string = (String)this.naq.get("time");
        String string2 = (String)this.naq.get("reason");
        if (string2 == null || string == null) {
            this.akq("Expected 'time' and 'reason' parameters");
            return;
        }
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("'time' is invalid - must be the unixtime of the expected shutdown");
            return;
        }
        int n2 = (int)(System.currentTimeMillis() / 1000L);
        if (n <= n2) {
            this.akq("'time' is in the past");
            return;
        }
        if (n > n2 + 172800) {
            this.akq("More than 48 hours to 'time'");
            return;
        }
        this.aag(n - n2, string2);
    }

    private void aag(int n, String string) {
        SFGUID sFGUID = new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID());
        fhj fhj2 = (fhj)this.MessageDelegator.aap(19989, this.getGUID(), sFGUID);
        fhj2.ahkl = 3;
        fhj2.ahkn = n;
        fhj2.ahkm = 0.0;
        fhj2.fnw = string;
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

