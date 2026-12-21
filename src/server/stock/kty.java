// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kty
extends awl {
    private double aDn = Double.MAX_VALUE;
    private static final double hbu = 10.0;
    private List hbv = kvs.cgy();
    private List hbw = kvs.cgy();
    private List hbx = kvs.cgy();

    @Override
    public void initialize() {
        int n2;
        super.initialize();
        this.Active = true;
        String string = (String)this.bmO.get("time");
        String string2 = (String)this.bmO.get("reason");
        if (string2 == null || string == null) {
            this.cU("Expected 'time' and 'reason' parameters");
            return;
        }
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("'time' is invalid - must be the unixtime of the expected shutdown");
            return;
        }
        int n3 = (int)(System.currentTimeMillis() / 1000L);
        if (n2 <= n3) {
            this.cU("'time' is in the past");
            return;
        }
        if (n2 > n3 + 172800) {
            this.cU("More than 48 hours to 'time'");
            return;
        }
        this.S(n2 - n3, string2);
    }

    private void S(int n2, String string) {
        SFGUID sFGUID = new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID());
        kvc kvc2 = (kvc)this.MessageDelegator.a(19989, this.getGUID(), sFGUID);
        kvc2.kLm = 3;
        kvc2.kLo = n2;
        kvc2.kLn = 0.0;
        kvc2.elf = string;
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

