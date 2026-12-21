// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class lca
extends SFComponentText {
    private final ndk crdr;
    final /* synthetic */ nra crds;

    lca(hmb hmb2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2, nra nra2) {
        this.crds = nra2;
        super(kbr2, string, sFPoint, sFSize, kwy2, string2);
        this.crdr = new rtm(this);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.crds.sqw().aaa(true, this.crdr);
        this.bdx(hmb.fky(this.crds.sti()));
    }

    @Override
    public void cne() {
        this.crds.sqw().aaa(false, this.crdr);
        super.cne();
    }
}

