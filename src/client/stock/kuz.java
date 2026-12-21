// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kuz
extends kay {
    private static int baij = 5;
    private static final SFColorRGBA baik = new SFColorRGBA(new Color(110, 110, 110));
    private List bail = new ArrayList();
    private Map baim = new HashMap();
    private final SFGuiDarkfall bain;
    private lfi azoe;
    private Set baio = new HashSet();
    private final boolean baip;
    private lfk baiq = new kva(this);
    private nfr bair = new nfr();
    private boolean axzn = false;

    public static int ekm(int n) {
        if (n <= 0) {
            return 0;
        }
        return (baij + kvb.bait.W) * n - baij;
    }

    public kuz(kbr kbr2, int n, SFPoint sFPoint, Set set2, boolean bl) {
        super(kbr2, null, sFPoint, SFSize.btwg);
        this.bain = (SFGuiDarkfall)kbr2;
        this.baip = bl;
        this.ddw(n);
        this.ddx(kvb.bait.H);
        this.aax(set2);
    }

    public void aax(Set set2) {
        this.pou();
        this.bail.addAll(set2);
        int n = (baij + kvb.bait.W) * set2.size() - baij;
        int n2 = (this.ovt() - n) / 2;
        this.dhi(n2);
        if (!this.baip) {
            this.aim(n2, set2.size());
            this.ddx(this.azoe.ovo() + this.azoe.ovu());
            if (this.axzn) {
                this.bgf(true);
            }
        }
    }

    private void pou() {
        this.bail.clear();
        for (kvb kvb2 : this.baim.values()) {
            kvb2.ous();
        }
        this.baim.clear();
        if (this.azoe != null && this.axzn) {
            this.bgf(false);
            this.azoe.ous();
        }
    }

    private void dhi(int n) {
        for (int i = 0; i < this.bail.size(); ++i) {
            int n2 = n + i * (kvb.bait.W + baij);
            kvb kvb2 = kvb.aaa(this.bain, new SFPoint(n2, 0), null, (Integer)this.bail.get(i));
            this.aal(kvb2);
            this.baim.put((Integer)this.bail.get(i), kvb2);
        }
    }

    private void aim(int n, int n2) {
        this.azoe = new lfi(this.bain, "race radio group", new SFPoint(9 + n, 40), new SFSize(37, 16), 7);
        for (int i = 0; i < n2; ++i) {
            this.azoe.abh("", true);
        }
        this.aal(this.azoe);
    }

    void pov() {
        int[] nArray = this.azoe.pvr();
        this.baio.clear();
        for (int n : nArray) {
            this.baio.add((Integer)this.bail.get(n));
        }
        this.pow();
        this.bair.abt(this.baio);
    }

    private void pow() {
        for (Integer n : this.baim.keySet()) {
            ((kvb)this.baim.get(n)).abw(this.baio.contains(n) ? SFColorRGBA.BRIGHT_WHITE : baik);
        }
    }

    public nfr pox() {
        return this.bair;
    }

    public Set vmv() {
        return new HashSet(this.baio);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.axzn = true;
        this.bgf(true);
    }

    @Override
    public void cne() {
        this.bgf(false);
        super.cne();
    }

    private void bgf(boolean bl) {
        if (this.azoe != null) {
            this.azoe.pvq().aaa(bl, this.baiq);
        }
    }

    public void aay(Set set2) {
        this.baio.clear();
        this.baio.addAll(set2);
        this.pow();
        if (this.baip) {
            return;
        }
        for (int i = 0; i < this.bail.size(); ++i) {
            Integer n = (Integer)this.bail.get(i);
            if (set2.contains(n)) {
                this.azoe.dga(i);
                continue;
            }
            this.azoe.dip(i);
        }
    }

    public void reset() {
        this.pou();
        this.aay(new HashSet());
    }
}

