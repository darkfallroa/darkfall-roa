// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class rek
extends amu {
    private int fbd = -1;
    private static final long cmco = 60000L;
    private long cizi = 0L;

    public rek() {
        super(SFPersistenceWorkerType.LOAD_ACTIVE_LEASES);
    }

    public void ajc(int n) {
        this.fbd = n;
    }

    @Override
    protected void bmk() {
        this.cizi = 0L;
    }

    public void wmc() {
        if (!this.bmc() || this.cizi == 0L || System.currentTimeMillis() < this.cizi) {
            return;
        }
        this.cizi = 0L;
        nhv.aav(5, "SFPersistenceWorkerLoadActiveLeases", "checkDeadline() storage did not answer the active-lease query within 60 s - failing open: no PSO marked, so characters currently on a satellite are NOT protected and live's save-all may write over their satellite progress. Check the storage node's jar and log.");
        this.adx(null);
    }

    @Override
    protected void bmj() {
        if (nju.cjmg || !nju.cjmj) {
            this.adx(null);
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(8);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].blk("character_leases");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.getGUID(), net.bovu);
        gbl2.airq = mazArray;
        this.cizi = System.currentTimeMillis() + 60000L;
        this.MessageDelegator.abd(gbl2);
        nhv.aav(3, "SFPersistenceWorkerLoadActiveLeases", "startWork() asking storage for active leases (POST_INIT)");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        mba[] mbaArray;
        if (sFMessageBase.kor() == 28674 && (mbaArray = ((gbm)sFMessageBase).airr) != null && mbaArray.length > 0 && mbaArray[0].kkn() == 8) {
            this.aaa(mbaArray[0]);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private final void aaa(mba mba2) {
        if (!this.bmc()) {
            nhv.aav(4, "SFPersistenceWorkerLoadActiveLeases", "handleActiveLeases() late answer after the deadline - ignored.");
            return;
        }
        this.cizi = 0L;
        if (mba2.kph() != 0) {
            nhv.aav(5, "SFPersistenceWorkerLoadActiveLeases", "handleActiveLeases() storage returned " + mba2.kph() + " - failing open: no PSO marked, so characters currently on a satellite are NOT protected and live's save-all may write over their satellite progress.");
            this.adx(null);
            return;
        }
        int[] nArray = rej.cig(mba2.qrx());
        int n = 0;
        for (int i = 0; i < nArray.length; ++i) {
            if (!rej.amq(this.fbd, nArray[i])) continue;
            SFGUID sFGUID = net.ajp(this.getGUID().getNodeID(), nArray[i]);
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (!(sFObject instanceof aiq)) continue;
            ((aiq)sFObject).pri();
            ++n;
        }
        nhv.aav(3, "SFPersistenceWorkerLoadActiveLeases", "handleActiveLeases() " + nArray.length + " character(s) are held by a satellite; " + n + " of them are in this node's range and were marked owned elsewhere.");
        this.adx(null);
    }
}

