// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class cce
implements Comparable {
    public int ID;
    public int CurrentStage;
    public int ofk;
    public String Name;
    public String Description;
    public String ofl;
    public String ofm;
    public boolean fft;
    public boolean Repeatable;
    public long ofn = 0L;
    public long ofo = 0L;
    public long AvailabilityTimeWindow = 0L;
    public int[] ofp = new int[0];
    public int[] ofq = new int[0];
    public int[] ofr = new int[0];
    public int[] ofs = new int[0];
    public int[] oft = new int[0];
    @Deprecated
    public int[] ofu = new int[0];
    public String[] ofv = new String[0];
    public eaj[] ofw = new eaj[0];
    private List ofx = ner.rzj();

    public cce() {
        this(0, 0, 0, "Task Name", "Task Description", "Stage Description", "Stage Short Descrption", new int[0], new int[0], new String[0], false, false, new eaj[0], 0L, 0L, 0L);
    }

    public cce(int n, int n2, int n3, String string, String string2, String string3, String string4, int[] nArray, int[] nArray2, String[] stringArray, boolean bl, boolean bl2, eaj[] eajArray, long l, long l2, long l3) {
        this.ID = n;
        this.CurrentStage = n2;
        this.ofk = n3;
        this.Name = string;
        this.Description = string2;
        this.ofl = string3;
        this.ofm = string4;
        this.fft = bl;
        this.ofs = nArray;
        this.oft = nArray2;
        this.ofv = stringArray;
        this.Repeatable = bl2;
        this.ofw = eajArray;
        this.ofw = new eaj[eajArray.length];
        for (int i = 0; i < eajArray.length; ++i) {
            this.ofw[i] = eajArray[i];
        }
        this.ofn = l;
        this.AvailabilityTimeWindow = l2;
        this.ofo = l3;
    }

    public void aae(int n, int n2, int n3) {
        nlc nlc2 = new nlc(n, n2, n3);
        this.ofx.add(nlc2);
        this.ofp = new int[this.ofx.size()];
        this.ofq = new int[this.ofx.size()];
        this.ofr = new int[this.ofx.size()];
        for (int i = 0; i < this.ofx.size(); ++i) {
            this.ofp[i] = (Integer)((nlc)this.ofx.get((int)i)).bszv;
            this.ofr[i] = (Integer)((nlc)this.ofx.get((int)i)).bszw;
            this.ofq[i] = (Integer)((nlc)this.ofx.get((int)i)).bszx;
        }
    }

    public Map bdm() {
        Map map2 = ner.rzk();
        for (int i = 0; i < this.ofp.length; ++i) {
            int n = this.ofp[i];
            int n2 = this.ofr[i];
            map2.put(n, n2);
        }
        return map2;
    }

    public Map fki() {
        Map map2 = ner.rzk();
        for (int i = 0; i < this.ofs.length; ++i) {
            map2.put(this.ofs[i], this.oft[i]);
        }
        return map2;
    }

    public List fkj() {
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(Arrays.asList(this.ofv));
        return arrayList;
    }

    public eaj[] fkk() {
        return this.ofw;
    }

    public String fkl() {
        return new nmc(this.Name).fjh();
    }

    public String fkm() {
        return new nmc(this.ofl).fjh();
    }

    public String fkn() {
        return new nmc(this.Description).fjh();
    }

    public int compareTo(Object object) {
        return this.ID - ((cce)object).ID;
    }
}

