// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentSortableList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class huk
extends koc
implements jzv,
jzw {
    private SFComponentSortableList aopk;
    private int aopl;
    private SFComponent aopm;
    private boolean Initialized = false;

    public huk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kod kod2, SFComponentSortableList sFComponentSortableList, int n, SFComponent sFComponent) {
        super(kbr2, string, sFPoint, sFSize, kod2);
        this.aopk = sFComponentSortableList;
        this.aopl = n;
        this.aopm = sFComponent;
        this.aal(sFComponent);
    }

    public SFComponentSortableList moq() {
        return this.aopk;
    }

    public void aaa(SFComponentSortableList sFComponentSortableList) {
        this.aopk = sFComponentSortableList;
    }

    public int mor() {
        return this.aopl;
    }

    public void cxw(int n) {
        this.aopl = n;
    }

    public SFComponent mos() {
        return this.aopm;
    }

    public void aaa(SFComponent sFComponent) {
        this.aopm = sFComponent;
    }

    public boolean aaa(huk huk2) {
        if (huk2.moq() != this.moq()) {
            return false;
        }
        this.moq().aha(this.aopl, huk2.mor());
        return true;
    }

    @Override
    public void lyn() {
    }

    @Override
    public void lyo() {
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        if (this.lyt().anuw.ots()) {
            this.lyt().anuw.aaa(this, this.axfv.ozi());
        }
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (kay2 instanceof ifm) {
            if (!bl) {
                this.aad(((SFGuiDarkfall)this.axfv).anuw.otp());
                this.moq().dhj(this.aopl);
                return false;
            }
            return true;
        }
        if (kay2 instanceof huk) {
            if (!bl && !this.moq().poz()) {
                this.aad(this.lyt().anuw.otp());
                return this.aaa((huk)kay2);
            }
            return ((huk)kay2).moq() == this.moq();
        }
        return false;
    }

    @Override
    public void lyp() {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof huk && !this.moq().poz();
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }
}

