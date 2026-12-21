// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;

public class hsf
extends hrv {
    private float aoex;
    private float AdvancementRate;
    private float vwp;
    private double aoey;
    private double aoez;
    private final huf aofa;

    public hsf(SFStore sFStore, SFGUID sFGUID, hsa hsa2) {
        super(sFStore, sFGUID, hsa2);
        this.aofa = new hui(hsa2.mip());
    }

    public final hsa mkk() {
        return (hsa)this.aobs;
    }

    public final dhf mkl() {
        if (this.mif() instanceof cfb) {
            return null;
        }
        return (dhf)this.mif();
    }

    public final float mkm() {
        return this.aoex;
    }

    public final float mkn() {
        return 20.0f * SFSkillConstants.akz(this.aoex);
    }

    public final float mko() {
        return this.aoex / 100.0f;
    }

    public final float mkp() {
        return this.aoex;
    }

    public final float mkq() {
        if (this.aoex == 100.0f) {
            return 100.0f;
        }
        String string = Float.toString(this.aoex);
        int n = string.indexOf(".");
        float f = Float.parseFloat(string.substring(n));
        return f;
    }

    public final float mkr() {
        return this.aoex;
    }

    public float getAdvancementRate() {
        return this.AdvancementRate;
    }

    public final ddz[] aae(deh deh2) {
        return dhc.aac(this.mkl(), deh2);
    }

    public final int[] aaf(deh deh2) {
        return dhc.aaa(this.mkl(), deh2);
    }

    public final int fld(int n) {
        return dhc.aaa(this.mkl(), n);
    }

    public final float aag(deh deh2) {
        return dhc.aab(this.mkl(), deh2);
    }

    public final double aah(deh deh2) {
        return dhc.aad(this.mkl(), deh2);
    }

    public final boolean aaa(hry hry2) {
        return nlf.aaj(this.mkl(), hry2.Type);
    }

    public final boolean aab(hry hry2) {
        return hry2 == null ? true : dhc.aab(this.mkl(), hry2.Type);
    }

    public final boolean aaa(nky nky2, hry hry2) {
        hry hry3 = (hry)nky2.abw(hry2);
        if (hry3 == null) {
            return nlf.aai(this.mkl(), hry2.Type);
        }
        while (hry3 != null) {
            if (this.aaa(nky2, hry3)) {
                return true;
            }
            hry3 = (hry)nky2.abx(hry3);
        }
        return false;
    }

    public final boolean aab(nky nky2, hry hry2) {
        hry hry3 = (hry)nky2.abw(hry2);
        if (hry3 == null) {
            return this.aaa(hry2);
        }
        while (hry3 != null) {
            if (this.aab(nky2, hry3)) {
                return true;
            }
            hry3 = (hry)nky2.abx(hry3);
        }
        return false;
    }

    public final double mks() {
        return this.aoey;
    }

    public final double mkt() {
        return this.aoez;
    }

    public final void aah(double d, double d2) {
        if (d == this.aoey && d2 == this.aoez) {
            return;
        }
        this.aoey = d;
        this.aoez = d2;
        this.mhu();
    }

    @Override
    protected void lxh() {
        super.lxh();
    }

    @Override
    public List fof() {
        return Collections.emptyList();
    }

    @Override
    public final nlg mii() {
        return null;
    }

    @Override
    public nlg mij() {
        return null;
    }

    @Override
    public nlg mik() {
        return null;
    }

    @Override
    protected nlg mil() {
        return this.mkk().miq();
    }

    @Override
    protected huf mim() {
        return this.aofa;
    }

    @Override
    protected void adj(List list) {
        list.add(new hub(nfb.bqee, new nme(this.aoex)));
        list.add(new hub(nfb.bqum, new nme(this.AdvancementRate)));
        list.add(new hub(nfb.bqun, new nme(this.vwp)));
    }

    @Override
    protected boolean aab(cfh cfh2) {
        float f;
        float f2;
        boolean bl = super.aab(cfh2);
        cfk cfk2 = (cfk)cfh2;
        float f3 = cfk2.cce();
        if (f3 != this.aoex) {
            this.aoex = f3;
            bl = true;
        }
        if ((f2 = cfk2.getAdvancementRate()) != this.AdvancementRate) {
            this.AdvancementRate = f2;
            bl = true;
        }
        if ((f = cfk2.ftn()) != this.vwp) {
            this.vwp = f;
            bl = true;
        }
        return bl;
    }

    @Override
    public String toString() {
        return null;
    }
}

