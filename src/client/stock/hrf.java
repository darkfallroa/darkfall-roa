// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFTutorialTopics;

public class hrf {
    public static final hhq anzt = hhq.akxy;
    private final ndk anzu = new hrg(this);
    private final SFGuiDarkfall anzv;
    boolean Initialized;
    private hsa anzw;

    public hrf(SFGuiDarkfall sFGuiDarkfall) {
        this.anzv = sFGuiDarkfall;
        this.Initialized = true;
        this.bal(true);
    }

    public final void mhh() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
    }

    public final hsa mhi() {
        assert (this.Initialized);
        return this.anzw;
    }

    public final void mhj() {
        if (this.anzv.mfz().aofv.ojc()) {
            if (this.anzv.ansd.mfm()) {
                this.anzv.ansd.mfp();
            }
            hsa hsa2 = this.anzv.mfz().aofv.ojd();
            assert (hsa2 != null);
            this.anzw = hsa2;
            this.anzv.ansd.mfo();
            this.anzv.aaa(SFTutorialTopics.ENCHANT);
        } else {
            this.anzv.ansd.bay(false);
        }
    }

    private void bal(boolean bl) {
        this.anzv.mfz().aofv.ojf().aaa(bl, this.anzu);
    }
}

