// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public abstract class bgx
extends cgf {
    protected TreeMap jjz;
    protected List jka = ner.rzj();
    private final int jkb = 1100;

    public bgx() {
        this.ObjectType = 122;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.MessageDelegator != null);
        for (bgw bgw2 : this.jka) {
            this.aaa(bgw2.ID, bgw2.gnq, bgw2.ResourceType, bgw2.Position, bgw2.gnr, bgw2.aigi);
        }
        this.jka = null;
    }

    protected int aaa(int n, String string, int n2, SFVector3 sFVector3, boolean bl) {
        return this.aaa(n, string, n2, sFVector3, bl, 0);
    }

    protected int aaa(int n, String string, int n2, SFVector3 sFVector3, boolean bl, int n3) {
        if (this.MessageDelegator == null) {
            assert (n != 0);
            bgw bgw2 = new bgw();
            bgw2.ID = n;
            bgw2.Position = sFVector3;
            bgw2.ResourceType = n2;
            bgw2.gnq = string;
            bgw2.gnr = bl;
            bgw2.aigi = n3;
            this.jka.add(bgw2);
            return bgw2.ID;
        }
        assert (string != null);
        assert (n2 > 0);
        assert (sFVector3 != null);
        if (this.jjz != null && this.jjz.containsKey(n)) {
            return 0;
        }
        if (this.jjz == null) {
            this.jjz = ner.rzt();
        }
        if (n == 0) {
            if (bl) {
                for (n = 1; this.jjz.containsKey(n) && n < 1100; ++n) {
                }
                assert (n < 1100);
                if (n >= 1100) {
                    return 0;
                }
            } else {
                n = 1100;
                while (this.jjz.containsKey(n)) {
                    ++n;
                }
            }
        } else assert (!this.jjz.containsKey(n));
        bgw bgw3 = new bgw();
        bgw3.ID = n;
        bgw3.Position = sFVector3;
        bgw3.ResourceType = n2;
        bgw3.gnq = string;
        bgw3.gnr = bl;
        bgw3.aigi = n3;
        this.jjz.put(n, bgw3);
        this.aac(bgw3);
        return n;
    }

    protected bgw asz(int n) {
        if (this.jjz == null) {
            return null;
        }
        bgw bgw2 = (bgw)this.jjz.get(n);
        if (bgw2 == null) {
            return null;
        }
        this.jjz.remove(n);
        if (this.jjz.size() == 0) {
            this.jjz = null;
        }
        this.aad(bgw2);
        return bgw2;
    }

    protected abstract void aac(bgw var1);

    protected abstract void aad(bgw var1);

    private void aaa(enn enn2) {
        enr enr2 = (enr)this.MessageDelegator.aap(22788, enn2.ess(), enn2.aej());
        enr2.dsi = this.ahk(enn2.afrj);
        enr2.ago = 1;
        enr2.nhn = enn2.nhn;
        this.MessageDelegator.abd(enr2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 22787: {
                this.aaa((enn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public bgw[] ahk(boolean bl) {
        if (this.jjz == null || this.jjz.size() == 0) {
            return new bgw[0];
        }
        if (bl) {
            bgw[] bgwArray = new bgw[this.jjz.size()];
            return this.jjz.values().toArray(bgwArray);
        }
        bgw[] bgwArray = new bgw[this.jjz.headMap(1100).size()];
        return this.jjz.headMap(1100).values().toArray(bgwArray);
    }

    public bgw[] dqs() {
        if (this.jjz == null || this.jjz.size() == 0) {
            return new bgw[0];
        }
        ArrayList arrayList = ner.rzj();
        for (bgw bgw2 : this.jjz.values()) {
            if (!bgw2.gnr) continue;
            arrayList.add(bgw2);
        }
        return arrayList.toArray(new bgw[arrayList.size()]);
    }

    public int dqt() {
        if (this.jjz == null) {
            return 0;
        }
        int n = 0;
        for (bgw bgw2 : this.jjz.values()) {
            if (!bgw2.gnr) continue;
            ++n;
        }
        return n;
    }
}

