// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hrh {
    private final ndf aoaa = new hri(this);
    private final ndf aoab = new hrj(this);
    private final ndf aoac = new hrk(this);
    private final ndf aoad = new hrl(this);
    public static final hhq aoae = hhq.akxy;
    public final SFGuiDarkfall aoaf;
    private boolean Initialized;
    private final ndk aoag = new hrm(this);

    public hrh(SFGuiDarkfall sFGuiDarkfall) {
        this.aoaf = sFGuiDarkfall;
        this.Initialized = true;
        this.bal(true);
    }

    public final void mhk() {
        this.bal(false);
        this.Initialized = false;
    }

    void mhl() {
        if (!this.aoaf.mfz().aoft.omm()) {
            this.aoaf.antn.nvs();
        } else {
            this.aoaf.antn.mfn();
        }
    }

    void aaa(gap gap2) {
        if (gap2.airc) {
            this.aab(gap2);
            return;
        }
        if (gap2.airh != null) {
            List<azu> list = Arrays.asList(gap2.airh);
            if (!gap2.airc) {
                switch (gap2.hqo()) {
                    case 1: {
                        this.aoaf.antn.aad(gap2);
                        break;
                    }
                    case 2: 
                    case 5: 
                    case 6: {
                        this.aoaf.antn.atts.atmv.aaa(list, 1, gap2.airg);
                        break;
                    }
                    case 4: {
                        this.aoaf.antn.atts.atmz.aaa(gap2.airh, gap2.airg);
                        break;
                    }
                    default: {
                        this.aoaf.antn.atts.atmv.aaa(list, 1, gap2.airg);
                        break;
                    }
                }
            }
        } else {
            int n = gap2.hqo();
            if (!gap2.airc && n != 1 && n != 4) {
                this.aoaf.antn.atts.atmv.bdr(gap2.airg);
            }
        }
    }

    void aaa(gar gar2) {
        if (gar2.airj == null || gar2.aghq == null || gar2.airj.length != gar2.aghq.length) {
            aoae.bro("titles or types are either missing or don't match");
            return;
        }
        this.aoaf.mfz().aoft.aac(gar2);
    }

    private void aab(gap gap2) {
        if (gap2.airh == null) {
            return;
        }
        for (azu azu2 : gap2.airh) {
            this.aoaf.mfz().aoft.aaa(azu2, gap2.airg);
        }
        this.aoaf.mfz().aoft.omf();
    }

    void aaa(gaq gaq2) {
        if (gaq2.airi == null) {
            return;
        }
        for (azv azv2 : gaq2.airi) {
            this.aoaf.mfz().aoft.aaa(azv2);
        }
        this.aoaf.mfz().aoft.omg();
    }

    private void bal(boolean bl) {
        this.aoaf.mfz().aoft.olx().aaa(bl, this.aoag);
        this.aoaf.mfz().bcar.btpz.aab(bl, gap.class, this.aoaa);
        this.aoaf.mfz().bcar.btpz.aab(bl, gar.class, this.aoab);
        this.aoaf.mfz().bcar.btpz.aab(bl, gaq.class, this.aoac);
        this.aoaf.mfz().bcar.btpz.aab(bl, gaj.class, this.aoad);
    }
}

