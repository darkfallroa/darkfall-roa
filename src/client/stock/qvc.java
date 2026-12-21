// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.util.SFGUID;

public class qvc {
    private Map cjfb = ner.rzk();
    private List cjds;
    private qux cjdr;

    public qvc(List list, qux qux2) {
        this.cjds = list;
        this.cjdr = qux2;
        for (SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize : SFBeneathTheRootsArenaSize.values()) {
            this.cjfb.put(sFBeneathTheRootsArenaSize, ner.rzj());
        }
    }

    public quv aaa(qve qve2, double d) {
        quv quv2;
        SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize = qve2.vns();
        List list = (List)this.cjfb.get((Object)sFBeneathTheRootsArenaSize);
        qve qve3 = this.aaa(qve2, list, d);
        if (qve3 != null) {
            list.remove(qve3);
            quv2 = this.aab(qve3);
            if (quv2 != null) {
                quv2.vnv().vrk().addAll(qve2.vrk());
                quv2.vnv().vrl().addAll(qve2.vrl());
                quv2.vnv().eok(qve2.vrn());
                quv2.vnv().eol(qve2.vro());
                quv2.vnv().aab(qve2.vrp());
                quv2.vnv().cfc(qve2.vrq());
                quv2.vnv().aaa(qve2.vns());
                quv2.vnv().aai(qve2.vrr());
                quv2.vnv().ama(qve2.vrs());
                quv2.vnv().alj(d);
                return quv2;
            }
        }
        if ((quv2 = this.aac(sFBeneathTheRootsArenaSize)) == null) {
            return null;
        }
        quv2.vnu().vrk().addAll(qve2.vrk());
        quv2.vnu().vrl().addAll(qve2.vrl());
        quv2.vnu().eok(qve2.vrn());
        quv2.vnu().eol(qve2.vro());
        quv2.vnu().aab(qve2.vrp());
        quv2.vnu().cfc(qve2.vrq());
        quv2.vnu().aaa(qve2.vns());
        quv2.vnu().aai(qve2.vrr());
        quv2.vnu().ama(qve2.vrs());
        quv2.vnu().alj(d);
        quv2.aaa(qve2.vrp());
        qve2.alk(d);
        list.add(qve2);
        return quv2;
    }

    public void aaa(qve qve2) {
        if (qve2 == null) {
            return;
        }
        List list = (List)this.cjfb.get((Object)qve2.vns());
        if (list == null) {
            return;
        }
        Iterator iterator = list.iterator();
        block0: while (iterator.hasNext()) {
            qve qve3 = (qve)iterator.next();
            if (qve3 == qve2) {
                iterator.remove();
                continue;
            }
            for (SFGUID sFGUID : qve2.vrk()) {
                if (!qve3.vrk().contains(sFGUID)) continue;
                iterator.remove();
                continue block0;
            }
        }
    }

    public boolean brs(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        boolean bl = false;
        for (List list : this.cjfb.values()) {
            if (list == null) continue;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                qve qve2 = (qve)iterator.next();
                if (qve2 == null || !qve2.vrk().contains(sFGUID)) continue;
                iterator.remove();
                bl = true;
            }
        }
        return bl;
    }

    private qve aaa(qve qve2, List list, double d) {
        if (list.isEmpty()) {
            return null;
        }
        qve qve3 = null;
        int n = Integer.MAX_VALUE;
        for (qve qve4 : list) {
            if (qve4.vrp() != qve2.vrp() || !qve4.vrq().equals(qve2.vrq())) continue;
            double d2 = d - qve4.vru();
            double d3 = d2 / this.cjdr.vpu();
            double d4 = this.cjdr.vps() + d3 * this.cjdr.vpt();
            int n2 = Math.abs(qve2.vrn() - qve4.vrn());
            if (!((double)n2 <= d4) || n2 >= n) continue;
            qve3 = qve4;
            n = n2;
        }
        return qve3;
    }

    private quv aab(qve qve2) {
        for (quv quv2 : this.cjds) {
            if (quv2.vnu() == qve2 || quv2.vnv() == qve2) {
                return quv2;
            }
            if (!quv2.vnw() || quv2.vnx()) continue;
            for (SFGUID sFGUID : qve2.vrk()) {
                if (!quv2.vnu().vrk().contains(sFGUID)) continue;
                return quv2;
            }
        }
        return null;
    }

    private quv aac(SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        for (quv quv2 : this.cjds) {
            if (!quv2.isAvailable() || quv2.vns() != sFBeneathTheRootsArenaSize) continue;
            return quv2;
        }
        return null;
    }

    public int aad(SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        List list = (List)this.cjfb.get((Object)sFBeneathTheRootsArenaSize);
        return list != null ? list.size() : 0;
    }
}

