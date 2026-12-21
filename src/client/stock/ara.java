// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ara
extends aqs {
    ana gbt = new ana();
    private Map gbu = ner.rzk();
    private Map gbv = ner.rzk();
    private Set gbw = ner.rzl();
    private int fjt = 0;
    private int dfe = 0;

    public ara(aiq aiq2) {
        super(aiq2);
    }

    public void aaa(int n, long l) {
        HashMap hashMap = new HashMap();
        this.aaa(n, 0, false, hashMap, true, l);
    }

    public void aaa(int n, int n2, boolean bl, Map map2, boolean bl2, long l) {
        mcx mcx2 = (mcx)this.gbu.get(n);
        if (mcx2 == null) {
            mcx2 = new mcx();
            mcx2.bbh(n);
        }
        mcx2.dmn(n2);
        mcx2.akk(bl);
        mcx2.abf(map2);
        if (bl2) {
            long l2 = this.MessageDelegator.kbz().getTimeInMillis();
            if (mcx2.qtb() > 0L) {
                long l3 = eak.aab(mcx2.qtb(), l);
                if (l2 - l3 >= l) {
                    mcx2.aby(l2);
                } else {
                    mcx2.aby(mcx2.qtb());
                }
            } else {
                mcx2.aby(this.MessageDelegator.kbz().getTimeInMillis());
            }
        }
        if (bl) {
            mcx2.abx(this.MessageDelegator.kbz().getTimeInMillis());
            this.gbw.add(n);
        }
        if (!this.gbu.containsKey(n)) {
            this.gbu.put(n, mcx2);
        }
    }

    public mcx ajz(int n) {
        if (this.gbu.containsKey(n)) {
            return (mcx)this.gbu.get(n);
        }
        return null;
    }

    public void bwf() {
        this.gbu.putAll(this.gbt.ahc(this.fxz.getGUID()));
        this.gbw.addAll(this.gbt.ahb(this.fxz.getGUID()));
        for (mcx mcx2 : this.gbu.values()) {
            if (!mcx2.qsz()) continue;
            this.gbw.add(mcx2.fla());
        }
    }

    public Map bwg() {
        return this.gbu;
    }

    public Map bwh() {
        return this.gbv;
    }

    public void aaj(String string, String string2) {
        Map map2 = (Map)this.gbv.get(string2);
        if (map2 == null) {
            map2 = ner.rzk();
            map2.put(string, 1);
        } else {
            Integer n = (Integer)map2.get(string);
            map2.put(string, n == null ? 1 : n + 1);
        }
        this.gbv.put(string2, map2);
    }

    public void aaf(String string, int n) {
        this.gbt.aab(string, n, this.fxz.getGUID());
    }

    public void aep(String string) {
        this.gbt.aac(string, this.fxz.getGUID());
    }

    public void aka(int n) {
        this.gbw.add(n);
    }

    public Set bwi() {
        return this.gbw;
    }

    public void aav(List list) {
        this.gbw.addAll(list);
    }

    public boolean aai(int[] nArray) {
        for (int n : nArray) {
            if (this.gbw.contains(n)) continue;
            return false;
        }
        return true;
    }

    public void bwj() {
        nhv.aav(5, "SFTaskPersistenceInfo", "updateExportedTaskHistoricCharId() PSO GUID: " + String.valueOf(this.fxz.getGUID()) + " Historic ID: " + this.fjt);
        this.gbt.aak(this.fxz.getGUID(), this.fjt);
    }

    public void bwk() {
        nhv.aav(5, "SFTaskPersistenceInfo", "updateRestoredTaskHistoricCharID() PSO GUID: " + String.valueOf(this.fxz.getGUID()) + " Historic ID: " + this.fjt);
        this.gbt.aal(this.fxz.getGUID(), this.fjt);
    }

    public void akb(int n) {
        this.fjt = n;
    }

    public void aiv(int n) {
        this.dfe = n;
    }

    public void aab(int n, long l) {
        if (this.gbw.contains(n)) {
            this.gbw.remove(n);
        }
        this.aac(n, l);
    }

    public void aac(int n, long l) {
        if (this.gbu.containsKey(n)) {
            mcx mcx2 = (mcx)this.gbu.get(n);
            this.gbu.remove(n);
            Map map2 = mcx2.fhs();
            map2.clear();
            mcx2.abf(map2);
            this.gbu.put(n, mcx2);
            this.aaa(mcx2.fla(), 0, false, map2, true, l);
        }
    }
}

