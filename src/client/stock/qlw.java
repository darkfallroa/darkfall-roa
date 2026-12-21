// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;

public class qlw {
    private final njj cfsa;
    private final List cfsb = new ArrayList();
    private final ndf cfsc = new qlx(this);

    public qlw(njj njj2) {
        this.cfsa = njj2;
        this.cfsa.btpz.aab(true, qhg.class, this.cfsc);
    }

    public void dispose() {
        this.cfsa.btpz.aab(false, qhg.class, this.cfsc);
    }

    public void aaa(qly qly2) {
        this.cfsb.add(qly2);
    }

    public void aab(qly qly2) {
        this.cfsb.remove(qly2);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, String[] stringArray, qyr qyr2, boolean bl) {
        if (sFGUID == null || sFGUID2 == null || stringArray == null || stringArray.length == 0) {
            return;
        }
        qhf qhf2 = new qhf();
        qhf2.bfa(sFGUID);
        qhf2.cewl = sFGUID2;
        qhf2.cewm = new SFGUID[0];
        qhf2.cqva = stringArray.length;
        qhf2.cqvf = false;
        qhf2.cqvb = stringArray;
        if (qyr2 == null) {
            qhf2.cqvc = new String[0];
            qhf2.cqvd = new int[0];
            qhf2.cqve = new int[]{bl ? 1 : 0};
        } else {
            qyr2.bmi(bl);
            List list = qyr2.wlq();
            ArrayList<String> arrayList = new ArrayList<String>();
            ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
            ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
            for (String string : qyr2.wlr()) {
                for (int i = 0; i < list.size(); ++i) {
                    int n = qyr2.aew((String)list.get(i), string);
                    if (n <= 0) continue;
                    arrayList.add(string);
                    arrayList2.add(i);
                    arrayList3.add(n);
                }
            }
            if (bl) {
                arrayList.add("");
                arrayList2.add(-1);
                arrayList3.add(1);
            }
            qhf2.cqvc = arrayList.toArray(new String[0]);
            qhf2.cqvd = new int[arrayList2.size()];
            qhf2.cqve = new int[arrayList3.size()];
            for (int i = 0; i < arrayList2.size(); ++i) {
                qhf2.cqvd[i] = (Integer)arrayList2.get(i);
                qhf2.cqve[i] = (Integer)arrayList3.get(i);
            }
        }
        this.cfsa.btqb.aah(qhf2);
    }

    public void aab(SFGUID sFGUID, SFGUID sFGUID2, List list) {
        if (sFGUID == null) {
            return;
        }
        qhf qhf2 = new qhf();
        qhf2.bfa(sFGUID);
        qhf2.cewl = sFGUID2;
        qhf2.cewm = list.toArray(new SFGUID[0]);
        this.cfsa.btqb.aah(qhf2);
    }

    public void aac(SFGUID sFGUID, SFGUID sFGUID2, List list) {
        if (sFGUID == null) {
            return;
        }
        qhf qhf2 = new qhf();
        qhf2.bfa(sFGUID);
        qhf2.cewl = sFGUID2;
        qhf2.cewm = list.toArray(new SFGUID[0]);
        qhf2.cewn = true;
        this.cfsa.btqb.aah(qhf2);
    }

    void aaa(qhg qhg2) {
        for (qly qly2 : this.cfsb) {
            qly2.aab(qhg2);
        }
    }
}

