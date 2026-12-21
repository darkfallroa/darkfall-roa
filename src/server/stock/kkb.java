// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kkb
extends alc {
    private static final int kyI = 1;
    private static final int kyJ = 2;
    private static final int kyK = 4;
    private static final int kyL = 8;
    private final EnumMap kyM = new EnumMap(SFComponentBorder$SelectorOfSection.class);
    private final iri kyN;
    private boolean Initialized;
    private jsi kyO = cdf.dzj;

    public kkb(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, iri iri2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (iri2 != null);
        this.kyN = iri2;
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            jjs jjs2 = iri2.a(sFComponentBorder$SelectorOfSection);
            if (jjs2 == null) continue;
            SFRectangle sFRectangle = sFComponentBorder$SelectorOfSection.calculateRectangle(this.kyN, this.getWidth(), this.getHeight());
            cgp cgp2 = new cgp(hnf2, (String)null, sFRectangle.getLocation(), sFRectangle.getSize(), jjs2);
            this.c(cgp2);
            this.kyM.put(sFComponentBorder$SelectorOfSection, cgp2);
        }
    }

    public final SFRectangle getClientRect() {
        SFRectangle sFRectangle = this.Se();
        sFRectangle.X += this.kyN.bIu();
        sFRectangle.Y += this.kyN.bIv();
        sFRectangle.W -= this.kyN.bIu() + this.kyN.bIw();
        sFRectangle.H -= this.kyN.bIv() + this.kyN.bIx();
        return sFRectangle;
    }

    public final cgp b(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection) {
        return (cgp)this.kyM.get((Object)sFComponentBorder$SelectorOfSection);
    }

    public final cgp M(SFPoint sFPoint) {
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            cgp cgp2 = (cgp)this.kyM.get((Object)sFComponentBorder$SelectorOfSection);
            if (!this.a((eqi)cgp2, sFPoint)) continue;
            return cgp2;
        }
        return null;
    }

    public final void a(jsi jsi2) {
        assert (!this.Initialized);
        assert (this.kyO == cdf.dzj);
        assert (jsi2 != null);
        this.kyO = jsi2;
    }

    public final jsi adO() {
        return this.kyO;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.oZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.oZ();
    }

    @Override
    protected boolean e(int n2, int n3) {
        if (!super.e(n2, n3)) {
            return false;
        }
        for (cgp cgp2 : this.kyM.values()) {
            int n4;
            int n5;
            if (!cgp2.contains(n5 = cgp2.a(this, SFDimension.HORIZONTAL, n2), n4 = cgp2.a(this, SFDimension.VERTICAL, n3))) continue;
            return true;
        }
        return false;
    }

    private void oZ() {
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            jjs jjs2 = this.kyN.a(sFComponentBorder$SelectorOfSection);
            if (jjs2 == null) continue;
            SFRectangle sFRectangle = sFComponentBorder$SelectorOfSection.calculateRectangle(this.kyN, this.getWidth(), this.getHeight());
            ((cgp)this.kyM.get((Object)sFComponentBorder$SelectorOfSection)).j(sFRectangle);
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ jsi a(kkb kkb2) {
        return kkb2.kyO;
    }
}

