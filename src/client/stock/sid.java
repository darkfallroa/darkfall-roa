// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class sid
implements ndk {
    final /* synthetic */ sia cvwz;

    sid(sia sia2) {
        this.cvwz = sia2;
    }

    @Override
    public final void observeEvent() {
        if (this.cvwz.cvwt == null) {
            this.cvwz.cvwt = new hla(this.cvwz.lyt(), null, SFPoint.ZERO, new SFSize(400, 300), SFGuiDarkfall.anuk, lll.bdbl, sia.cvwv);
        }
        this.cvwz.cvwt.aaa(this.cvwz.cvwp, (Boolean)true);
    }
}

