// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ktk
extends kay {
    private final let cwxm;
    private final String bacy;
    private final String bacz;
    final /* synthetic */ krv bada;

    ktk(krv krv2, String string, String string2, SFPoint sFPoint) {
        this.bada = krv2;
        super(krv2.azvv, null, sFPoint, new SFSize(260, 62));
        this.bacy = string;
        this.bacz = string2;
        this.aaa(krv2.azvv.awyn);
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        String string3 = "create".equals(string) ? nfb.bsnz.fjh() : nfb.bsoa.aad(new nly(string2)).fjh();
        SFComponentText sFComponentText = new SFComponentText(krv2.azvv, null, new SFPoint(5, 4), new SFSize(250, 16), krv2.azvv.awvu, string3);
        this.aal(sFComponentText);
        this.cwxm = new let(krv2.azvv, null, new SFPoint(5, 26), new SFSize(165, 26), krv2.azvv.axag, 40);
        this.aal(this.cwxm);
        kwa kwa2 = new kwa(krv2.azvv, null, 0, new SFPoint(173, 26), new SFSize(38, 26), krv2.azvv.awvu, "OK");
        kwa2.ppt().aaa(true, new ktl(this, krv2));
        this.aal(kwa2);
        kwa kwa3 = new kwa(krv2.azvv, null, 0, new SFPoint(214, 26), new SFSize(42, 26), krv2.azvv.awvu, nfb.bsny.fjh());
        kwa3.ppt().aaa(true, new ktm(this, krv2));
        this.aal(kwa3);
    }

    void pmv() {
        if (this.cwxm == null || this.cwxm.pvj() == null) {
            return;
        }
        String string = this.cwxm.pvj().mvl();
        if (string != null) {
            string = string.trim();
        }
        if (string == null || string.length() == 0) {
            return;
        }
        if (this.bada.azuh != null) {
            if ("create".equals(this.bacy)) {
                this.bada.azuh.bch(string);
            } else if ("rename".equals(this.bacy)) {
                this.bada.azuh.bcj(this.bacz);
                this.bada.azuh.bci(string);
            }
        }
        this.close();
    }

    void close() {
        this.bada.azwr = null;
        this.ous();
    }
}

