// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class krm
extends kay {
    private final SFGuiDarkfall azug;
    final jos azuh;
    private final lev azui;
    private final laz azuj;
    private final kay azuk;
    private final SFComponentText azul;
    private final kay azum;
    final kgb azun;
    private final lfp azuo;
    private final List azup = new ArrayList();
    String azuq = "";
    private final ndk azur = new krn(this);
    private static final int azus = 24;
    private static final int azut = 28;
    private static final int azuu = 2;
    private static final int azuv = 22;
    private static final int azuw = 4;
    private static final int azux = 28;
    private static final int azuy = 16;
    private static final int azuz = 24;
    private static final int azva = 4;
    private static final int azvb = 2;
    private static final int azvc = 50;
    private static final int[] azvd = new int[]{SFResourceConstants.ugv, SFResourceConstants.ugi, SFResourceConstants.ugd, SFResourceConstants.ugg, SFResourceConstants.ugf, SFResourceConstants.ugh, SFResourceConstants.ugm, SFResourceConstants.ugt, SFResourceConstants.ugu, SFResourceConstants.uge, SFResourceConstants.ugn, SFResourceConstants.ugj, SFResourceConstants.ujp, SFResourceConstants.ujb, SFResourceConstants.uka, SFResourceConstants.ulo, SFResourceConstants.ukc, SFResourceConstants.ula, SFResourceConstants.ulb, SFResourceConstants.urk, SFResourceConstants.uli, SFResourceConstants.ukf, SFResourceConstants.ukq, SFResourceConstants.ukr, SFResourceConstants.ukz, SFResourceConstants.utb, SFResourceConstants.vak, SFResourceConstants.ugy, SFResourceConstants.ulr, SFResourceConstants.umi, SFResourceConstants.ulc, SFResourceConstants.uro};
    private final List azve = new ArrayList();
    private final HashSet cwxl = new HashSet();

    public krm(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, jos jos2) {
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.azug = sFGuiDarkfall;
        this.azuh = jos2;
        this.azuk = new kay(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 24));
        this.azuk.aaa(sFGuiDarkfall.awyn);
        this.azuk.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aal(this.azuk);
        this.azul = new SFComponentText(sFGuiDarkfall, null, new SFPoint(5, 2), new SFSize(sFSize.W - 10, 20), sFGuiDarkfall.awvu, nfb.bsow.fjh());
        this.azuk.aal(this.azul);
        this.azum = new kay(sFGuiDarkfall, null, new SFPoint(0, 24), new SFSize(sFSize.W, 28));
        this.azum.aaa(sFGuiDarkfall.awyn);
        this.azum.abo(SFColorFactory$Color.OFF_BLACK.getColor());
        this.aal(this.azum);
        int n = Math.max(20, sFSize.W - 4 - 4 - 22);
        this.azun = new kgb(sFGuiDarkfall, null, new SFPoint(2, 2), new SFSize(n, 24));
        this.azun.aaj(nfb.brpo);
        this.azum.aal(this.azun);
        this.azuo = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(2 + n + 4, 2), new SFSize(22, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "X");
        this.azum.aal(this.azuo);
        this.azun.pen().aaa(true, new kro(this));
        this.azuo.pti().aaa(true, new krp(this));
        int n2 = 52;
        this.azui = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, n2), new SFSize(sFSize.W, sFSize.H - n2), sFGuiDarkfall.axad);
        this.aal(this.azui);
        this.azuj = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W - 24, sFSize.H - n2 - 8), sFGuiDarkfall.axac);
        this.azui.pvk().ouf().aaa(this.azuj);
    }

    @Override
    public void cnd() {
        super.cnd();
        if (this.azug.mfz() != null && this.azug.mfz().aoft != null) {
            this.azug.mfz().aoft.olu().aaa(true, this.azur);
            if (this.azug.mfz().aoft.omn().isEmpty()) {
                this.azug.mfz().aoft.ome();
            }
        }
        this.pmd();
    }

    @Override
    public void cne() {
        if (this.azug.mfz() != null && this.azug.mfz().aoft != null) {
            this.azug.mfz().aoft.olu().aaa(false, this.azur);
        }
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = this.ovt();
        int n2 = this.ovu();
        this.azuk.ahm(n, 24);
        this.azul.ahm(n - 10, 20);
        this.azum.ahm(n, 28);
        int n3 = Math.max(20, n - 4 - 4 - 22);
        this.azun.ahm(n3, 24);
        this.azuo.ahl(2 + n3 + 4, 2);
        int n4 = 52;
        this.azui.ahl(0, n4);
        this.azui.ahm(n, n2 - n4);
        this.pmd();
    }

    @Override
    public boolean cww(int n) {
        this.azui.ddz(n);
        return true;
    }

    String aaa(ngx ngx2) {
        String string;
        nlg nlg2 = ngx2.getNameUtterance();
        if (nlg2 != null && (string = nlg2.fjh()) != null && string.length() > 0) {
            return string;
        }
        return SFResourceConstants.aam(ngx2.getType(), ngx2.getName());
    }

    public void pmd() {
        int n;
        int n2;
        Object object2;
        Object object322;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return;
        }
        for (Object object322 : this.azup) {
            ((SFComponent)object322).ous();
        }
        this.azup.clear();
        int n22 = this.azui.ovl().W - 24;
        object322 = new ArrayList();
        ArrayList<ngx> arrayList = new ArrayList<ngx>();
        if (this.azug.mfz() != null && this.azug.mfz().aoft != null && (object2 = (Object)this.azug.mfz().aoft.omn()) != null && !((TreeSet)object2).isEmpty()) {
            Iterator object4 = ((TreeSet)object2).iterator();
            while (object4.hasNext()) {
                String string = (String)object4.next();
                ngx ngx2 = sFListItemTree.brf(string);
                if (ngx2 == null || sFListItemTree.aae(ngx2)) continue;
                arrayList.add(ngx2);
            }
        }
        if (arrayList.isEmpty()) {
            for (int n3 : azvd) {
                ngx ngx3;
                if (n3 == false || (ngx3 = sFListItemTree.dxj(n3)) == null) continue;
                arrayList.add(ngx3);
            }
        }
        Collections.sort(arrayList, new krq(this));
        this.cwxl.clear();
        for (ngx ngx4 : arrayList) {
            this.cwxl.add(ngx4.getType());
        }
        object2 = null;
        if (this.azug.mfz() != null && this.azug.mfz().aoft != null) {
            Set set2 = this.azug.mfz().aoft.omo();
            Set set3 = this.azug.mfz().aoft.omp();
            if (!set2.isEmpty() || !set3.isEmpty()) {
                object2 = new HashSet(set2);
                object2.addAll(set3);
            }
        }
        boolean bl = false;
        if (!this.azuq.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (ngx ngx3 : arrayList) {
                if (!this.aaa(sFListItemTree, ngx3, (Set)object2)) continue;
                this.aaa(sFListItemTree, ngx3, (Set)object2, linkedHashSet, false);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashSet);
            Collections.sort(arrayList2, new krr(this));
            int n4 = Math.min(arrayList2.size(), 50);
            for (var10_29 = 0; var10_29 < n4; ++var10_29) {
                ngx ngx5 = (ngx)arrayList2.get(var10_29);
                object322.add(new kru(ngx5.getType(), this.aaa(ngx5), 0, false, false, true));
            }
            if (arrayList2.size() > n4) {
                n2 = arrayList2.size() - n4;
            }
        } else {
            for (ngx ngx6 : arrayList) {
                int n5 = ngx6.getType();
                var10_29 = sFListItemTree.aae(ngx6);
                boolean bl2 = this.azve.contains(n5);
                String string = this.aaa(ngx6);
                if (!this.aaa(sFListItemTree, ngx6, (Set)object2)) continue;
                object322.add(new kru(n5, string, 0, var10_29 == 0, bl2, var10_29 != 0));
                if (!bl2 || var10_29 != 0) continue;
                this.aaa(sFListItemTree, ngx6, 1, (List)object322, (Set)object2);
            }
        }
        int n6 = n2 > 0 ? 1 : 0;
        int n7 = Math.max((object322.size() + n6) * 28, this.azui.ovl().H - 8);
        this.azuj.ahm(n22, n7);
        for (n = 0; n < object322.size(); ++n) {
            SFComponent sFComponent;
            kru kru2 = (kru)object322.get(n);
            int n8 = n * 28;
            int n9 = kru2.azvr * 16;
            String string = "";
            if (kru2.azvs) {
                string = kru2.azvt ? "- " : "+ ";
            }
            int n10 = kru2.azvp;
            boolean bl3 = kru2.azvu;
            boolean bl4 = kru2.azvs;
            int n11 = n9;
            int n12 = n22 - n9;
            if (bl3 && (sFComponent = this.aax(n10, n9 + 2, n8 + 2)) != null) {
                this.azuj.aal(sFComponent);
                this.azup.add(sFComponent);
                n11 = n9 + 2 + 24 + 4;
                n12 = n22 - n11;
            }
            sFComponent = new kwa(this.azug, null, n, new SFPoint(n11, n8), new SFSize(n12, 28), this.azug.awvu, string + kru2.azvq);
            ((kwa)sFComponent).ppt().aaa(true, new krs(this, bl3, n10, bl4));
            this.azuj.aal(sFComponent);
            this.azup.add(sFComponent);
        }
        if (n2 > 0) {
            n = object322.size() * 28;
            SFComponentText sFComponentText = new SFComponentText(this.azug, null, new SFPoint(4, n + 4), new SFSize(n22 - 8, 24), this.azug.awvu, "(+" + n2 + " more \u00e2\u20ac\u201d refine search)");
            this.azuj.aal(sFComponentText);
            this.azup.add(sFComponentText);
        }
    }

    private kvo aax(int n, int n2, int n3) {
        try {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (sFListItemTree == null || !sFListItemTree.dxh(n)) {
                return null;
            }
            hry hry2 = hry.cxk(n);
            if (hry2 == null) {
                return null;
            }
            nkh nkh2 = hry2.fja();
            if (nkh2 == null) {
                return null;
            }
            return new kvo((kbr)this.azug, null, new SFPoint(n2, n3), new SFSize(24, 24), nkh2);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private boolean aaa(SFListItemTree sFListItemTree, ngx ngx2, Set set2) {
        if (this.aaa(sFListItemTree, ngx2.getType(), set2)) {
            return false;
        }
        String string = this.aaa(ngx2);
        if (string != null && string.toLowerCase().startsWith("default")) {
            return false;
        }
        if (sFListItemTree.aae(ngx2)) {
            return true;
        }
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            if (this.aaa(sFListItemTree, ngx3, set2)) {
                return true;
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        return false;
    }

    private boolean aaa(SFListItemTree sFListItemTree, int n, Set set2) {
        if (set2 == null || set2.isEmpty()) {
            return false;
        }
        for (String string : set2) {
            int n2 = sFListItemTree.arm(string);
            if (n2 == 0 || !sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    private void aaa(SFListItemTree sFListItemTree, ngx ngx2, int n, List list, Set set2) {
        ArrayList<ngx> arrayList = new ArrayList<ngx>();
        Object object = sFListItemTree.aag(ngx2);
        while (object != null) {
            arrayList.add((ngx)object);
            object = sFListItemTree.aah((ngx)object);
        }
        Collections.sort(arrayList, new krt(this));
        for (ngx ngx3 : arrayList) {
            String string = this.aaa(ngx3);
            if (string.toLowerCase().startsWith("default") || this.cwxl.contains(ngx3.getType()) || !this.aaa(sFListItemTree, ngx3, set2)) continue;
            boolean bl = sFListItemTree.aae(ngx3);
            boolean bl2 = this.azve.contains(ngx3.getType());
            list.add(new kru(ngx3.getType(), string, n, !bl, bl2, bl));
            if (!bl2 || bl) continue;
            this.aaa(sFListItemTree, ngx3, n + 1, list, set2);
        }
    }

    private void aaa(SFListItemTree sFListItemTree, ngx ngx2, Set set2, Set set3, boolean bl) {
        boolean bl2;
        if (ngx2 == null) {
            return;
        }
        if (this.aaa(sFListItemTree, ngx2.getType(), set2)) {
            return;
        }
        String string = this.aaa(ngx2);
        if (string != null && string.toLowerCase().startsWith("default")) {
            return;
        }
        boolean bl3 = bl2 = bl || string != null && string.toLowerCase().contains(this.azuq);
        if (sFListItemTree.aae(ngx2)) {
            if (bl2) {
                set3.add(ngx2);
            }
            return;
        }
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aaa(sFListItemTree, ngx3, set2, set3, bl2);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    void dgs(int n) {
        if (this.azve.contains(n)) {
            this.azve.remove((Object)n);
        } else {
            this.azve.add(n);
        }
        this.pmd();
    }
}

