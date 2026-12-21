// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.IObserverTableHeaderButton$SortOrder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwd
extends kwa {
    private kvo atlo;
    private final nke bamj = new nke();
    private final nki bamk = new nki(12, 24, "gui/button/sort_asc.dds", "gui/button/sort_desc.dds", true, true);
    public boolean baml;
    private IObserverTableHeaderButton$SortOrder azck = IObserverTableHeaderButton$SortOrder.Ascending;

    public kwd(SFGuiDarkfall sFGuiDarkfall, String string, int n, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2) {
        super(sFGuiDarkfall, string, n, sFPoint, sFSize, kwy2, string2);
        this.atlo = new kvo(this.axfv, null, new SFPoint(this.ovt() - 15, this.ovu() / 2 - 12), new SFSize(12, 24), this.bamk.dyk(0));
        this.aal(this.atlo);
        this.atlo.abw(new SFColorRGBA(new Color(235, 191, 92)));
        this.atlo.bew(true);
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = this.ovt();
        this.bame.ddw(this.baml ? n - 15 : n);
        this.atlo.ddu(n - 15);
        int n2 = this.ovu();
        this.bame.ddx(n2);
        this.atlo.ddv(n2 / 2 - 12);
    }

    @Override
    public void lys() {
        this.baml = true;
        this.azck = this.azck == IObserverTableHeaderButton$SortOrder.Ascending ? IObserverTableHeaderButton$SortOrder.Descending : IObserverTableHeaderButton$SortOrder.Ascending;
        this.atlo.aag(this.bamk.dyk(this.azck.ordinal()));
        this.atlo.bew(false);
        this.bame.ddw(this.ovt() - 15);
        this.bamj.aab(this.bamb, this.azck);
    }

    public nke ppx() {
        return this.bamj;
    }

    @Override
    public SFComponentText ppu() {
        return this.bame;
    }

    @Override
    public int ppv() {
        return this.bamb;
    }

    @Override
    public void reset() {
        this.atlo.bew(true);
        this.azck = IObserverTableHeaderButton$SortOrder.Ascending;
        this.baml = false;
        this.bame.ddw(this.ovt());
    }
}

