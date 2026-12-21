// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentBorder$Section;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qpw
extends hus {
    private static final SFSize chan = new SFSize(90, 34);
    private static final SFSize chao = new SFSize(420, 160);
    private boolean Initialized;
    private int chap = -1;

    public qpw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, new hvd(true), new ked(chan, chao), new hva(true));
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
        this.Initialized = false;
        super.cne();
    }

    public void ekb(int n) {
        if (n == this.chap) {
            return;
        }
        SFColorRGBA sFColorRGBA = qrv.ekg(n);
        if (sFColorRGBA == null) {
            return;
        }
        this.chap = n;
        for (SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection : SFComponentBorder$SelectorOfSection.values()) {
            SFComponentBorder$Section sFComponentBorder$Section = this.axtl.aaa(sFComponentBorder$SelectorOfSection);
            if (sFComponentBorder$Section == null) continue;
            sFComponentBorder$Section.abw(sFColorRGBA);
        }
    }

    @Override
    public void lyr() {
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        arrayList.add("Stack Vertically");
        arrayList2.add(new qpx(this));
        arrayList.add("Stack Horizontally");
        arrayList2.add(new qpy(this));
        this.lyt().aaa(arrayList.toArray(new String[arrayList.size()]), arrayList2.toArray(new ndk[arrayList2.size()]));
    }

    protected SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

