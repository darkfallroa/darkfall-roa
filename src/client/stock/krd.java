// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class krd
extends kps {
    private final krf azsy;
    private final lfz azsz;
    private final ArrayList azta = new ArrayList();
    public final List aztb = Collections.unmodifiableList(this.azta);
    private boolean Initialized;

    public krd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, krf krf2, lfz lfz2, kbf[] kbfArray) {
        this(kbr2, string, sFPoint, sFSize, krf2, lfz2, new lfx(lfz2), kbfArray);
    }

    private krd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, krf krf2, lfz lfz2, lfx lfx2, kbf[] kbfArray) {
        super(kbr2, string, sFPoint, sFSize, krf2.azti, lfx2, kbfArray);
        this.azsy = krf2;
        assert (nfe.ahn(this.azsy));
        this.azsz = lfz2;
    }

    public final ndi plx() {
        return super.plh();
    }

    public final int dgk(int n) {
        return this.pma().dee(n);
    }

    public final void aih(int n, int n2) {
        this.pma().aho(n, n2);
    }

    public final int ply() {
        return super.aam(SFDimension.VERTICAL);
    }

    public final int plz() {
        return super.aam(SFDimension.HORIZONTAL);
    }

    public final boolean dgl(int n) {
        return n == this.ply();
    }

    public final boolean aag(int n, Object object) {
        return this.azsz.aae(n, object);
    }

    public final void dgm(int n) {
        int n2 = this.psk().X;
        SFRectangle sFRectangle = new SFRectangle(n2, this.aam(SFDimension.VERTICAL, n), this.ovt() - n2, this.aan(SFDimension.VERTICAL, n));
        this.aak(sFRectangle);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bgd(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bgd(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    protected void aag(int n, int n2, int n3, int n4) {
        SFComponent sFComponent;
        int n5;
        int n6;
        assert (this.Initialized);
        assert (n2 >= 0 && n2 <= n4);
        assert (n >= 0 && n <= n3);
        int n7 = this.azta.size();
        for (n6 = n5 = n3 - n + 1; n6 < n7; ++n6) {
            sFComponent = (SFComponent)this.azta.get(n6);
            if (sFComponent == null) continue;
            sFComponent.ous();
        }
        krd.aaa(this.azta, n5);
        for (n6 = n7; n6 < n5; ++n6) {
            sFComponent = this.dgn(n6);
            this.azta.set(n6, sFComponent);
            if (sFComponent == null) continue;
            this.aal(sFComponent);
        }
        super.aag(n, n2, n3, n4);
    }

    protected abstract SFComponent dgn(int var1);

    private static void aaa(ArrayList arrayList, int n) {
        while (arrayList.size() > n) {
            arrayList.remove(arrayList.size() - 1);
        }
        while (arrayList.size() < n) {
            arrayList.add(null);
        }
    }

    private kbi pma() {
        return (kbi)this.aal(SFDimension.HORIZONTAL);
    }

    private void bgd(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

