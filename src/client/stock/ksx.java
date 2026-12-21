// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ksx
extends kay {
    private final int baar;
    private final leg baas;
    private final leg baat;
    final /* synthetic */ krv baau;

    ksx(krv krv2, int n, cet cet2, SFPoint sFPoint) {
        this.baau = krv2;
        super(krv2.azvv, null, sFPoint, new SFSize(240, 170));
        this.baar = n;
        this.aaa(krv2.azvv.awyn);
        this.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        int n2 = 8;
        int n3 = 28;
        int n4 = 80;
        int n5 = 130;
        int n6 = n2 + n5 + 4;
        SFComponentText sFComponentText = new SFComponentText(krv2.azvv, null, new SFPoint(n2, n2), new SFSize(240 - n2 * 2, 18), krv2.azvv.awvu, nfb.bson.fjh());
        this.aal(sFComponentText);
        int n7 = n2 + 18 + 8;
        SFComponentText sFComponentText2 = new SFComponentText(krv2.azvv, null, new SFPoint(n2, n7 + 5), new SFSize(n5, 18), krv2.azvv.awvu, nfb.bsoo.fjh());
        this.aal(sFComponentText2);
        this.baas = new leg(krv2.azvv, null, new SFPoint(n6, n7), new SFSize(n4, n3), krv2.azvv.axbz, 0.0, 100.0, (int)cet2.fti(), 0, 5.0);
        this.aal(this.baas);
        int n8 = n7 + n3 + 6;
        SFComponentText sFComponentText3 = new SFComponentText(krv2.azvv, null, new SFPoint(n2, n8 + 5), new SFSize(n5, 18), krv2.azvv.awvu, nfb.bsop.fjh());
        this.aal(sFComponentText3);
        this.baat = new leg(krv2.azvv, null, new SFPoint(n6, n8), new SFSize(n4, n3), krv2.azvv.axbz, 0.0, 100.0, (int)cet2.ftj(), 0, 5.0);
        this.aal(this.baat);
        int n9 = n8 + n3 + 8;
        SFComponentText sFComponentText4 = new SFComponentText(krv2.azvv, null, new SFPoint(n2, n9), new SFSize(240 - n2 * 2, 18), krv2.azvv.awvu, nfb.bsol.fjh());
        this.aal(sFComponentText4);
        int n10 = 170 - n3 - n2;
        int n11 = 240 - n2 - 140 - 6;
        int n12 = 240 - n2 - 70;
        kwa kwa2 = new kwa(krv2.azvv, null, 0, new SFPoint(n11, n10), new SFSize(70, n3), krv2.azvv.awvu, "OK");
        kwa2.ppt().aaa(true, new ksy(this, krv2));
        this.aal(kwa2);
        kwa kwa3 = new kwa(krv2.azvv, null, 0, new SFPoint(n12, n10), new SFSize(70, n3), krv2.azvv.awvu, nfb.bsny.fjh());
        kwa3.ppt().aaa(true, new ksz(this, krv2));
        this.aal(kwa3);
    }

    void pmr() {
        if (this.baau.azuh != null) {
            float f = (float)this.baas.pvh().oub();
            float f2 = (float)this.baat.pvh().oub();
            this.baau.azuh.aad(this.baar, f, f2);
        }
        this.close();
    }

    void close() {
        this.baau.azwt = null;
        this.baau.pmq();
        this.ous();
    }
}

