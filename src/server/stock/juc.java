// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;
import spenefett.util.SFGUID;

public class juc {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final kwk aHN;
    private final eys jQQ = new eys();
    private final eys jQR = new eys();
    private final eys jQS = new eys();
    private final List Wc = new ArrayList();
    private final List jQT = Collections.unmodifiableList(this.Wc);
    private final List jQU = new ArrayList();
    private final List jQV = Collections.unmodifiableList(this.jQU);
    private final aps jQW = new klr(this);
    private final aps jQX = new klq(this);
    private final aps jQY = new klp(this);
    private final aps jQZ = new kll(this);
    private final aps jRa = new klj(this);
    private SFGUID jRb;
    private SFManagerForCitybuilding$SESSIONSTATE jRc = SFManagerForCitybuilding$SESSIONSTATE.INACTIVE;
    private grk jRd;

    public juc(kki kki2, kwk kwk2) {
        this.fq = kki2;
        this.aHN = kwk2;
        assert (kax.bz(this.aHN));
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.jQQ.isEmpty());
        assert (this.jQS.isEmpty());
    }

    public final gve bUR() {
        return this.jQQ;
    }

    public final gve bUS() {
        return this.jQR;
    }

    public final gve bUT() {
        return this.jQS;
    }

    public final SFManagerForCitybuilding$SESSIONSTATE bUU() {
        return this.jRc;
    }

    public final List bUV() {
        return this.jQV;
    }

    public final List bUW() {
        return this.jQT;
    }

    public final void bUX() {
        assert (this.jRc == SFManagerForCitybuilding$SESSIONSTATE.ITEMS);
        this.jRc = SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES;
        this.jQQ.aKM();
    }

    public final void a(gb gb2, SFCityBuildingOperationType sFCityBuildingOperationType) {
        assert (this.jRc == SFManagerForCitybuilding$SESSIONSTATE.ITEMS);
        this.fq.kyU.l(cet.a(this.fq.kyT, this.jRb, gb2.kq, gb2.kr.fqV.Type, sFCityBuildingOperationType));
    }

    public final void Wb() {
        assert (this.jRc != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE);
        this.fq.kyU.l(bqr.e(this.fq.kyT, this.jRb));
    }

    public final void a(grk grk2) {
        this.jRd = grk2;
        this.fq.kyU.l(dsg.d(this.fq.kyT, this.jRb, grk2.fqV.Type));
    }

    public final void b(grk grk2) {
        assert (kax.bz(grk2));
    }

    public final void b(gb gb2) {
        assert (kax.bz(gb2));
    }

    public final void c(gb gb2) {
        this.fq.kyU.l(cet.a(this.fq.kyT, this.jRb, gb2.kq, gb2.kr.fqV.Type, SFCityBuildingOperationType.View));
    }

    private void Z(int[] nArray) {
        this.jQU.clear();
        int n2 = nArray.length;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Categories (" + n2 + "): ");
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = nArray[i2];
            aur aur2 = aur.gb(n3);
            stringBuilder.append("#" + i2 + ":" + aur2 + "  ");
            grk grk2 = new grk(aur2);
            this.jQU.add(grk2);
        }
        this.jQR.aKM();
        if (this.jRc == SFManagerForCitybuilding$SESSIONSTATE.ITEMS && !this.jQU.contains(this.jRd)) {
            this.jRc = SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES;
            this.jQQ.aKM();
        }
    }

    private void a(List list, List list2, List list3, List list4) {
        int n2 = list.size();
        this.Wc.clear();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = (Integer)list.get(i2);
            aur aur2 = aur.gb(n3);
            Set set = (Set)list3.get(i2);
            gb gb2 = new gb((Integer)list4.get(i2), this.jRd, aur2, (Integer)list2.get(i2), set);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("#" + i2 + ": " + aur2 + ": ");
            for (SFCityBuildingOperationType sFCityBuildingOperationType : set) {
                stringBuilder.append(" " + (Object)((Object)sFCityBuildingOperationType));
            }
            this.Wc.add(gb2);
        }
        this.jQS.aKM();
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, eja.class, this.jQW);
        this.fq.dIH.a(bl2, lhu.class, this.jQX);
        this.fq.dIH.a(bl2, khh.class, this.jRa);
        this.fq.dIH.a(bl2, diw.class, this.jQY);
        this.fq.dIH.a(bl2, jfn.class, this.jQZ);
    }

    static /* synthetic */ SFManagerForCitybuilding$SESSIONSTATE a(juc juc2) {
        return juc2.jRc;
    }

    static /* synthetic */ SFGUID a(juc juc2, SFGUID sFGUID) {
        juc2.jRb = sFGUID;
        return juc2.jRb;
    }

    static /* synthetic */ List b(juc juc2) {
        return juc2.jQU;
    }

    static /* synthetic */ SFManagerForCitybuilding$SESSIONSTATE a(juc juc2, SFManagerForCitybuilding$SESSIONSTATE sFManagerForCitybuilding$SESSIONSTATE) {
        juc2.jRc = sFManagerForCitybuilding$SESSIONSTATE;
        return juc2.jRc;
    }

    static /* synthetic */ eys c(juc juc2) {
        return juc2.jQQ;
    }

    static /* synthetic */ void a(juc juc2, int[] nArray) {
        juc2.Z(nArray);
    }

    static /* synthetic */ SFGUID d(juc juc2) {
        return juc2.jRb;
    }

    static /* synthetic */ grk e(juc juc2) {
        return juc2.jRd;
    }

    static /* synthetic */ void a(juc juc2, List list, List list2, List list3, List list4) {
        juc2.a(list, list2, list3, list4);
    }

    static /* synthetic */ List f(juc juc2) {
        return juc2.Wc;
    }
}

