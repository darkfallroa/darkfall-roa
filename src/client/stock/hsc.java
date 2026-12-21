// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class hsc
extends hrv
implements Comparable {
    private static final nlg crki = new nmc("item_mount_skin_name_suffix");
    private static final nlg crkj = new nmc("item_mount_skin_name_suffix_untradable");
    private static final float aoem = 999.0f;
    protected nlg aoen;
    protected huf aoeo;
    protected SFGUID aoep;
    protected SFGUID aoeq;
    protected int gjm;
    protected float god;
    protected SFPaperdollConstants$LayerTypes hdo;
    protected int gpe = -1;
    protected boolean aoer;
    protected nlg aoes;
    protected nlg ahxs;
    protected nlg arz;
    protected SFEnchantmentConstants$EnchantmentSlotTypes hha;
    protected List onx = new ArrayList();
    protected List aoet = Collections.unmodifiableList(this.onx);
    private static final Comparator aoeu = new hsd();
    public static final Comparator aoev = new hse();

    public hsc(SFStore sFStore, SFGUID sFGUID, hry hry2) {
        super(sFStore, sFGUID, hry2);
    }

    public final hry mjw() {
        return (hry)this.aobs;
    }

    public final SFGUID mjx() {
        return this.aoep;
    }

    public final SFGUID mjy() {
        return this.aoeq;
    }

    public final int mjz() {
        return this.gjm;
    }

    public final float mka() {
        return this.god;
    }

    public final SFPaperdollConstants$LayerTypes mkb() {
        return this.hdo;
    }

    public final int mkc() {
        return this.gpe;
    }

    public final SFEnchantmentConstants$EnchantmentSlotTypes mkd() {
        return this.hha;
    }

    public final boolean mke() {
        return this.gpe >= 0;
    }

    public final boolean mkf() {
        return this.gpe >= 0;
    }

    @Override
    public final List fof() {
        return this.aoet;
    }

    public final boolean mkg() {
        return this.aoer;
    }

    @Override
    public final nlg mii() {
        return this.aoes;
    }

    @Override
    public nlg mij() {
        return this.ahxs;
    }

    @Override
    public nlg mik() {
        return this.arz;
    }

    public boolean mkh() {
        if (this.adb(1680) != null) {
            return true;
        }
        if (this.adb(1744) != null) {
            return true;
        }
        if (this.adb(6416) != null) {
            return true;
        }
        if (this.adb(1936) != null) {
            return true;
        }
        if (this.adb(2096) != null) {
            return true;
        }
        if (this.adb(2704) != null) {
            return true;
        }
        if (this.adb(3248) != null) {
            return true;
        }
        if (this.adb(3280) != null) {
            return true;
        }
        if (this.adb(4464) != null) {
            return true;
        }
        if (this.adb(3536) != null) {
            return true;
        }
        if (this.adb(3568) != null) {
            return true;
        }
        if (this.adb(4016) != null) {
            return true;
        }
        if (this.adb(4496) != null) {
            return true;
        }
        if (this.adb(4912) != null) {
            return true;
        }
        if (this.adb(5536) != null) {
            return true;
        }
        return this.adb(4208) != null;
    }

    public afs acz(int n) {
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afs)) {
            nhv.acz("SFGuiItemResource", "getBooleanAttribute() attribute is not of type boolean");
            return null;
        }
        return (afs)afm2;
    }

    public afu adb(int n) {
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afu)) {
            return null;
        }
        return (afu)afm2;
    }

    public SFRuneBookPositions cxp(int n) {
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof SFRuneBookPositions)) {
            return null;
        }
        return (SFRuneBookPositions)afm2;
    }

    public afx adi(int n) {
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof afx)) {
            return null;
        }
        return (afx)afm2;
    }

    public agi adl(int n) {
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof agi)) {
            return null;
        }
        return (agi)afm2;
    }

    public agj cxq(int n) {
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof agj)) {
            return null;
        }
        return (agj)afm2;
    }

    public boolean mki() {
        for (afm afm2 : this.onx) {
            if (afm2.getType() != 1440 && afm2.getType() != 1456 && afm2.getType() != 1568 && afm2.getType() != 1600 && afm2.getType() != 1584 && afm2.getType() != 1616 && afm2.getType() != 1482 && afm2.getType() != 1467 && afm2.getType() != 1450 && afm2.getType() != 1451 && afm2.getType() != 1483) continue;
            return true;
        }
        return false;
    }

    public aft cxr(int n) {
        assert (n == 1440 || n == 1456 || n == 1568 || n == 1600 || n == 1584 || n == 1616 || n == 1483 || n == 1468 || n == 1451 || n == 1467);
        afm afm2 = this.cxs(n);
        if (afm2 == null) {
            return null;
        }
        if (!(afm2 instanceof aft)) {
            return null;
        }
        return (aft)afm2;
    }

    public boolean fnz() {
        if (SFResourceConstants.buf(this.mjw().Type)) {
            return false;
        }
        if (this.mki()) {
            return false;
        }
        agi agi2 = (agi)this.cxs(1360);
        if (agi2 != null) {
            return false;
        }
        afu afu2 = (afu)this.cxs(1232);
        afu afu3 = (afu)this.cxs(1234);
        if (afu2 != null && afu3 != null && afu2.aom() < afu3.aom()) {
            aobp.brn("Durability of this item is reduced and cannot be stacked.");
            return false;
        }
        return this.mjw().mjc();
    }

    public afm cxs(int n) {
        assert (n > 0);
        if (this.onx == null) {
            return null;
        }
        for (afm afm2 : this.onx) {
            if (afm2.getType() != n) continue;
            return afm2;
        }
        return null;
    }

    public cfj mkj() {
        return (cfj)this.mif();
    }

    @Override
    protected void lxh() {
        super.lxh();
    }

    @Override
    protected nlg mil() {
        return this.aoen;
    }

    @Override
    protected huf mim() {
        return this.aoeo;
    }

    @Override
    protected void adj(List list) {
        afu afu2;
        dex dex2;
        nlg nlg2;
        int n = this.mkj().getResourceType();
        if (this.gjm != 1) {
            list.add(new hub(nfb.bqea, new nlx(this.gjm)));
        }
        list.add(new hub(nfb.bqec, new nmf(this.god)));
        afu afu3 = (afu)this.cxs(1232);
        afm afm2 = (afu)this.cxs(1234);
        if (afu3 != null && afm2 != null && ((afu)afm2).aom() != 999.0f) {
            nlg2 = nfb.bqej.aad(new nme(afu3.aom()), new nme(((afu)afm2).aom()));
            list.add(new hub(nfb.bqei, nlg2));
        }
        if ((afu3 = (afu)this.cxs(1088)) != null) {
            list.add(new hub(nfb.bqek, new nme(afu3.aom())));
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ukq) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ukr)) {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7 = SFResourceConstants.adw(this.aobs.Type, 9856);
            if (f7 != 0.0f) {
                list.add(new hub(nfb.bqfl, new nlm(f7)));
            }
            if ((f6 = SFResourceConstants.adw(this.aobs.Type, 416)) != 0.0f) {
                list.add(new hub(nfb.bqfs, new nlp(f6)));
            }
            if ((f5 = SFResourceConstants.adw(this.aobs.Type, 464)) != 0.0f) {
                list.add(new hub(nfb.bqft, new nlp(f5)));
            }
            if ((f4 = SFResourceConstants.adw(this.aobs.Type, 448)) != 0.0f) {
                list.add(new hub(nfb.bqfu, new nlp(f4)));
            }
            if ((f3 = SFResourceConstants.adw(this.aobs.Type, 176)) > 0.0f) {
                if (f3 <= 5.0f) {
                    list.add(new hub(nfb.bqfm, null));
                } else {
                    list.add(new hub(nfb.bqfn, null));
                }
            }
            if ((f2 = SFResourceConstants.adw(this.aobs.Type, 2704)) > 0.0f) {
                if (f2 <= 1.0f) {
                    list.add(new hub(nfb.bqfo, null));
                } else {
                    list.add(new hub(nfb.bqfp, null));
                }
            }
            if ((f = SFResourceConstants.adw(this.aobs.Type, 4912)) > 0.0f) {
                if (f <= 1.0f) {
                    list.add(new hub(nfb.bqfq, null));
                } else {
                    list.add(new hub(nfb.bqfr, null));
                }
            }
        }
        if (this.mkj() != null && n > 0 && (dex2 = (dex)SFGamelogicInfo.scr().get(SFGamelogicInfo.sby().dww(this.mkj().getResourceType()))) != null) {
            list.add(new hub(nfb.bqen, new nme(dex2.vkr)));
        }
        if ((afu2 = this.adb(640)) != null) {
            list.add(new hub(nfb.bqem, new nme(afu2.aom())));
        }
        if ((afu2 = this.adb(624)) != null) {
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugn)) {
                list.add(new hub(nfb.bqep, new nly(String.format("%1.2f", Float.valueOf(afu2.aom())))));
            } else {
                list.add(new hub(nfb.bqeo, new nly(String.format("%1.2f", Float.valueOf(afu2.aom())))));
            }
        }
        if ((afu2 = this.adb(656)) != null) {
            list.add(new hub(nfb.bqeq, new nly("+" + String.format("%1.1f", Float.valueOf(afu2.aom() * 10.0f)) + " Damage")));
        }
        if ((afu2 = this.adb(768)) != null && afu2.aom() > 0.0f) {
            list.add(new hub(new nly(afu2.anh()), new nme(afu2.aom())));
        }
        if ((afm2 = this.adl(1360)) != null) {
            nlg2 = new nly(((agi)afm2).aqc());
            list.add(new hub(nfb.bqeb, nlg2));
        }
        if ((afm2 = this.adb(1552)) != null) {
            float f = ((afu)afm2).aom();
            list.add(new hub(nfb.bqef, new nlv(f)));
        }
        if (this.mjw().aab(hry.aock)) {
            afm2 = this.adl(9632);
            String string = afm2 == null ? "" : ((agi)afm2).aqc();
            list.add(new hub(nfb.bqeg, new nly(string)));
            afx afx2 = this.adi(1248);
            int n2 = afx2 == null ? 0 : afx2.aop();
            list.add(new hub(nfb.bqfj, new nls(n2)));
        }
    }

    public void aaa(cfj cfj2) {
        float f;
        int n;
        nlg nlg2;
        assert (SFResourceConstants.buf(cfj2.getResourceType()));
        float f2 = cfj2.cbu();
        if (!nfu.abs(this.gpi, f2)) {
            this.gpi = f2;
        }
        if ((nlg2 = cfj2.fsl()) == null) {
            nlg2 = nly.bube;
        }
        if (!nle.aaj(nlg2, this.aoen)) {
            this.aoen = nlg2;
        }
        if ((n = cfj2.byd()) != this.gjm) {
            this.gjm = n;
        }
        if ((f = cfj2.fsm()) != this.god) {
            this.god = f;
        }
    }

    @Override
    protected boolean aab(cfh cfh2) {
        afx afx2;
        agi agi2;
        int n;
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes;
        int n2;
        float f;
        Object object;
        int n3;
        Object object2;
        Object object3;
        Object object4;
        boolean bl = super.aab(cfh2);
        cfj cfj2 = (cfj)cfh2;
        nlg nlg2 = cfh2.fsl();
        if (nlg2 == null) {
            nlg2 = nly.bube;
        }
        int n4 = cfj2.getResourceType();
        boolean bl2 = SFResourceConstants.ero(n4);
        boolean bl3 = SFResourceConstants.esv(n4);
        boolean bl4 = SFResourceConstants.esw(n4);
        boolean bl5 = SFResourceConstants.fdn(n4);
        if (bl2 || bl3 || bl4 || bl5) {
            object4 = null;
            object3 = cfj2.bpj();
            if (object3 != null) {
                object2 = object3;
                n3 = ((afm[])object2).length;
                for (int i = 0; i < n3; ++i) {
                    object = object2[i];
                    if (!(object instanceof agi) || object.getType() != 3079) continue;
                    object4 = ((agi)object).aqc();
                    break;
                }
            }
            if (object4 != null && !((String)object4).isEmpty()) {
                nlg nlg3;
                boolean bl6 = SFResourceConstants.erl(n4);
                nlg nlg4 = nlg3 = bl6 ? nfb.cxjc : nfb.clcl;
                nlg2 = bl2 ? new nlt(new nmc((String)object4), nly.bubf, nlg3) : new qxx((String)object4, bl5 ? (bl6 ? crkj : crki) : (bl4 ? (bl6 ? nfb.cxjd : nfb.clcm) : nlg3), nlg2);
            }
        }
        if (!nle.aaj(nlg2, this.aoen)) {
            this.aoen = nlg2;
            bl = true;
        }
        if (!nle.aaj(object4 = new huh(cfj2.cbi()), this.aoeo)) {
            this.aoeo = object4;
            bl = true;
        }
        if (!nle.aaj(object3 = cfj2.cbp(), this.aoep)) {
            assert (object3 != null);
            this.aoep = object3;
            bl = true;
        }
        if (!nle.aaj(object2 = cfj2.fqq(), this.aoeq)) {
            assert (object2 != null);
            this.aoeq = object2;
            bl = true;
        }
        if ((n3 = cfj2.byd()) != this.gjm) {
            this.gjm = n3;
            bl = true;
        }
        if ((f = cfj2.fsm()) != this.god) {
            this.god = f;
            bl = true;
        }
        if (!nle.aaj(object = cfj2.fnn(), (Object)this.hdo)) {
            this.hdo = object;
            bl = true;
        }
        if ((n2 = cfj2.cbj()) != this.gpe) {
            this.gpe = n2;
            bl = true;
        }
        if ((sFEnchantmentConstants$EnchantmentSlotTypes = cfj2.fsp()) != this.hha) {
            this.hha = sFEnchantmentConstants$EnchantmentSlotTypes;
            bl = true;
        }
        afm[] afmArray = cfj2.bpj();
        Arrays.sort(afmArray, aoeu);
        int n5 = Math.min(afmArray.length, this.onx.size());
        for (n = 0; n < n5; ++n) {
            if (nle.aaj(this.onx.get(n), afmArray[n])) continue;
            this.onx.set(n, afmArray[n]);
            bl = true;
        }
        for (n = n5; n < this.onx.size(); ++n) {
            this.onx.remove(n);
            bl = true;
        }
        for (n = n5; n < afmArray.length; ++n) {
            this.onx.add(afmArray[n]);
            bl = true;
        }
        int n6 = n = !cfj2.cbl() ? 1 : 0;
        if (n != this.aoer) {
            this.aoer = n;
            bl = true;
        }
        String string = (agi2 = this.adl(10368)) == null ? null : agi2.aqc();
        if (this.aoes == null || !nle.aaj(this.aoes.fjh(), string)) {
            this.aoes = string == null ? null : new nly(string);
            bl = true;
        }
        if ((afx2 = this.adi(1264)) != null) {
            int n7;
            this.gpe = n7 = afx2.aop();
        }
        return bl;
    }

    @Override
    public String toString() {
        return null;
    }

    public int compareTo(Object object) {
        if (!(object instanceof hsc)) {
            return 1;
        }
        Integer n = ((hsc)object).mjw().Type;
        Integer n2 = this.mjw().Type;
        Integer n3 = SFGamelogicInfo.sby().dxi(n);
        Integer n4 = SFGamelogicInfo.sby().dxi(n2);
        int n5 = n4.compareTo(n3);
        if (n5 == 0 && (n5 = n2.compareTo(n)) == 0) {
            return this.gjm - ((hsc)object).gjm;
        }
        return n5;
    }
}

