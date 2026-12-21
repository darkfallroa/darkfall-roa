// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class qum
extends cgf
implements cgj {
    private static final String cdtf = "SFInstanceLeaseJanitor";
    private static final long cdtg = 60000L;
    private static final long cdth = 1209600000L;
    private static final long ciys = 60000L;
    private static boolean dbk = false;
    private long ciyt = 0L;

    public static void aaa(ekm ekm2, int n) {
        if (dbk || ekm2 == null) {
            return;
        }
        if (!nju.cjmj || nju.cjmg) {
            return;
        }
        if (n != 300) {
            return;
        }
        dbk = true;
        qum qum2 = new qum();
        qum2.setGUID(ekm2.kbu());
        ekm2.aaa(qum2);
        nhv.aav(3, cdtf, "spawnIfNeeded() sweeping character_leases every " + qum.vmw() / 1000L + "s on node " + n + ".");
    }

    private static long vmw() {
        long l = qum.vmx();
        return l < 60000L ? 60000L : l;
    }

    private static long vmx() {
        long l = nju.cjmk;
        return l < 60000L ? 60000L : l;
    }

    private static long vmy() {
        long l;
        long l2 = nju.cjml;
        if (l2 < 60000L) {
            l2 = 60000L;
        }
        return l2 > (l = qum.vmx()) ? l : l2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        long l = System.currentTimeMillis();
        if (this.ciyt == 0L) {
            this.ciyt = l + qum.vmw();
            return;
        }
        if (l < this.ciyt) {
            return;
        }
        this.ciyt = l + qum.vmw();
        long l2 = l - qum.vmx();
        long l3 = l - 1209600000L;
        long l4 = l - qum.vmy();
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(7);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(l2 + "," + l3 + "," + l4);
        mazArray[0].blk("character_leases");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
    }

    private void aab(gbm gbm2) {
        if (gbm2.airr == null || gbm2.airr.length == 0) {
            nhv.aav(5, cdtf, "handleSweepResponse() empty response from the storage node.");
            return;
        }
        mba mba2 = gbm2.airr[0];
        if (mba2.kph() != 0) {
            nhv.aav(5, cdtf, "handleSweepResponse() the sweep failed, result " + mba2.kph() + " - stale leases were NOT released this pass.");
            return;
        }
        String string = mba2.qrx();
        if (string == null || "0,0".equals(string)) {
            return;
        }
        nhv.aav(3, cdtf, "handleSweepResponse() swept character_leases: " + string.replace(",", " orphaned, ") + " purged.");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28674: {
                this.aab((gbm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

