// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ias
extends laz {
    private final SFGuiDarkfall apjt;
    private final SFComponentText[] apju = new SFComponentText[SFGamelogicInfo.btdi.size()];
    private final kvo[] apjv = new kvo[SFGamelogicInfo.btdi.size()];
    private boolean apjw = false;
    public SFColorRGBA apjx = null;
    public final nfo apjy = new nfo();
    private final ndk apjz = new iat(this);
    private final jzt apka = new iau(this);

    private SFRectangle cyf(int n) {
        int n2 = this.ovt() - 4;
        int n3 = this.ovu() - 6;
        int n4 = 2;
        int n5 = 2;
        int n6 = (n2 + 2) / 8;
        int n7 = n6 - 2;
        int n8 = (n3 + 4) / 2;
        int n9 = n8 - 2;
        int n10 = n5 + n8 * (n / 8);
        int n11 = n4 + n6 * (n % 8);
        return new SFRectangle(n11, n10, n7, n9);
    }

    public ias(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.awut);
        this.apjt = sFGuiDarkfall;
        boolean bl = false;
        boolean bl2 = false;
        for (int i = 0; i < SFGamelogicInfo.btdi.size(); ++i) {
            hyi hyi2 = (hyi)SFGamelogicInfo.btdi.get(i);
            this.apju[i] = new SFComponentText(sFGuiDarkfall, "Color " + i + " '" + hyi2.apcl + "' text", this.cyg(i), hpj.amqu, (double)hyi2.apcm.g >= 0.71 ? sFGuiDarkfall.annt : sFGuiDarkfall.annw, "" + hyi2.apcn);
            this.apjv[i] = new kvo((kbr)sFGuiDarkfall, "Color " + i + " '" + hyi2.apcl + "' sprite", this.cyh(i), hpj.amqs.btxx, hpj.amqs);
            this.apjv[i].abw(hyi2.apcm);
            this.aal(this.apjv[i]);
            this.aal(this.apju[i]);
        }
    }

    private void muq() {
        for (int i = 0; i < 16; ++i) {
            SFRectangle sFRectangle = this.cyf(i);
            this.apju[i].aai(sFRectangle);
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        this.muq();
    }

    @Override
    public void lzy() {
        this.axfv.aaa(this.owp(), this.apka);
        super.lzy();
        if (!this.owp()) {
            this.abb(null);
        }
    }

    private void mur() {
    }

    @Override
    public void lyq() {
        SFComponentText sFComponentText = (SFComponentText)this.aaa(this.ovk(), SFComponentText.class);
        if (sFComponentText != null) {
            this.aad(sFComponentText.pqo().charAt(0));
            return;
        }
        super.lyq();
    }

    protected void abb(SFColorRGBA sFColorRGBA) {
        if (this.apjw) {
            return;
        }
        this.apjw = true;
        this.apjx = sFColorRGBA;
        this.apjt.bcbv.bcal.rym().aaa(true, this.apjz);
    }

    protected void mus() {
        this.apjt.bcbv.bcal.rym().aaa(false, this.apjz);
        this.apjy.say();
        this.apjt.anrv.mfp();
    }

    protected SFPoint cyg(int n) {
        int n2 = n % 4;
        int n3 = n / 4;
        SFPoint sFPoint = new SFPoint(n2 * hpj.amqu.W, n3 * hpj.amqu.H);
        return sFPoint;
    }

    protected SFPoint cyh(int n) {
        int n2 = n % 4;
        int n3 = n / 4;
        SFPoint sFPoint = new SFPoint(n2 * hpj.amqu.W + (hpj.amqu.W - hpj.amqs.btxx.W) / 2, n3 * hpj.amqu.H + (hpj.amqu.H - hpj.amqs.btxx.H) / 2);
        return sFPoint;
    }

    protected void aad(char c) {
        c = Character.toLowerCase(c);
        for (int i = 0; i < SFGamelogicInfo.btdi.size(); ++i) {
            if (c != ((hyi)SFGamelogicInfo.btdi.get((int)i)).apcn.charValue()) continue;
            this.abb(((hyi)SFGamelogicInfo.btdi.get((int)i)).apcm);
            return;
        }
    }
}

