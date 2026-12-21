// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFSize;

public final class iri {
    public final int jeo;
    public final int jep;
    public final int jeq;
    public final int jer;
    public final int jes;
    public final int jet;
    public final int jeu;
    public final int jev;
    private final EnumMap jew;
    static final /* synthetic */ boolean s;

    public iri(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, jjs[] jjsArray) {
        this.jep = n2;
        this.jeo = n3;
        this.jeq = n4;
        this.jer = n5;
        this.jeu = n6;
        this.jev = n7;
        this.jet = n8;
        this.jes = n9;
        this.jew = new EnumMap(SFComponentBorder$SelectorOfSection.class);
        for (int i2 = 0; i2 < jjsArray.length; ++i2) {
            if (!s && this.jew.get((Object)jjsArray[i2].jGN) != null) {
                throw new AssertionError();
            }
            this.jew.put(jjsArray[i2].jGN, jjsArray[i2]);
        }
    }

    public jjs a(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection) {
        return (jjs)this.jew.get((Object)sFComponentBorder$SelectorOfSection);
    }

    public int bIu() {
        return this.a((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT).hO.ang.W;
    }

    public int bIv() {
        return this.a((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT).hO.ang.H;
    }

    public int bIw() {
        return this.a((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT).hO.ang.W;
    }

    public int bIx() {
        return this.a((SFComponentBorder$SelectorOfSection)SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT).hO.ang.H;
    }

    public final SFSize bIy() {
        return new SFSize(this.bIu() + this.bIw(), this.bIv() + this.bIx());
    }

    public final SFSize bIz() {
        int n2 = Math.min(this.jep + this.jeq, this.jeu + this.jet);
        int n3 = Math.min(this.jeo + this.jev, this.jer + this.jes);
        return new SFSize(this.bIu() + n2 + this.bIw(), this.bIv() + n3 + this.bIx());
    }

    public final boolean bIA() {
        for (jjs jjs2 : this.jew.values()) {
            if (jjs2.jGO != SFComponentBorder$Section$STYLE$BehaviorEnum.Move) continue;
            return true;
        }
        return false;
    }

    public final boolean isResizable() {
        for (jjs jjs2 : this.jew.values()) {
            if (jjs2.jGO != SFComponentBorder$Section$STYLE$BehaviorEnum.Size) continue;
            return true;
        }
        return false;
    }

    private void a(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2, int n3) {
    }

    private void a(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2) {
    }

    private void b(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2) {
    }

    private void c(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2) {
    }

    private void d(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2) {
    }

    public final SFSize bIB() {
        return new SFSize(this.bIC(), this.bID());
    }

    public final int bIC() {
        int n2 = this.jep + this.jeq;
        int n3 = this.jeu + this.jet;
        return this.bIu() + Math.max(n2, n3) + this.bIw();
    }

    public final int bID() {
        int n2 = this.jeo + this.jev;
        int n3 = this.jer + this.jes;
        return this.bIv() + Math.max(n2, n3) + this.bIx();
    }

    static {
        s = !kkb.class.desiredAssertionStatus();
    }
}

