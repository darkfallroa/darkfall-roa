// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.EnumMap;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder$Section;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class SFComponentBorder
extends kay {
    private static final int ayxl = 1;
    private static final int ayxm = 2;
    private static final int ayxn = 4;
    private static final int ayxo = 8;
    private final EnumMap ayxp = new EnumMap(SFComponentBorder$SelectorOfSection.class);
    private final kkv ayxq;
    private boolean Initialized;
    kku ayxr = kkt.ayxv;

    public SFComponentBorder(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kkv kkv2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (kkv2 != null);
        this.ayxq = kkv2;
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            SFComponentBorder$Section$STYLE sFComponentBorder$Section$STYLE = kkv2.aab(sFComponentBorder$SelectorOfSection);
            if (sFComponentBorder$Section$STYLE == null) continue;
            SFRectangle sFRectangle = sFComponentBorder$SelectorOfSection.calculateRectangle(this.ayxq, this.ovt(), this.ovu());
            SFComponentBorder$Section sFComponentBorder$Section = new SFComponentBorder$Section(kbr2, null, sFRectangle.getLocation(), sFRectangle.getSize(), sFComponentBorder$Section$STYLE);
            this.aal(sFComponentBorder$Section);
            this.ayxp.put(sFComponentBorder$SelectorOfSection, sFComponentBorder$Section);
        }
    }

    @Override
    public final SFRectangle getClientRect() {
        SFRectangle sFRectangle = this.ovw();
        sFRectangle.X += this.ayxq.pim();
        sFRectangle.Y += this.ayxq.pin();
        sFRectangle.W -= this.ayxq.pim() + this.ayxq.pio();
        sFRectangle.H -= this.ayxq.pin() + this.ayxq.pip();
        return sFRectangle;
    }

    public final SFComponentBorder$Section aaa(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection) {
        return (SFComponentBorder$Section)this.ayxp.get((Object)sFComponentBorder$SelectorOfSection);
    }

    public final void adf(SFColorRGBA sFColorRGBA) {
        for (SFComponentBorder$Section sFComponentBorder$Section : this.ayxp.values()) {
            sFComponentBorder$Section.abw(sFColorRGBA);
        }
    }

    public final SFComponentBorder$Section abx(SFPoint sFPoint) {
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            SFComponentBorder$Section sFComponentBorder$Section = (SFComponentBorder$Section)this.ayxp.get((Object)sFComponentBorder$SelectorOfSection);
            if (!this.aab((SFComponent)sFComponentBorder$Section, sFPoint)) continue;
            return sFComponentBorder$Section;
        }
        return null;
    }

    public final void aaa(kku kku2) {
        assert (!this.Initialized);
        assert (this.ayxr == kkt.ayxv);
        assert (kku2 != null);
        this.ayxr = kku2;
    }

    public final kku pik() {
        return this.ayxr;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.mag();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mag();
    }

    @Override
    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        for (kvo kvo2 : this.ayxp.values()) {
            int n3;
            int n4;
            if (!kvo2.ahn(n4 = kvo2.aaa(this, SFDimension.HORIZONTAL, n), n3 = kvo2.aaa(this, SFDimension.VERTICAL, n2))) continue;
            return true;
        }
        return false;
    }

    private void mag() {
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            SFComponentBorder$Section$STYLE sFComponentBorder$Section$STYLE = this.ayxq.aab(sFComponentBorder$SelectorOfSection);
            if (sFComponentBorder$Section$STYLE == null) continue;
            SFRectangle sFRectangle = sFComponentBorder$SelectorOfSection.calculateRectangle(this.ayxq, this.ovt(), this.ovu());
            ((SFComponentBorder$Section)this.ayxp.get((Object)sFComponentBorder$SelectorOfSection)).aai(sFRectangle);
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

