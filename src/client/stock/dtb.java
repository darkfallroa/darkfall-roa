// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;

public class dtb
extends dtq {
    private static final int zdd = 3;
    private drq zde;
    private cei[] zdf;
    private List zdg = new ArrayList();
    private int zdh = 0;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 7941: {
                this.aab((fwt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void jnm() {
        if (!this.zdg.isEmpty()) {
            for (cdi cdi2 : this.zdg) {
                this.aaa(this.zde.zaa, this.zde.zab, cdi2);
            }
        }
        this.aaa(this.zde.zaa, this.zde.zac);
        this.aab(this.zde.zad, this.zde.zaf);
    }

    @Override
    protected void jnn() {
        this.aaa(this.zde.zaa, this.zde.zac);
        this.aab(this.zde.zad, this.zde.zaf);
    }

    @Override
    protected void jno() {
        this.zde = (drq)this.zfc;
        this.aaa(this.zde.zaa, this.zde.zac, true, true);
    }

    private void aaa(fwl fwl2) {
        switch (fwl2.rjq) {
            case 2: {
                if (fwl2.agf) break;
                this.zfb.aab(this, this.zfc);
                break;
            }
            case 9: {
                if (fwl2.agf) {
                    this.State = 2;
                    ++this.zdh;
                    if (this.zdh < this.zdg.size()) {
                        return;
                    }
                    this.zfb.aaa(this, this.zfc);
                    break;
                }
                this.zfb.aab(this, this.zfc);
                break;
            }
            default: {
                nhv.aav(5, "SFBatchMergePerformer", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
            }
        }
    }

    private void aab(fwt fwt2) {
        if (fwt2.aikk == null) {
            nhv.aav(5, "SFBatchMergePerformer", "handleRemoveItemResponse() removed item wrapper is null");
            this.zfb.aab(this, this.zfc);
            return;
        }
        if (fwt2.aikk.orf == null) {
            nhv.aav(5, "SFBatchMergePerformer", "handleRemoveItemResponse() removed item wrapper BaseItem is null");
            this.zfb.aab(this, this.zfc);
            return;
        }
        this.State = 3;
        this.zdg.add((cdi)fwt2.aikk.orf);
        if (this.zdg.size() < this.zde.zac.fux.length) {
            return;
        }
        if (!dtb.aiw(this.zdg)) {
            nhv.aav(5, "SFBatchMergePerformer", "handleRemoveItemResponse() refusing a batch that mixes resource types or crafted and non-crafted stacks; returning all " + this.zdg.size() + " items.");
            this.zfb.aab(this, this.zfc);
            return;
        }
        this.aaa(this.zde.zad, this.zdg, this.zde.zaf);
    }

    private static boolean aiw(List list) {
        cdi cdi2 = (cdi)list.get(0);
        for (cdi cdi3 : list) {
            if (cdi3.getResourceType() != cdi2.getResourceType()) {
                return false;
            }
            if (cdi3.wvv() == cdi2.wvv()) continue;
            return false;
        }
        return true;
    }
}

