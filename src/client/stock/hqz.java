// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hqz {
    public static final hhq anze = hhq.akxy;
    public final ndk anzf = new hra(this);
    private final ndk anzg = new hrb(this);
    final SFGuiDarkfall anzh;
    boolean Initialized;
    private hsa anzi;
    private hry anzj;

    public hqz(SFGuiDarkfall sFGuiDarkfall) {
        this.anzh = sFGuiDarkfall;
        this.Initialized = true;
        this.bal(true);
    }

    public final void mhc() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
    }

    public final void aaa(hsa hsa2) {
        assert (this.Initialized);
        assert (hsa2 != null);
        assert (this.anzh.mfz().aofz.aag(hsa2) != null);
        this.anzi = hsa2;
        this.anzh.ansa.myg();
    }

    public final hsa mhd() {
        assert (this.Initialized);
        if (this.anzi == null && this.anzh.mfz().aofs.oho().length > 0) {
            this.anzi = this.anzh.mfz().aofs.oho()[0];
        }
        return this.anzi;
    }

    public final hry mhe() {
        assert (this.Initialized);
        return this.anzj;
    }

    public final void mhf() {
        if (this.anzh.mfz().aofs.ohm()) {
            if (this.anzh.ansd.mfm()) {
                this.anzh.mfz().aofs.ohq();
                return;
            }
            if (this.anzh.ansa.mfm()) {
                this.anzh.ansa.mxx();
            }
            hsa[] hsaArray = this.anzh.mfz().aofs.oho();
            ArrayList arrayList = ner.rzj();
            for (hsa hsa2 : hsaArray) {
                if (!this.anzh.mfz().aofz.aaf(hsa2)) continue;
                arrayList.add(hsa2);
            }
            hsa[] hsaArray2 = new hsa[arrayList.size()];
            hsaArray2 = arrayList.toArray(hsaArray2);
            this.anzj = this.anzh.mfz().aofs.ohp();
            if (hsaArray2.length == 1 && this.anzh.mfz().aofz.aaf(hsaArray2[0])) {
                this.anzi = hsaArray2[0];
                if (!this.anzh.ansa.mfm()) {
                    this.anzh.ansa.mfo();
                }
            } else {
                this.anzi = hsaArray2[0];
                if (!this.anzh.ansa.mfm()) {
                    this.anzh.ansa.mfo();
                }
            }
        } else {
            this.anzh.ansa.mfp();
        }
    }

    private void bal(boolean bl) {
        this.anzh.mfz().aofs.ohr().aaa(bl, this.anzg);
    }
}

