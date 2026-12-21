// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.skins.SFSkinCatalogEntry;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFIObserverForItemsMarket;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jeu
extends jgg
implements jzv {
    private lev atod;
    private laz atoe;
    private List atof = ner.rzj();
    private List atog = ner.rzj();
    kxb atoh;
    private int atoi = 0;
    private int atoj = 0;
    private int atok = 33;
    private List atol = ner.rzj();
    public static Comparator atom = new jex();
    private final ndk aton = new jey(this);
    private final SFIObserverForItemsMarket atoo = new jez(this);

    public jeu(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        kay kay2 = new kay(sFGuiDarkfall, null, new SFPoint(0, 3), new SFSize(this.ovt(), 30));
        this.aal(kay2);
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(85, 0), new SFSize(250, 30), null);
        kay2.aal(jeo2);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, 7), new SFSize(65, 20), sFGuiDarkfall.awwp, nfb.brpb.fjh());
        kay2.aal(sFComponentText);
        this.atoh = new kxb(this.amkp, null, new SFPoint(5, 8), new SFSize(220, 28), sFGuiDarkfall.awze, 30, 220);
        jeo2.aal(this.atoh);
        this.atoh.barz.mvk().aaa(true, new jev(this));
        lft lft2 = new lft((kbr)this.amkp, null, new SFPoint(jeo2.ovn() + jeo2.ovt() + 5, 5), null, SFControlButton$Mode.Click, sFGuiDarkfall.awyr, sFGuiDarkfall.awtk.awpy);
        kay2.aal(lft2);
        lft2.pti().aaa(true, new jew(this));
        kvo kvo2 = new kvo((kbr)this.amkp, null, new SFPoint(0, 35), new SFSize(400, 4), new nkh(512, 4, "gui/divider_bright_h.dds", true, true));
        this.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        this.atod = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 40), new SFSize(this.ovt(), this.ovu() - 40), sFGuiDarkfall.axad);
        this.aal(this.atod);
        lbb lbb2 = new lbb(sFGuiDarkfall.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.atoe = new laz(sFGuiDarkfall, null, new SFPoint(2, 2), new SFSize(this.ovt() - 8, 300), lbb2);
        this.atod.pvk().ouf().aaa(this.atoe);
        this.atoe.bgl(true);
    }

    @Override
    public void cnd() {
        this.bdo(true);
        super.cnd();
        this.nug();
    }

    @Override
    public void cne() {
        this.bdo(false);
        super.cne();
    }

    protected void dbi(int n) {
        if (this.atod.own()) {
            int n2 = Math.abs(n) * this.amkp.pac() * (this.atok / 2);
            int n3 = n2 * n;
            this.atoe.ddv(this.atoe.ovo() + n3);
        }
    }

    private void aab(hry hry2, hry hry3) {
        jep jep2 = null;
        if (hry2 != null) {
            for (jfb jfb2 : this.atol) {
                if (!jfb2.atnp.mip().equalsIgnoreCase(hry2.mip())) continue;
                return;
            }
        }
        if (hry3 != null) {
            for (jfb jfb2 : this.atol) {
                if (!jfb2.atnp.mip().equalsIgnoreCase(hry3.mip())) continue;
                jep2 = jfb2.num();
                break;
            }
        }
        if (hry2 != null) {
            if (hry2.miv() != null) {
                var4_4 = new jep(this.nvk(), null, SFPoint.ZERO, new SFSize(300, 32), hry2, this);
                jfb2 = new jfb(this, jep2, (jep)var4_4, hry2);
                this.atol.add(jfb2);
                this.atof.add(jfb2.num());
                this.atoe.aal(jfb2.num());
                jfb2.num().bew(true);
            } else {
                var4_4 = new jer(this.nvk(), null, SFPoint.ZERO, new SFSize(300, 32), hry2);
                jfb2 = new jfb(this, jep2, (jer)var4_4, hry2);
                this.atol.add(jfb2);
                this.atog.add(jfb2.nun());
                this.atoe.aal(jfb2.nun());
                jfb2.nun().bew(true);
            }
        }
    }

    void nug() {
        Object object;
        Object object2;
        Object object3;
        if (!this.atol.isEmpty()) {
            object3 = this.atol.iterator();
            while (object3.hasNext()) {
                object2 = (jfb)object3.next();
                if (((jfb)object2).atow != null) {
                    ((jfb)object2).atow.ous();
                }
                if (((jfb)object2).atov == null) continue;
                ((jfb)object2).atov.ous();
            }
            this.atol.clear();
        }
        if (((TreeSet)(object3 = this.amkp.mfz().aoft.omn())).isEmpty()) {
            return;
        }
        object2 = SFGamelogicInfo.sby();
        Iterator iterator = ((TreeSet)object3).iterator();
        while (iterator.hasNext()) {
            Object object4 = (String)iterator.next();
            object = hry.cxk(SFGamelogicInfo.sby().arm((String)object4));
            if (((SFGuiItemClass)object).miv() == null) continue;
            this.aab((hry)object, null);
            List list = ((SFListItemTree)object2).aaa(((SFListItemTree)object2).brf((String)object4), true, true);
            Set set2 = this.nvk().mfz().aoft.omo();
            for (ngx ngx2 : list) {
                if (!((SFListItemTree)object2).adz(ngx2.getType(), SFResourceConstants.uky) && !((SFListItemTree)object2).adz(ngx2.getType(), SFResourceConstants.ueb) && ((TreeSet)object3).contains(ngx2.getName())) continue;
                boolean bl = ngx2.getName() != null && ngx2.getName().toLowerCase().startsWith("r_recipes tier ");
                for (String string : set2) {
                    if (!((SFListItemTree)object2).adz(ngx2.getType(), ((SFListItemTree)object2).arm(string))) continue;
                    bl = true;
                }
                if (bl) continue;
                hry hry2 = hry.cxk(((SFListItemTree)object2).arm(ngx2.getName())).mjo();
                this.aab(hry.cxk(ngx2.getType()), hry2);
            }
        }
        Collections.sort(this.atol, atom);
        this.atoi = 0;
        this.atoj = 0;
        for (Object object4 : this.atol) {
            if (((jfb)object4).nuk() != null || ((jfb)object4).nun() != null || !((TreeSet)object3).contains(((jfb)object4).num().atnp.mip())) continue;
            object = ((jfb)object4).num();
            ((SFComponent)object).ddv(this.atoi);
            ((SFComponent)object).bew(false);
            this.atoi += this.atok;
            this.atoe.ahm(this.atod.ovt() - 25, this.atoi);
        }
    }

    public void aaa(jep jep2, boolean bl) {
        TreeSet treeSet = this.nvk().mfz().aoft.omn();
        this.atoi = 0;
        this.atoj = 0;
        if (!this.atof.isEmpty()) {
            for (Object object : this.atof) {
                ((SFComponent)object).bew(true);
            }
        }
        if (!this.atog.isEmpty()) {
            for (Object object : this.atog) {
                ((SFComponent)object).bew(true);
            }
        }
        for (Object object : this.atol) {
            if (((jfb)object).num() != null && ((jfb)object).num().atnq.pjr()) {
                ((jfb)object).num().bdn(false);
            }
            if (((jfb)object).num() != jep2) continue;
            ((jfb)object).bdp(bl);
        }
        for (Object object : this.atol) {
            jep jep3 = ((jfb)object).num();
            if (((jfb)object).nuk() != null || !treeSet.contains(((jfb)object).atnp.mip()) || ((jfb)object).num() == null) continue;
            jep3.bew(false);
            this.atoj = 0;
            jep3.ahl(this.atoj, this.atoi);
            jep3.bew(false);
            this.atoi += this.atok;
            if (!((jfb)object).nuj()) continue;
            this.aaa(jep3);
        }
        this.atoe.ahm(this.atoe.ovt(), this.atoi);
    }

    private void aaa(jep jep2) {
        if (jep2 != null) {
            jgg jgg2;
            this.atoj += 20;
            for (jfb jfb2 : this.atol) {
                if (jfb2.nuk() != jep2 || jfb2.num() == null) continue;
                jgg2 = jfb2.num();
                jgg2.bew(false);
                jgg2.ahl(this.atoj, this.atoi);
                this.atoi += this.atok;
                jgg2.bew(false);
                if (!jfb2.nuj()) continue;
                this.aaa(jfb2.num());
                this.atoj -= 20;
            }
            for (jfb jfb2 : this.atol) {
                if (jfb2.nuk() != jep2 || jfb2.nun() == null) continue;
                jgg2 = jfb2.nun();
                jgg2.ahl(this.atoj, this.atoi);
                this.atoi += this.atok;
                jgg2.bew(false);
            }
        }
    }

    void nuh() {
        this.nvk().mfz().aoft.chj(this.atoh.barz.mvl());
        if (this.atoh.barz.mvl().length() > 0) {
            this.nui();
            return;
        }
        this.aaa((jep)null, false);
    }

    private void nui() {
        TreeSet treeSet = this.nvk().mfz().aoft.omn();
        this.atoi = 0;
        this.atoj = 0;
        if (!this.atof.isEmpty()) {
            for (jgg jgg2 : this.atof) {
                jgg2.bew(true);
            }
        }
        if (!this.atog.isEmpty()) {
            for (jgg jgg2 : this.atog) {
                jgg2.bew(true);
            }
        }
        for (jgg jgg2 : this.atof) {
            if (!treeSet.contains(((jep)jgg2).nue()) || !this.aac((jep)jgg2)) continue;
            jgg2.bew(false);
            ((jep)jgg2).bdn(true);
            this.atoj = 0;
            jgg2.ahl(this.atoj, this.atoi);
            this.atoi += this.atok;
            this.atoj += 20;
            this.aab((jep)jgg2);
        }
        this.atoe.ahm(this.atoe.ovt(), this.atoi);
    }

    private void aab(jep jep2) {
        for (jfb jfb2 : this.atol) {
            jgg jgg2;
            if (jfb2.num() != null) {
                if (jfb2.nuk() != jep2) continue;
                jgg2 = jfb2.num();
                if (this.aac(jfb2.num()) || this.bbq(jfb2.getName())) {
                    jgg2.ahl(this.atoj, this.atoi);
                    this.atoi += this.atok;
                    jgg2.bew(false);
                    ((jep)jgg2).bdn(true);
                    this.atoj += 20;
                    this.aab((jep)jgg2);
                } else {
                    this.atoj += 20;
                }
                this.atoj -= 20;
                continue;
            }
            if (jfb2.nuk() != jep2 || jfb2.nun() == null || !this.bbq(jfb2.getName())) continue;
            jgg2 = jfb2.nun();
            jgg2.ahl(this.atoj, this.atoi);
            this.atoi += this.atok;
            jgg2.bew(false);
        }
    }

    private boolean bbq(String string) {
        String string2 = this.atoh.barz.mvl().toLowerCase();
        if (string.toLowerCase().contains(string2) || string.equalsIgnoreCase(string2)) {
            return true;
        }
        return this.aes(string, string2);
    }

    private boolean aes(String string, String string2) {
        if (string2.isEmpty()) {
            return false;
        }
        if (jeu.acm(string, SFResourceConstants.ubz)) {
            for (SFSkinCatalogEntry sFSkinCatalogEntry : SFGamelogicInfo.weh().pst()) {
                if (sFSkinCatalogEntry == null || !jeu.aet(sFSkinCatalogEntry.getName(), string2)) continue;
                return true;
            }
            return false;
        }
        int n = 0;
        if (jeu.acm(string, SFResourceConstants.clkc)) {
            n = 1;
        } else if (jeu.acm(string, SFResourceConstants.clkd)) {
            n = 2;
        } else if (jeu.acm(string, SFResourceConstants.conj)) {
            n = 3;
        }
        if (n != 0) {
            for (rct rct2 : rcq.wft()) {
                if (rct2 == null || rct2.ccrg != n || !jeu.aet(new nmc(rct2.cljl).fjh(), string2)) continue;
                return true;
            }
        }
        return false;
    }

    private static boolean aet(String string, String string2) {
        if (string == null) {
            return false;
        }
        String string3 = string.toLowerCase();
        return string3.contains(string2) || string2.contains(string3);
    }

    private static boolean acm(String string, int n) {
        if (n <= 0) {
            return false;
        }
        String string2 = SFResourceConstants.brt(n);
        return string2 != null && string.equalsIgnoreCase(string2);
    }

    private boolean aac(jep jep2) {
        if (jep2 == null) {
            return false;
        }
        for (jfb jfb2 : this.atol) {
            if (jfb2.nuk() == null || !jfb2.nuk().equals(jep2)) continue;
            if (jfb2.num() != null) {
                if (this.bbq(jfb2.getName())) {
                    return true;
                }
                if (!this.aac(jfb2.num())) continue;
                return true;
            }
            if (jfb2.nun() == null || !jfb2.nuk().equals(jep2) || !this.bbq(jfb2.getName())) continue;
            return true;
        }
        return false;
    }

    public boolean aaa(ipi ipi2, boolean bl) {
        if (!bl) {
            this.atoh.barz.bao(ipi2.nga().miq().fjh());
            return false;
        }
        return true;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof ipi;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    private void bdo(boolean bl) {
        this.nvk().mfz().aoft.oly().aaa(bl, this.atoo);
        this.nvk().mfz().aoft.olu().aaa(bl, this.aton);
    }
}

