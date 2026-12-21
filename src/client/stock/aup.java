// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.util.SFGUID;

public class aup {
    private final SFStateObjectConstants$CompositeStateObjectTypes gqr;
    private int gqs = 0;
    private SFGUID GUID = null;
    private List gqt = ner.dwb(2);
    private List gqu = ner.dwb(2);
    private boolean gqv = false;
    private boolean gqw = false;

    public aup(SFStateObjectConstants$CompositeStateObjectTypes sFStateObjectConstants$CompositeStateObjectTypes) {
        assert (sFStateObjectConstants$CompositeStateObjectTypes != null);
        this.gqr = sFStateObjectConstants$CompositeStateObjectTypes;
    }

    public final SFStateObjectConstants$CompositeStateObjectTypes can() {
        return this.gqr;
    }

    public final int cao() {
        return this.gqs;
    }

    public final void alp(int n) {
        assert (n > 0);
        this.gqs = n;
    }

    public final SFGUID cap() {
        return this.GUID;
    }

    public final void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final List caq() {
        return this.gqu;
    }

    public final boolean car() {
        return this.gqv;
    }

    public final void aez(boolean bl) {
        this.gqv = bl;
    }

    public final boolean cas() {
        return this.gqw;
    }

    public final void afa(boolean bl) {
        this.gqw = bl;
    }

    public final void aie(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        awx awx2 = this.aig(sFGUID);
        if (awx2 != null) {
            return;
        }
        awx2 = new awx(sFGUID);
        awx2.has = false;
        this.gqu.add(awx2);
        this.gqv = true;
    }

    public final void aaa(aws aws2, int n) {
        assert (aws2 != null);
        assert (n > 160);
        assert (aws2.and(n));
        awp awp2 = new awp(aws2, n);
        if (this.gqt.contains(awp2)) {
            return;
        }
        this.gqt.add(awp2);
    }

    public final void aab(aws aws2, int n) {
        assert (aws2 != null);
        assert (n > 160);
        rem rem2 = new rem(aws2, n);
        if (this.gqt.contains(rem2)) {
            return;
        }
        this.gqt.add(rem2);
    }

    public final void aac(awk awk2, int n) {
        assert (awk2 != null);
        assert (n < 159);
        assert (n > 0);
        assert (awk2.amw(n));
        awq awq2 = new awq(awk2, n);
        if (this.gqt.contains(awq2)) {
            return;
        }
        this.gqt.add(awq2);
    }

    public final void aaw(List list) {
        assert (!this.gqt.isEmpty());
        int n = this.gqt.size();
        for (int i = 0; i < n; ++i) {
            awo awo2 = (awo)this.gqt.get(i);
            awo2.aax(list);
        }
    }

    public final void aaa(int n, List list) {
        assert (!this.gqt.isEmpty());
        int n2 = this.gqt.size();
        for (int i = 0; i < n2; ++i) {
            awo awo2 = (awo)this.gqt.get(i);
            awo2.aac(n, list);
        }
    }

    public final void aif(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        awx awx2 = this.aig(sFGUID);
        if (awx2 == null) {
            return;
        }
        this.gqu.remove(awx2);
    }

    public final void aal(awk awk2) {
        assert (awk2 != null);
        int n = this.gqt.size();
        for (int i = 0; i < n; ++i) {
            awo awo2 = (awo)this.gqt.get(i);
            if (!(awo2 instanceof awq)) continue;
            awq awq2 = (awq)awo2;
            if (awq2.gzy != 5 || !awo2.ccx().cci().equalsObjectSpace(awk2.cci())) continue;
            assert (awo2.ccx().ccg() == awk2.ccg());
            awo2.aam(awk2);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCompositeStateObject: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" NumberOfLinks=");
        stringBuilder.append(this.gqt.size());
        stringBuilder.append(" UpdateReceiverCount=");
        stringBuilder.append(this.gqu.size());
        return stringBuilder.toString();
    }

    private awx aig(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n = this.gqu.size();
        for (int i = 0; i < n; ++i) {
            awx awx2 = (awx)this.gqu.get(i);
            if (!awx2.har.equals(sFGUID)) continue;
            return awx2;
        }
        return null;
    }
}

