// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qez
extends kgd {
    private final SFGuiDarkfall cegm;
    final qfd cegn;
    private final SFComponentText cego;
    private final SFComponentText cegp;
    private final lfp cegq;
    private final SFComponentText cegr;
    private final SFComponentText cegs;
    private final SFComponentText cegt;
    private kvo ayjq;
    private nkh ayjr = null;
    private int ayjt = 0;
    private final lev cegu;
    private final laz cegv;
    private final SFComponentText cegw;
    private final List cegx = new ArrayList();
    private final List cegy = new ArrayList();
    private qds cegz = null;
    private static final int ceha = 16;
    private static final int cehb = 8;
    private static final int cehc = 34;
    private static final int cehd = 24;
    private static final int cehe = 18;
    private static final int cehf = 18;
    private static final int cehg = 6;
    private static final int cehh = 24;
    private static final int cehi = 120;
    private static final int cehj = 56;
    private static final int cehk = 900;
    private final kwy cehl = new kwz(new kbp("Arial", 10, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cehm = new kwz(new kbp("Arial", 10, 400, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy cehn = new kwz(new kbp("Arial", 12, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final kwy ceho = new kwz(new kbp("Arial", 13, 700, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private static final SFColorRGBA cehp = new SFColorRGBA(0.45f, 0.95f, 0.45f, 1.0f);
    private final kwy cehq = new kwz(new kbp("Arial", 11, 700, false), cehp, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final qey cehr = new qfa(this);
    private final ndk cehs = new qfb(this);

    public qez(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.cegm = sFGuiDarkfall;
        this.cegn = new qfd();
        int n = Math.max(0, this.ovt() - 32);
        int n2 = 8;
        this.cego = new SFComponentText(sFGuiDarkfall, "Achievements header", new SFPoint(16, n2), new SFSize(n, 34), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.cesj.fjh());
        this.aal(this.cego);
        this.ayjt = n2 += 40;
        int n3 = 80;
        int n4 = 16 + Math.max(0, n - 120);
        int n5 = Math.max(0, n4 - n3 - 8);
        this.cegp = new SFComponentText(sFGuiDarkfall, "Achievements active", new SFPoint(n3, n2), new SFSize(n5, 24), this.ceho, "");
        this.aal(this.cegp);
        this.cegq = new lfp((kbr)sFGuiDarkfall, "Achievements disable button", new SFPoint(n4, n2), new SFSize(120, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cesm.fjh());
        this.aal(this.cegq);
        this.cegt = new SFComponentText(sFGuiDarkfall, "Achievements active bonus", new SFPoint(n3, n2 + 24), new SFSize(n5, 18), this.cehq, "");
        this.aal(this.cegt);
        this.cegr = new SFComponentText(sFGuiDarkfall, "Achievements cooldown", new SFPoint(n3, n2 + 24 + 18), new SFSize(n5, 18), this.cehm, "");
        this.aal(this.cegr);
        int n6 = Math.max(56, 60);
        this.cegs = new SFComponentText(sFGuiDarkfall, "Achievements status", new SFPoint(16, n2 += n6 + 6), new SFSize(n, 18), this.cehm, "");
        this.aal(this.cegs);
        int n7 = n2 += 24;
        int n8 = Math.max(0, this.ovu() - n7);
        SFSize sFSize2 = new SFSize(this.ovt(), n8);
        this.cegu = new lev(sFGuiDarkfall, null, new SFPoint(0, n7), sFSize2, sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.cegu.aaa(sFGuiDarkfall.awyn);
        this.aal(this.cegu);
        SFSize sFSize3 = new SFSize(Math.max(0, sFSize2.W - 25), Math.max(0, sFSize2.H - 25));
        this.cegv = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize3, sFGuiDarkfall.axac);
        this.cegu.pvk().ouf().aaa(this.cegv);
        int n9 = Math.max(0, sFSize3.W - 32);
        this.cegw = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 6), new SFSize(n9, 24), this.cehm, nfb.cesr.fjh());
        this.cegv.aal(this.cegw);
        this.cegq.pti().aaa(true, this.cehs);
        this.cegn.aaa(this);
        this.aaa(false, nfb.cesr.fjh(), null, null);
        this.act(0L);
    }

    public void aaa(qds qds2) {
        this.cegz = qds2;
        this.uwb();
        this.uwc();
    }

    public void aag(boolean bl, int n) {
        this.bdd(this.aah(bl, n));
    }

    private void uwb() {
        qds qds2 = this.cegz;
        if (qds2 == null) {
            this.aaa(false, nfb.cesr.fjh(), null, null);
            this.act(0L);
            return;
        }
        int n = qds2.cdzl;
        if (n == -1) {
            this.aaa(false, nfb.cesl.fjh(), null, null);
        } else {
            qfc qfc2 = this.ehu(n);
            String string = qfc2 != null && qfc2.DisplayName != null ? qfc2.DisplayName : this.ehv(n);
            String string2 = qfc2 != null ? qez.cbu(qfc2.Description) : "";
            nkh nkh2 = qfc2 != null ? qfc2.ozw : null;
            this.aaa(true, nfb.cesk.fjh() + ": " + string, string2, nkh2);
        }
        this.act(qds2.cdzm);
    }

    private void aaa(boolean bl, String string, String string2, nkh nkh2) {
        if (this.cegp != null) {
            this.cegp.bdx(string == null ? "" : string);
        }
        if (this.cegq != null) {
            this.cegq.bew(!bl);
        }
        if (this.cegt != null) {
            this.cegt.bdx(bl && string2 != null ? string2 : "");
        }
        this.aae(bl ? nkh2 : null);
    }

    private void aae(nkh nkh2) {
        if (nkh2 == null) {
            this.ayjr = null;
            if (this.ayjq != null) {
                this.ayjq.bew(true);
            }
            return;
        }
        if (this.ayjq == null) {
            this.ayjq = new kvo((kbr)this.cegm, "Achievements active icon", new SFPoint(16, this.ayjt), new SFSize(56, 56), nkh2);
            this.aal(this.ayjq);
            this.ayjr = nkh2;
        } else if (nkh2 != this.ayjr) {
            this.ayjq.aag(nkh2);
            this.ayjr = nkh2;
        }
        this.ayjq.bew(false);
    }

    private static String cbu(String string) {
        int n;
        int n2;
        int n3;
        if (string == null) {
            return "";
        }
        int n4 = string.indexOf(43);
        if (n4 < 0) {
            return "";
        }
        for (n3 = n4 + 1; n3 < string.length() && Character.isDigit(string.charAt(n3)); ++n3) {
        }
        if (n3 == n4 + 1) {
            return "";
        }
        for (n2 = n3; n2 < string.length() && string.charAt(n2) == ' '; ++n2) {
        }
        for (n = n2; n < string.length() && Character.isLetter(string.charAt(n)); ++n) {
        }
        String string2 = string.substring(n4, n3);
        String string3 = string.substring(n2, n);
        if (string3.length() == 0) {
            return string2;
        }
        return string2 + " " + string3;
    }

    private void act(long l) {
        if (this.cegr == null) {
            return;
        }
        if (l > 0L) {
            long l2 = l / 1000L;
            this.cegr.bdx(nfb.cesp.fjh() + ": " + qez.acu(l2));
        } else {
            this.cegr.bdx("");
        }
    }

    void bdd(String string) {
        if (this.cegs != null) {
            this.cegs.bdx(string == null ? "" : string);
        }
    }

    private void uwc() {
        int n;
        int n2;
        int n3;
        int n4;
        if (this.cegv == null) {
            return;
        }
        qds qds2 = this.cegz;
        int[] nArray = qds2 == null ? null : qds2.acef;
        for (n4 = 0; n4 < this.cegx.size(); ++n4) {
            ((qew)this.cegx.get(n4)).pex();
        }
        for (n4 = 0; n4 < this.cegy.size(); ++n4) {
            ((SFComponentText)this.cegy.get(n4)).bew(true);
        }
        if (qds2 == null || nArray == null || nArray.length == 0) {
            if (this.cegw != null) {
                this.cegw.bdx(qds2 == null ? nfb.cesr.fjh() : nfb.cesq.fjh());
                this.cegw.ddv(6);
                this.cegw.bew(false);
            }
            this.ehs(30);
            return;
        }
        if (this.cegw != null) {
            this.cegw.bew(true);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList arrayList2 = new ArrayList();
        for (n3 = 0; n3 < nArray.length; ++n3) {
            qfc qfc2;
            n2 = nArray[n3];
            if (n2 < 0 || (qfc2 = this.ehu(n2)) == null) continue;
            n = arrayList.indexOf(qfc2.buev);
            if (n < 0) {
                arrayList.add(qfc2.buev);
                ArrayList<qfc> arrayList3 = new ArrayList<qfc>();
                arrayList3.add(qfc2);
                arrayList2.add(arrayList3);
                continue;
            }
            ((List)arrayList2.get(n)).add(qfc2);
        }
        n3 = qds2.cdzl;
        n2 = qds2.cdzm > 0L ? 1 : 0;
        int n5 = 0;
        for (n = 0; n < arrayList2.size(); ++n) {
            n5 += ((List)arrayList2.get(n)).size();
        }
        this.dev(n5);
        this.eht(arrayList2.size());
        n = 6;
        int n6 = 0;
        for (int i = 0; i < arrayList2.size(); ++i) {
            SFComponentText sFComponentText = (SFComponentText)this.cegy.get(i);
            sFComponentText.bdx((String)arrayList.get(i));
            sFComponentText.ddv(n);
            sFComponentText.bew(false);
            n += 24;
            List list = (List)arrayList2.get(i);
            for (int j = 0; j < list.size(); ++j) {
                qfc qfc3 = (qfc)list.get(j);
                qew qew2 = (qew)this.cegx.get(n6++);
                boolean bl = qfc3.ResourceType == n3;
                boolean bl2 = !bl && n2 == 0;
                qew2.aaa(qfc3.ResourceType, qfc3.DisplayName, qfc3.Description, qfc3.ozw, bl, bl2);
                qew2.ddv(n);
                n += 48;
            }
            n += 6;
        }
        this.ehs(n + 6);
    }

    private void ehs(int n) {
        if (this.cegu == null || this.cegv == null) {
            return;
        }
        int n2 = Math.max(this.cegu.ovu() - 25, n);
        this.cegv.aak(new SFSize(this.cegv.ovt(), n2));
    }

    private void dev(int n) {
        if (this.cegv == null) {
            return;
        }
        int n2 = Math.min(900, Math.max(0, this.cegv.ovt() - 32));
        while (this.cegx.size() < n) {
            qew qew2 = new qew(this.cegm, new SFPoint(16, 0), new SFSize(n2, 48), this.cehr);
            this.cegv.aal(qew2);
            this.cegx.add(qew2);
        }
    }

    private void eht(int n) {
        if (this.cegv == null) {
            return;
        }
        int n2 = Math.max(0, this.cegv.ovt() - 32);
        while (this.cegy.size() < n) {
            SFComponentText sFComponentText = new SFComponentText(this.cegm, null, new SFPoint(16, 0), new SFSize(n2, 24), this.cehn, "");
            sFComponentText.bew(true);
            this.cegv.aal(sFComponentText);
            this.cegy.add(sFComponentText);
        }
    }

    private qfc ehu(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return null;
        }
        qfc qfc2 = new qfc();
        qfc2.ResourceType = n;
        qfc2.DisplayName = this.ach(n, string);
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (ngx2 instanceof njb) {
            njb njb2 = (njb)ngx2;
            qfc2.Description = njb2.getDescription();
            qfc2.ozw = this.aah(njb2);
        }
        if (qfc2.Description == null) {
            qfc2.Description = "";
        }
        qfc2.buev = this.ehw(n);
        return qfc2;
    }

    private String ehv(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return "";
        }
        return this.ach(n, string);
    }

    private String ach(int n, String string) {
        String string2 = SFResourceConstants.brt(n);
        if (string2 != null && string2.length() > 0 && !string2.startsWith("r_")) {
            return string2;
        }
        if (string != null && string.startsWith("r_")) {
            return string.substring(2);
        }
        return string == null ? "" : string;
    }

    private String ehw(int n) {
        int n2 = SFGamelogicInfo.sby().dxi(n);
        if (n2 == -1) {
            return "";
        }
        String string = SFGamelogicInfo.sby().dww(n2);
        if (string == null) {
            return "";
        }
        return string.replace("r_", "").replace("Titles", "").trim();
    }

    private nkh aah(njb njb2) {
        if (njb2 == null) {
            return null;
        }
        nkh nkh2 = njb2.fja();
        if (nkh2 == null || nkh2.btxv == null) {
            return null;
        }
        return new nkh(nkh2.btxx, nkh2.btxv, true);
    }

    private String aah(boolean bl, int n) {
        switch (n) {
            case 0: {
                return nfb.cest.fjh();
            }
            case 5: {
                return nfb.cesu.fjh();
            }
            case 3: {
                return nfb.cesv.fjh();
            }
            case 1: {
                return nfb.cesw.fjh();
            }
        }
        return bl ? nfb.cest.fjh() : nfb.cesx.fjh();
    }

    private static String acu(long l) {
        if (l <= 0L) {
            return "";
        }
        long l2 = l / 86400L;
        long l3 = l % 86400L / 3600L;
        long l4 = l % 3600L / 60L;
        StringBuilder stringBuilder = new StringBuilder();
        if (l2 > 0L) {
            stringBuilder.append(l2).append("d ").append(l3).append("h");
        } else if (l3 > 0L) {
            stringBuilder.append(l3).append("h ").append(l4).append("m");
        } else if (l4 > 0L) {
            stringBuilder.append(l4).append("m");
        } else {
            stringBuilder.append(l).append("s");
        }
        return stringBuilder.toString();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cegn.initialize();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.cegq != null) {
            this.cegq.pti().aaa(false, this.cehs);
        }
        this.cegn.abg();
    }
}

