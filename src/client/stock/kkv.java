// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFSize;

public final class kkv {
    public final int ayxx;
    public final int ayxy;
    public final int ayxz;
    public final int ayya;
    public final int ayyb;
    public final int ayyc;
    public final int ayyd;
    public final int ayye;
    private final EnumMap ayyf;
    static final /* synthetic */ boolean ayyg;

    public kkv(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, SFComponentBorder$Section$STYLE[] sFComponentBorder$Section$STYLEArray) {
        this.ayxy = n;
        this.ayxx = n2;
        this.ayxz = n3;
        this.ayya = n4;
        this.ayyd = n5;
        this.ayye = n6;
        this.ayyc = n7;
        this.ayyb = n8;
        this.ayyf = new EnumMap(SFComponentBorder$SelectorOfSection.class);
        for (int i = 0; i < sFComponentBorder$Section$STYLEArray.length; ++i) {
            if (!ayyg && this.ayyf.get((Object)sFComponentBorder$Section$STYLEArray[i].ayyj) != null) {
                throw new AssertionError();
            }
            this.ayyf.put(sFComponentBorder$Section$STYLEArray[i].ayyj, sFComponentBorder$Section$STYLEArray[i]);
        }
    }

    public SFComponentBorder$Section$STYLE aab(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection) {
        return (SFComponentBorder$Section$STYLE)this.ayyf.get((Object)sFComponentBorder$SelectorOfSection);
    }

    public int pim() {
        return this.aab((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT).ayyk.btxx.W;
    }

    public int pin() {
        return this.aab((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT).ayyk.btxx.H;
    }

    public int pio() {
        return this.aab((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT).ayyk.btxx.W;
    }

    public int pip() {
        return this.aab((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT).ayyk.btxx.H;
    }

    public final SFSize piq() {
        return new SFSize(this.pim() + this.pio(), this.pin() + this.pip());
    }

    public final SFSize pir() {
        int n = Math.min(this.ayxy + this.ayxz, this.ayyd + this.ayyc);
        int n2 = Math.min(this.ayxx + this.ayye, this.ayya + this.ayyb);
        return new SFSize(this.pim() + n + this.pio(), this.pin() + n2 + this.pip());
    }

    public final boolean pis() {
        for (SFComponentBorder$Section$STYLE sFComponentBorder$Section$STYLE : this.ayyf.values()) {
            if (sFComponentBorder$Section$STYLE.ayym != SFComponentBorder$Section$STYLE$BehaviorEnum.Move) continue;
            return true;
        }
        return false;
    }

    public final boolean pit() {
        for (SFComponentBorder$Section$STYLE sFComponentBorder$Section$STYLE : this.ayyf.values()) {
            if (sFComponentBorder$Section$STYLE.ayym != SFComponentBorder$Section$STYLE$BehaviorEnum.Size) continue;
            return true;
        }
        return false;
    }

    private void aaa(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n, int n2) {
    }

    private void aaa(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n) {
    }

    private void aab(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n) {
    }

    private void aac(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n) {
    }

    private void aad(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n) {
    }

    public final SFSize piu() {
        return new SFSize(this.piv(), this.piw());
    }

    public final int piv() {
        int n = this.ayxy + this.ayxz;
        int n2 = this.ayyd + this.ayyc;
        return this.pim() + Math.max(n, n2) + this.pio();
    }

    public final int piw() {
        int n = this.ayxx + this.ayye;
        int n2 = this.ayya + this.ayyb;
        return this.pin() + Math.max(n, n2) + this.pip();
    }

    static {
        ayyg = !SFComponentBorder.class.desiredAssertionStatus();
    }
}

