// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public abstract class aws
extends awk {
    private List haa = ner.dwb(1);
    private List hab = ner.dwb(1);
    protected Map hac = ner.rzk();
    protected Map had = ner.rzk();
    private int hae = 16385;
    private int haf = -1;

    public aws(int n) {
        super(n);
    }

    public final List ccz() {
        return this.haa;
    }

    public final List cda() {
        return this.hab;
    }

    public final boolean and(int n) {
        if (n < 160) {
            return false;
        }
        return this.had.containsKey(n);
    }

    @Override
    public void aaa(int n, int n2, List list) {
        if (this.haf > 0 && this.haf <= n2) {
            return;
        }
        avn avn2 = (avn)this.haa.get(n);
        if (avn2 == null) {
            return;
        }
        int n3 = avn2.gsi.size();
        for (int i = 0; i < n3; ++i) {
            atj atj2;
            int n4;
            auw auw2;
            Integer n5 = (Integer)avn2.gsi.get(i);
            Integer n6 = (Integer)this.had.get(n5);
            if (n6 == null) {
                nhv.aav(5, "SFStateObjectWithEventProperties", "TimeSliceObj is NULL for PropertyIDObj: " + n5);
                continue;
            }
            if (n6 <= n2 || (auw2 = this.ane(n4 = n5.intValue())) == null || (atj2 = auw2.alf(n2)) == null) continue;
            list.add(atj2);
        }
    }

    @Override
    public void aab(int n, int n2, List list) {
        if (this.haf > 0 && this.haf <= n2) {
            return;
        }
        avn avn2 = (avn)this.hab.get(n);
        if (avn2 == null) {
            return;
        }
        int n3 = avn2.gsi.size();
        for (int i = 0; i < n3; ++i) {
            atj atj2;
            int n4;
            auw auw2;
            Integer n5 = (Integer)avn2.gsi.get(i);
            Integer n6 = (Integer)this.had.get(n5);
            if (n6 <= n2 || (auw2 = this.ane(n4 = n5.intValue())) == null || (atj2 = auw2.alf(n2)) == null) continue;
            list.add(atj2);
        }
    }

    protected final void aaa(auw auw2) {
        assert (auw2 != null);
        assert (auw2.caz() > 0);
        if (this.hac.containsKey(auw2.cba())) {
            return;
        }
        if (!this.aab(auw2.cay(), auw2.caz())) {
            return;
        }
        this.hac.put(auw2.cba(), auw2);
    }

    protected final boolean aai(Integer n) {
        assert (n != null);
        return this.hac.containsKey(n);
    }

    protected final auw ane(int n) {
        assert (n > 0);
        return (auw)this.hac.get(n);
    }

    protected final int cdb() {
        return ++this.hae;
    }

    protected final auw aab(auw auw2) {
        assert (auw2 != null);
        assert (auw2.caz() > 0);
        if (!this.hac.containsKey(auw2.cba())) {
            return null;
        }
        if (!this.aac(auw2.cay(), auw2.caz())) {
            return null;
        }
        return (auw)this.hac.remove(auw2.cba());
    }

    protected final void aaj(Integer n) {
        assert (n != null);
        assert (this.had.containsKey(n));
        this.had.remove(n);
    }

    @Override
    protected final void anc(int n) {
        Integer n2 = new Integer(n);
        for (auw auw2 : this.hac.values()) {
            this.aaa(auw2.cba(), n2);
        }
    }

    protected final void aaa(Integer n, Integer n2) {
        assert (n != null);
        assert (n2 != null);
        assert (n >= 160);
        this.had.put(n, n2);
        int n3 = n2;
        if (n3 <= this.haf) {
            return;
        }
        this.haf = n3;
    }

    private boolean aab(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int n) {
        assert (this.gyu != null);
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        assert (n > 0);
        ajk ajk2 = this.gyu.aaa(sFStateObjectConstants$EventPropertyTypes);
        if (ajk2 != null) {
            int n2 = ajk2.edw;
            if (n2 < 0 || n2 >= this.haa.size()) {
                return false;
            }
            avn avn2 = (avn)this.haa.get(n2);
            if (avn2 == null) {
                return false;
            }
            avn2.gsi.add(n);
            return true;
        }
        ajl ajl2 = this.gyu.aaa(sFStateObjectConstants$EventPropertyTypes, n);
        if (ajl2 != null) {
            int n3 = ajl2.edw;
            if (n3 < 0 || n3 >= this.hab.size()) {
                return false;
            }
            avn avn3 = (avn)this.hab.get(n3);
            if (avn3 == null) {
                return false;
            }
            avn3.gsi.add(n);
            return true;
        }
        if (this.gyu.bfw()) {
            return false;
        }
        avn avn4 = (avn)this.haa.get(0);
        if (avn4 == null) {
            return false;
        }
        avn4.gsi.add(n);
        return true;
    }

    private boolean aac(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int n) {
        assert (this.gyu != null);
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        assert (n > 0);
        ajk ajk2 = this.gyu.aaa(sFStateObjectConstants$EventPropertyTypes);
        if (ajk2 != null) {
            int n2 = ajk2.edw;
            avn avn2 = (avn)this.haa.get(n2);
            if (avn2 == null) {
                return false;
            }
            avn2.gsi.remove(new Integer(n));
            return true;
        }
        ajl ajl2 = this.gyu.aaa(sFStateObjectConstants$EventPropertyTypes, n);
        if (ajl2 != null) {
            int n3 = ajl2.edw;
            avn avn3 = (avn)this.hab.get(n3);
            if (avn3 == null) {
                return false;
            }
            avn3.gsi.remove(new Integer(n));
            return true;
        }
        if (this.gyu.bfw()) {
            return false;
        }
        avn avn4 = (avn)this.haa.get(0);
        if (avn4 == null) {
            return false;
        }
        avn4.gsi.remove(new Integer(n));
        return true;
    }
}

