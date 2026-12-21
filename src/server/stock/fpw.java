// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public abstract class fpw
extends esw {
    protected TreeMap gmG;
    protected List gmH = kvs.cgy();
    private final int gmI = 100;

    public fpw() {
        this.ObjectType = 122;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.MessageDelegator != null);
        for (igf igf2 : this.gmH) {
            this.a(igf2.ID, igf2.bD, igf2.ResourceType, igf2.Position, igf2.dCB);
        }
        this.gmH = null;
    }

    protected int a(int n2, String string, int n3, SFVector3 sFVector3, boolean bl2) {
        if (this.MessageDelegator == null) {
            assert (n2 != 0);
            igf igf2 = new igf();
            igf2.ID = n2;
            igf2.Position = sFVector3;
            igf2.ResourceType = n3;
            igf2.bD = string;
            igf2.dCB = bl2;
            this.gmH.add(igf2);
            return igf2.ID;
        }
        assert (string != null);
        assert (n3 > 0);
        assert (sFVector3 != null);
        if (this.gmG != null && this.gmG.containsKey(n2)) {
            return 0;
        }
        if (this.gmG == null) {
            this.gmG = kvs.cgJ();
        }
        if (n2 == 0) {
            if (bl2) {
                for (n2 = 1; this.gmG.containsKey(n2) && n2 < 100; ++n2) {
                }
                assert (n2 < 100);
                if (n2 >= 100) {
                    return 0;
                }
            } else {
                n2 = 100;
                while (this.gmG.containsKey(n2)) {
                    ++n2;
                }
            }
        } else assert (!this.gmG.containsKey(n2));
        igf igf3 = new igf();
        igf3.ID = n2;
        igf3.Position = sFVector3;
        igf3.ResourceType = n3;
        igf3.bD = string;
        igf3.dCB = bl2;
        this.gmG.put(n2, igf3);
        this.a(igf3);
        return n2;
    }

    protected igf ue(int n2) {
        if (this.gmG == null) {
            return null;
        }
        igf igf2 = (igf)this.gmG.get(n2);
        if (igf2 == null) {
            return null;
        }
        this.gmG.remove(n2);
        if (this.gmG.size() == 0) {
            this.gmG = null;
        }
        this.b(igf2);
        return igf2;
    }

    protected abstract void a(igf var1);

    protected abstract void b(igf var1);

    private void a(ash ash2) {
        fnn fnn2 = (fnn)this.MessageDelegator.a(22788, ash2.alC(), ash2.cC());
        fnn2.gjr = this.iW(ash2.bac);
        fnn2.TQ = 1;
        fnn2.bu = ash2.bu;
        this.MessageDelegator.w(fnn2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 22787: {
                this.a((ash)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public igf[] iW(boolean bl2) {
        if (this.gmG == null || this.gmG.size() == 0) {
            return new igf[0];
        }
        if (bl2) {
            igf[] igfArray = new igf[this.gmG.size()];
            return this.gmG.values().toArray(igfArray);
        }
        igf[] igfArray = new igf[this.gmG.headMap(100).size()];
        return this.gmG.headMap(100).values().toArray(igfArray);
    }

    public igf[] aSR() {
        igf[] igfArray;
        if (this.gmG == null || this.gmG.size() == 0) {
            return new igf[0];
        }
        Iterator iterator = this.gmG.values().iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            igfArray = (igf[])iterator.next();
            if (!igfArray.dCB) continue;
            ++n2;
        }
        iterator = this.gmG.values().iterator();
        igfArray = new igf[n2];
        iterator = this.gmG.values().iterator();
        int n3 = 0;
        while (iterator.hasNext()) {
            igf igf2 = (igf)iterator.next();
            if (!igf2.dCB) continue;
            igfArray[n3] = igf2;
            ++n3;
        }
        return igfArray;
    }

    public int aSS() {
        if (this.gmG == null) {
            return 0;
        }
        int n2 = 0;
        for (igf igf2 : this.gmG.values()) {
            if (!igf2.dCB) continue;
            ++n2;
        }
        return n2;
    }
}

