// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class rtq
extends SFComponentText {
    private final ndk crel;
    final /* synthetic */ nra crem;

    rtq(hoe hoe2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, nra nra2) {
        this.crem = nra2;
        super(kbr2, string, sFPoint, sFSize, kwy2, string2);
        this.crel = new rtr(this);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.crem.sqw().aaa(true, this.crel);
        this.bdx(hoe.fla(this.crem.sti()));
    }

    @Override
    public void cne() {
        this.crem.sqw().aaa(false, this.crel);
        super.cne();
    }
}

