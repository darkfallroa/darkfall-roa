// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jnm {
    private final SFGuiManagerDarkfall avat;
    private final njj avau;
    private final SFGUID avav;
    int[] avaw = new int[0];
    float[] avax = new float[0];
    final nfo avay = new nfo();
    rbz clec = null;
    long cvjv = 0L;
    private final ndf avaz = new jnn(this);

    public jnm(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, int n) {
        this.avat = sFGuiManagerDarkfall;
        this.avau = njj2;
        this.avav = net.dwn(n);
        this.ahp(true);
        this.oiy();
    }

    public void dispose() {
        this.ahp(false);
    }

    private void ahp(boolean bl) {
        this.avau.btpz.aab(bl, fla.class, this.avaz);
    }

    public void oiy() {
        fkz fkz2 = (fkz)this.avau.btqa.atl(34306);
        fkz2.aal(this.avat.bcan);
        fkz2.bfa(this.avav);
        this.avau.btqb.aah(fkz2);
    }

    public rbz wep() {
        return this.clec;
    }

    public int yll() {
        return this.clec == null ? 0 : (int)Math.max(0L, (System.nanoTime() - this.cvjv) / 1000000000L);
    }

    public int[] oiz() {
        return this.avaw;
    }

    public float[] oja() {
        return this.avax;
    }

    public nfo ojb() {
        return this.avay;
    }
}

