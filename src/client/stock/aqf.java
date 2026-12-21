// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class aqf
extends amu {
    private Map fwn;
    private int fwo = 0;

    public aqf() {
        super(SFPersistenceWorkerType.REMOVE_PHYSICAL_OBJECTS);
    }

    public final void aaa(boolean bl, mcc ... mccArray) {
        if (this.fwn == null) {
            this.fwn = ner.rzt();
        }
        this.aaa(bl, mccArray, this.fwn);
    }

    private final void aaa(boolean bl, mcc[] mccArray, Map map2) {
        int n = this.getGUID().getNodeID();
        for (mcc mcc2 : mccArray) {
            if (bl && mcc2.ili.getNodeID() == n) continue;
            Set set2 = (Set)map2.get(mcc2.ili.getNodeID());
            if (set2 == null) {
                set2 = ner.rzl();
                map2.put(mcc2.ili.getNodeID(), set2);
            }
            set2.add(mcc2.ili);
            if (mcc2.bjda == null) continue;
            this.aaa(bl, mcc2.bjda, map2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7174: {
                this.aaa((ghv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bmk() {
        this.fwn = null;
        this.fwo = 0;
    }

    @Override
    protected void bmj() {
        if (this.fwn == null) {
            this.adx("GUIDs is null");
            assert (false);
            return;
        }
        for (Integer n : this.fwn.keySet()) {
            ghu ghu2 = (ghu)this.MessageDelegator.aap(7173, this.getGUID(), net.acu(net.tzr, n));
            Set set2 = (Set)this.fwn.get(n);
            ghu2.aihv = set2.toArray(new SFGUID[set2.size()]);
            this.MessageDelegator.abc(ghu2);
            ++this.fwo;
        }
        if (this.fwo == 0) {
            this.adx(null);
        }
    }

    private final void aaa(ghv ghv2) {
        if (!this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRemovePhysicalObjects", "handlePersistenceManagerItemRemovalResponse(): Not working");
            assert (false);
            return;
        }
        --this.fwo;
        if (this.fwo <= 0) {
            this.adx(null);
        }
    }
}

