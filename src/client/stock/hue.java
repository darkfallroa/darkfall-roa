// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class hue {
    private final nfo aood = new nfo();
    public static final nkh ckps = new nkh(16, 16, "gui/targeticons/axe.dds");
    public static final int ckpt = 16;
    public static final SFColorRGBA ckpu = new SFColorRGBA(new Color(255, 140, 40));
    public final nlg aooe;
    private SFGUID lkt;
    private nlg aoof;
    private nlg aoog;
    private nkh ozw;
    private SFColorRGBA aooh;
    private int dak;
    private float jhb;
    private float aooi;
    private float jia;
    private float chal;
    private float jhk;
    private float cham;
    private boolean ckpv;
    private int cnre;
    private int cnrg;

    public hue(nlg nlg2) {
        this.aooe = nlg2;
    }

    public final ndi mnz() {
        return this.aood;
    }

    public final SFGUID moa() {
        return this.lkt;
    }

    public final nlg mob() {
        return this.aoof == null ? nly.bube : this.aoof;
    }

    public final nlg moc() {
        return this.aoog == null ? nly.bube : this.aoog;
    }

    public final nkh mod() {
        return this.ozw == null ? nkh.btxu : this.ozw;
    }

    public final SFColorRGBA moe() {
        return this.aooh == null ? SFColorRGBA.COLORSHIFT_NEUTRAL : this.aooh;
    }

    public final int mof() {
        return this.dak;
    }

    public final float mog() {
        return this.jhb;
    }

    public final float moh() {
        return this.aooi;
    }

    public final float vfv() {
        return this.jia;
    }

    public final float vfw() {
        return this.chal;
    }

    public final float vfx() {
        return this.jhk;
    }

    public final float vfy() {
        return this.cham;
    }

    public final boolean wbc() {
        return this.ckpv;
    }

    public final void aaa(SFGUID sFGUID, nlg nlg2, nlg nlg3, nlg nlg4, nkh nkh2, SFColorRGBA sFColorRGBA, int n, float f, float f2, float f3, float f4, float f5, float f6) {
        assert (this.aooe.aal(nlg2));
        boolean bl = false;
        if (!nle.aaj(this.lkt, sFGUID)) {
            this.lkt = sFGUID;
            bl = true;
        }
        if (!nle.aaj(nlg3, this.aoof)) {
            this.aoof = nlg3;
            bl = true;
        }
        if (!nle.aaj(nlg4, this.aoog)) {
            this.aoog = nlg4;
            bl = true;
        }
        if (!nkh.aaa(nkh2, this.ozw)) {
            this.ozw = nkh2;
            bl = true;
        }
        if (!SFColorRGBA.equals(this.aooh, sFColorRGBA)) {
            this.aooh = sFColorRGBA;
            bl = true;
        }
        if (this.dak != n) {
            this.dak = n;
            bl = true;
        }
        if (this.jhb != f) {
            this.jhb = f;
            bl = true;
        }
        if (this.aooi != f2) {
            this.aooi = f2;
            bl = true;
        }
        if (this.jia != f3) {
            this.jia = f3;
            bl = true;
        }
        if (this.chal != f4) {
            this.chal = f4;
            bl = true;
        }
        if (this.jhk != f5) {
            this.jhk = f5;
            bl = true;
        }
        if (this.cham != f6) {
            this.cham = f6;
            bl = true;
        }
        if (bl) {
            this.aood.say();
        }
    }

    public final int xwk() {
        return this.cnre;
    }

    public final int xwl() {
        return this.cnrg;
    }

    public final boolean flw(int n) {
        if (this.cnrg == n) {
            return false;
        }
        this.cnrg = n;
        this.aood.say();
        return true;
    }

    public final boolean flx(int n) {
        if (this.cnre == n) {
            return false;
        }
        this.cnre = n;
        this.aood.say();
        return true;
    }

    public final void buw(boolean bl) {
        if (this.ckpv == bl) {
            return;
        }
        this.ckpv = bl;
        this.aood.say();
    }

    public boolean aab(hue hue2) {
        return this.lkt.equals(hue2.lkt);
    }

    public boolean equals(Object object) {
        if (object instanceof hue) {
            return this.aab((hue)object);
        }
        assert (false) : object;
        return false;
    }

    public int hashCode() {
        return this.lkt.hashCode();
    }
}

