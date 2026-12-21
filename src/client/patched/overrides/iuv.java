// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iuv
extends kay {
    private static final double cikc = 0.5;
    private double ceef = -1.7976931348623157E308;
    private final ndk ases = new iuw(this);
    boolean Initialized;
    private int aset;
    private int cukz = 100;
    private final boolean cula;
    private boolean ctbx;
    private boolean ccyf;
    private kvo aseu;
    private final nkh asev = new nkh(64, 64, "gui/effects/ef_hit_protection_on.dds", true, true);
    private final nkh asew = new nkh(64, 64, "gui/effects/ef_hit_protection_off.dds", true, true);
    private nkh asex;

    public final void bzr(boolean bl) {
        this.ctbx = bl;
    }

    public boolean agi(int n, int n2) {
        if (this.cula && !this.nnc().cgyh.crpi) {
            return false;
        }
        return !this.ctbx && super.agi(n, n2);
    }

    public iuv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, boolean bl) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, sFGuiDarkfall.annr.amrl);
        this.cula = bl;
        if (this.cula) {
            this.ccyf = true;
            this.bew(true);
        }
        this.axfv.axkj.rym().aaa(true, (ndm)new iux(this));
    }

    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
        this.cukz = this.vzl();
        this.aset = iuv.aad(this.nnc(), this.ovt(), this.cukz);
        this.imx();
    }

    public void cne() {
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    void imx() {
        int n;
        sft[] sftArray;
        assert (this.Initialized);
        bab[] babArray = this.nnd().aofz.oci();
        double d = this.axfv.axkj.ryj();
        for (int i = 0; i < babArray.length; ++i) {
            ipe bab22;
            sftArray = babArray[i];
            if (sftArray.cjl() < d || sftArray.cji() > d) continue;
            if (!sftArray.cjm().btxx.aaw(SFDarkfallConfig.bpym)) {
                // empty if block
            }
            if (bsb.ayb((int)sftArray.cff()) || !this.fou(sftArray.cff())) continue;
            boolean bl = false;
            int n2 = 0;
            n = 0;
            if (sftArray.cjj() < 0.0) {
                n = 1;
            }
            for (ipe bab22 : nle.aaa((Collection)this.oxp(), ipe.class)) {
                if (bab22.yec()) continue;
                if (bab22.arjo.equals((Object)sftArray)) {
                    bl = true;
                    break;
                }
                if (bab22.arjo.cff() == sftArray.cff()) {
                    boolean bl2 = false;
                    if (bab22.arjo.cjj() < 0.0) {
                        bl2 = true;
                    }
                    if (n != 0) {
                        if (bl2) {
                            bl = true;
                            break;
                        }
                    } else if (!bl2) {
                        if (sftArray.cjl() > bab22.arjo.cjl()) {
                            bab22.aag((bab)sftArray);
                        }
                        bl = true;
                        break;
                    }
                }
                ++n2;
            }
            if (bl) continue;
            if (sftArray.cjn().equals("Nourishment") && this.nnd().mkz().anwh != null) {
                ActionObservers.EVENT.EAT_FOOD.triggerEvent();
            }
            int n3 = n2++;
            bab22 = new ipe(this.nnc(), null, this.agv(n3, n2), (bab)sftArray, this.cukz);
            this.aal((SFComponent)bab22);
        }
        ArrayList<ipe> arrayList = new ArrayList<ipe>();
        sftArray = this.cula ? new sft[]{} : this.nnd().aofz.yld();
        for (sft n5 : sftArray) {
            boolean bl = false;
            for (ipe ipe2 : nle.aaa((Collection)this.oxp(), ipe.class)) {
                if (!ipe2.yec() || !n5.cvhd.equals(ipe2.yed())) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            this.aal((SFComponent)new ipe(this.nnc(), null, this.agv(0, 1), n5, this.cukz));
        }
        for (ipe ipe3 : nle.aaa((Collection)this.oxp(), ipe.class)) {
            if (!ipe3.yec()) continue;
            n = 0;
            for (sft sft2 : sftArray) {
                if (!sft2.cvhd.equals(ipe3.yed())) continue;
                n = 1;
                break;
            }
            if (n != 0) continue;
            arrayList.add(ipe3);
        }
        for (ipe ipe4 : nle.aaa((Collection)this.oxp(), ipe.class)) {
            if (ipe4.yec()) continue;
            n = 0;
            for (int i = 0; i < babArray.length && this.fou(ipe4.arjo.cff()); ++i) {
                bab bab2 = babArray[i];
                if (!bab2.equals((Object)ipe4.arjo)) continue;
                n = 1;
                break;
            }
            if (n != 0) continue;
            arrayList.add(ipe4);
        }
        for (ipe ipe5 : arrayList) {
            ipe5.ous();
        }
        int n4 = 0;
        Collection collection = nle.aaa((Collection)this.oxp(), ipe.class);
        n = collection.size();
        int n2 = this.cula ? this.nnc().cgyh.crpm : this.nnc().cgyh.crpc;
        int n3 = n2 > 0 ? this.aset * iuv.aae(this.nnc(), this.ovu(), this.cukz) : Integer.MAX_VALUE;
        for (ipe ipe3 : collection) {
            ipe3.bew(n4 >= n3);
            SFPoint sFPoint = this.agv(n4++, n);
            ipe3.aaa(sFPoint, this.nnc().annr.amrh);
        }
    }

    public static boolean fot(int n) {
        return bsb.aya((int)n) || n == bsb.mqr || n == bsb.cnbq;
    }

    private boolean fou(int n) {
        boolean bl = this.nnc().cgyh.crpi;
        if (this.cula) {
            return bl && iuv.fot(n);
        }
        return !bl || !iuv.fot(n);
    }

    private int vzl() {
        return this.cula ? this.nnc().cgyh.crpo : this.nnc().cgyh.crph;
    }

    public final void yhp() {
        if (this.Initialized) {
            this.imx();
        }
    }

    public static SFSize fov(int n) {
        int n2 = Math.round((float)(SFDarkfallConfig.bpym.W * n) / 100.0f);
        return new SFSize(n2, n2);
    }

    public static int aad(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        int n3 = sFGuiDarkfall.annr.amrk.W;
        return Math.max(1, (n + n3) / (iuv.fov((int)n2).W + n3));
    }

    public static int aae(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        int n3 = sFGuiDarkfall.annr.amrk.H;
        return Math.max(1, (n + n3) / (iuv.fov((int)n2).H + n3));
    }

    public static int aaf(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        return n * (iuv.fov((int)n2).H + sFGuiDarkfall.annr.amrk.H);
    }

    public final void abm(SFSize sFSize) {
        int n = this.vzl();
        if (n != this.cukz && this.Initialized) {
            for (ipe ipe2 : new ArrayList(nle.aaa((Collection)this.oxp(), ipe.class))) {
                ipe2.ous();
            }
            this.cukz = n;
            this.aak(sFSize);
            this.aset = iuv.aad(this.nnc(), sFSize.W, this.cukz);
            this.imx();
            return;
        }
        if (sFSize.aaw(this.ovl()) && this.aset > 0) {
            return;
        }
        this.aak(sFSize);
        this.aset = iuv.aad(this.nnc(), sFSize.W, this.cukz);
        if (this.Initialized) {
            this.imx();
        }
    }

    private SFPoint agv(int n, int n2) {
        int n3 = n / this.aset;
        int n4 = n - n3 * this.aset;
        SFSize sFSize = iuv.fov(this.cukz);
        int n5 = n4 * (sFSize.W + this.nnc().annr.amrk.W);
        int n6 = n3 * (sFSize.H + this.nnc().annr.amrk.H);
        int n7 = n2 - n3 * this.aset;
        assert (n7 >= 1);
        if (n7 > this.aset) {
            n7 = this.aset;
        }
        int n8 = n7 * (sFSize.W + this.nnc().annr.amrk.W) - this.nnc().annr.amrk.W;
        return new SFPoint(n5 += (this.ovt() - n8) / 2, n6);
    }

    protected final SFGuiDarkfall nnc() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall nnd() {
        return this.nnc().mfz();
    }

    private void ahp(boolean bl) {
        this.nnc().mfz().aofz.oay().aaa(bl, (ndm)this.ases);
    }

    void bgf() {
        boolean bl;
        boolean bl2;
        boolean bl3 = this.nnc().anvb.mdy().sse();
        Collection collection = nle.aaa((Collection)this.oxp(), ipe.class);
        for (ipe ipe2 : collection) {
            ipe2.vlf();
            if (!bl3) continue;
            ipe2.bcj(this.nnc().anvb.mdz().sse());
        }
        double d = this.nnc().axkj.ryj();
        if (!this.cula && d - this.ceef >= 0.5) {
            this.ceef = d;
            this.nnd().aofz.ods();
        }
        boolean bl4 = bl2 = (bl = this.nnc().anvb.uvd().sse()) && !this.nnc().mgd() || this.cula && !this.nnc().cgyh.crpi;
        if (bl2 != this.ccyf) {
            this.ccyf = bl2;
            this.bew(bl2);
        }
    }
}

