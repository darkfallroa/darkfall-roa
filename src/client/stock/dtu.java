// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dtu
extends cgf
implements cgj,
dub {
    private final double zfk;
    private final double zfl = 10.0;
    private final double zfm;
    private final SFGUID zfn;
    private final dtt zfo;
    private final Map zfp = ner.rzk();
    private final List zfq = ner.rzo();
    private double zfr = Double.MAX_VALUE;
    private boolean zfs = false;
    private final int zft = 0;
    private dud zfu;

    public dtu(SFGUID sFGUID, dtt dtt2, int n, int n2) {
        this.zfn = sFGUID;
        this.zfo = dtt2;
        this.zfk = 1.0 * (double)n;
        this.zfm = 1.0 * (double)n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.zfr = this.MessageDelegator.fcs().TotalTime + 10.0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.zfs) {
            return;
        }
        if (sFGameTime.TotalTime < this.zfr) {
            return;
        }
        this.zfr += 10.0;
        this.jnt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33028: {
                this.aaa((hev)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void jnt() {
        Iterator iterator = this.zfq.iterator();
        while (iterator.hasNext()) {
            dtx dtx2 = (dtx)iterator.next();
            if (!this.aad(dtx2)) {
                return;
            }
            iterator.remove();
            this.aae(dtx2);
        }
    }

    public void aaa(SFGUID sFGUID, double d, boolean bl, double d2) {
        SFGUID sFGUID2 = net.bmt(sFGUID);
        if (this.zfs) {
            return;
        }
        if (bl) {
            this.zfs = true;
            this.zfu = new dud(this.zfm, this, 0);
            this.zfu.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.zfu);
        }
        dtx dtx2 = new dtx(d, d2, sFGUID2, bl);
        this.zfq.add(dtx2);
        this.aaa(dtx2, sFGUID2);
        this.bcw(sFGUID2);
    }

    private void bcw(SFGUID sFGUID) {
        het het2 = (het)this.MessageDelegator.aap(33025, this.getGUID(), this.zfn);
        het2.dbz = sFGUID;
        this.MessageDelegator.abd(het2);
    }

    private void aaa(dtx dtx2, SFGUID sFGUID) {
        List list = (List)this.zfp.get(sFGUID);
        if (list == null) {
            list = ner.rzo();
            this.zfp.put(sFGUID, list);
        }
        list.add(dtx2);
    }

    public void aaa(hev hev2) {
        dty dty2 = hev2.zgb;
        SFGUID sFGUID = dty2.boo();
        List list = (List)this.zfp.get(sFGUID);
        if (list == null) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            dtx dtx2 = (dtx)iterator.next();
            dtx2.aah(dty2);
            this.zfo.aab(dtx2);
            iterator.remove();
        }
        if (this.zfs && !this.jnu()) {
            this.jnw();
        }
    }

    private boolean jnu() {
        if (this.zfp == null || this.zfp.isEmpty()) {
            return false;
        }
        for (List list : this.zfp.values()) {
            if (list == null || list.isEmpty()) continue;
            return true;
        }
        return false;
    }

    private boolean aad(dtx dtx2) {
        double d = this.MessageDelegator.fcs().TotalTime;
        return d - dtx2.gam() > this.zfk;
    }

    private void aae(dtx dtx2) {
        if (dtx2.job()) {
            this.zfo.aac(dtx2);
        } else {
            List list = (List)this.zfp.get(dtx2.boo());
            if (list == null) {
                return;
            }
            list.remove(dtx2);
        }
    }

    public void jnv() {
        this.jnw();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.zfq.clear();
    }

    @Override
    public void agz(int n) {
        if (n != 0) {
            return;
        }
        this.zfu = null;
        this.jnw();
    }

    private void jnw() {
        if (this.zfu != null) {
            this.zfu.jod();
        }
        this.zfp.clear();
        this.zfo.apw(this.zfs);
        this.setActive(false);
        this.MessageDelegator.aoi(this.getGUID());
    }
}

