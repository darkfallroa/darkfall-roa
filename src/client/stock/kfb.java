// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm$alignmentIcons;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kfb
extends kay {
    private SFGUID hnr;
    private jlt axvx;
    private kvo axvy;
    private kvo axvz;
    private SFComponentText axwa;
    private SFComponentText axwb;
    private SFComponentText axwc;
    private kyv clgj;
    private kyv cfvg;
    private int axwe = 0;
    private int axwf = 150;
    private static final Color clgk = new Color(120, 170, 255);
    private static final Color clgl = new Color(228, 100, 100);
    static final int clgm = 0;
    static final int clgn = 1;
    static final int clgo = 2;
    static final int clgp = 3;
    static final int clgq = 4;
    static final int clgr = 5;
    static final int clgs = 6;
    private static final int clgt = 8;
    private static final int clgu = 32;
    private static final int clgv = 2;
    private static final String clgw = "gui/clan_window/alignment_icons.dds";
    private static final int clgx = 70;
    private kvp axys;
    private final kwy clgy;
    private final kwy clgz;
    private final kwy clha;
    private final kwy clhb;
    private final kwy clhc;
    private final kwy clhd;

    public kfb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, new int[]{70, 150, 150, 150, 150, 150});
    }

    public kfb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, int n) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, new int[]{70, n, n, n, n, n});
    }

    public kfb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, int[] nArray) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.axwf = nArray[0];
        this.clgy = sFGuiDarkfall.awwd;
        this.clgz = sFGuiDarkfall.awwe;
        this.clha = kfb.aaa(this.clgy, clgk);
        this.clhb = kfb.aab(this.clgz, clgk);
        this.clhc = kfb.aaa(this.clgy, clgl);
        this.clhd = kfb.aab(this.clgz, clgl);
        this.axvy = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmb);
        this.aal(this.axvy);
        this.axvy.abw(sjj.cwcl);
        this.axvy.bew(true);
        int n = 0;
        this.axys = new kvp(sFGuiDarkfall, "alignment icon", new SFPoint(n + (nArray[0] - 32) / 2, (sFSize.H - 32) / 2), new SFSize(32, 32), new nkh(64, 0, 32, 32, clgw), "", sFGuiDarkfall.axba);
        this.aal(this.axys);
        this.axwe += nArray[0];
        this.axwa = new SFComponentText(sFGuiDarkfall, null, kfb.esn(n += nArray[0]), kfb.amd(nArray[1], sFSize.H), sFGuiDarkfall.awwd, "");
        this.aal(this.axwa);
        this.axwe += nArray[1];
        this.axwb = new SFComponentText(sFGuiDarkfall, null, kfb.esn(n += nArray[1]), kfb.amd(nArray[2], sFSize.H), sFGuiDarkfall.awwd, "");
        this.aal(this.axwb);
        this.axwe += nArray[2];
        this.axwc = new SFComponentText(sFGuiDarkfall, null, kfb.esn(n += nArray[2]), kfb.amd(nArray[3], sFSize.H), sFGuiDarkfall.awwd, "");
        this.aal(this.axwc);
        this.axwe += nArray[3];
        this.axvz = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
        this.aal(this.axvz);
        this.axvz.abw(sjj.cwbu);
        this.clgj = new kyv(sFGuiDarkfall, null, kfb.esn(n += nArray[3]), kfb.amd(nArray[4], sFSize.H), sFGuiDarkfall.awwe, "", "", sFGuiDarkfall.axba);
        this.aal(this.clgj);
        this.axwe += nArray[4];
        this.cfvg = new kyv(sFGuiDarkfall, null, kfb.esn(n += nArray[4]), kfb.amd(nArray[5], sFSize.H), sFGuiDarkfall.awwd, "", "", sFGuiDarkfall.axba);
        this.aal(this.cfvg);
        this.axwe += nArray[5];
    }

    @Override
    public SFCursor mpq() {
        return this.axfv.axkp;
    }

    public int pdq() {
        return this.axwe;
    }

    public kvo pdr() {
        return this.axvy;
    }

    public kvo pds() {
        return this.axvz;
    }

    public SFGUID auz() {
        return this.axvx.autk;
    }

    public jlt pdt() {
        return this.axvx;
    }

    public void reset() {
        this.axvy.bew(true);
        this.axwa.bdx("");
        this.axwb.bdx("");
        this.axwc.bdx("");
        this.cfvg.bdx("");
        this.cfvg.bdq("");
        this.bew(true);
    }

    public void aaa(jlt jlt2) {
        Object object;
        CharSequence charSequence;
        int n;
        int n2;
        StringBuilder stringBuilder;
        int n3;
        kbp kbp2;
        String[] stringArray;
        this.axvx = jlt2;
        this.axwa.bdx(this.aaa(jlt2.amo, this.axwa));
        this.axwb.bdx(this.aaa(jlt2.autx, this.axwb));
        this.axwc.bdx("" + jlt2.autw);
        this.wfk();
        EnumSet enumSet = jlt2.cfrt;
        if (enumSet == null || enumSet.isEmpty()) {
            this.cfvg.bdx("");
            this.cfvg.bdq("");
        } else {
            stringArray = new ArrayList(enumSet);
            kbp2 = this.cfvg.pqp().bapz;
            n3 = this.cfvg.ovt();
            stringBuilder = new StringBuilder();
            n2 = 0;
            for (n = 0; n < stringArray.size(); ++n) {
                charSequence = n2 > 0 ? " / " : "";
                String string = ((SFClanTag)((Object)stringArray.get(n))).displayName().fjh();
                int n4 = stringArray.size() - (n + 1);
                object = n4 > 0 ? " +" + n4 : "";
                String string2 = stringBuilder.toString() + (String)charSequence + (String)string + (String)object;
                if (n2 != 0 && this.axfv.aaa((kbp)kbp2, (String)string2).W > n3) break;
                stringBuilder.append((String)charSequence).append(string);
                ++n2;
            }
            if ((n = stringArray.size() - n2) > 0) {
                stringBuilder.append(" +").append(n);
            }
            this.cfvg.bdx(stringBuilder.toString());
            charSequence = new StringBuilder();
            for (SFClanTag sFClanTag : stringArray) {
                if (((StringBuilder)charSequence).length() > 0) {
                    ((StringBuilder)charSequence).append("\n");
                }
                ((StringBuilder)charSequence).append(sFClanTag.displayName().fjh());
            }
            this.cfvg.bdq(((StringBuilder)charSequence).toString());
        }
        stringArray = jlt2.agrm == null ? new String[]{} : jlt2.agrm;
        kbp2 = this.clgj.pqp().bapz;
        n3 = this.clgj.ovt();
        stringBuilder = new StringBuilder();
        n2 = 0;
        for (n = 0; n < stringArray.length; ++n) {
            charSequence = n2 > 0 ? ", " : "";
            int n5 = stringArray.length - (n + 1);
            Object object3 = n5 > 0 ? " +" + n5 : "";
            object = stringBuilder.toString() + (String)charSequence + stringArray[n] + (String)object3;
            if (n2 != 0 && this.axfv.aaa((kbp)kbp2, (String)object).W > n3 * 2 - 16) break;
            stringBuilder.append((String)charSequence).append(stringArray[n]);
            ++n2;
        }
        if ((n = stringArray.length - n2) > 0) {
            stringBuilder.append(" +").append(n);
        }
        this.clgj.bdx(stringBuilder.toString());
        charSequence = new StringBuilder();
        for (String string : stringArray) {
            if (((StringBuilder)charSequence).length() > 0) {
                ((StringBuilder)charSequence).append("\n");
            }
            ((StringBuilder)charSequence).append(string);
        }
        this.clgj.bdq(((StringBuilder)charSequence).toString());
        this.wfl();
    }

    private void wfk() {
        SFComponentClanCreationForm$alignmentIcons sFComponentClanCreationForm$alignmentIcons = switch (this.axvx.clgi) {
            case 1 -> SFComponentClanCreationForm$alignmentIcons.Lawful;
            case 0 -> SFComponentClanCreationForm$alignmentIcons.Lawless;
            default -> SFComponentClanCreationForm$alignmentIcons.Unknown;
        };
        this.axys.aag(new nkh(32 * sFComponentClanCreationForm$alignmentIcons.ordinal(), 0, 32, 32, clgw));
        this.axys.bdq(sFComponentClanCreationForm$alignmentIcons.name());
    }

    private void wfl() {
        kwy kwy2;
        kwy kwy3 = switch (this.axvx.clgi) {
            case 1 -> {
                kwy2 = this.clha;
                yield this.clhb;
            }
            case 0 -> {
                kwy2 = this.clhc;
                yield this.clhd;
            }
            default -> {
                kwy2 = this.clgy;
                yield this.clgz;
            }
        };
        this.axwa.aab(kwy2);
        this.axwb.aab(kwy2);
        this.axwc.aab(kwy2);
        this.cfvg.aab(kwy2);
        this.clgj.aab(kwy3);
    }

    private static SFPoint esn(int n) {
        return new SFPoint(n + 8, 0);
    }

    private static SFSize amd(int n, int n2) {
        return new SFSize(Math.max(1, n - 16), n2);
    }

    private String aaa(String string, SFComponentText sFComponentText) {
        if (string == null || string.isEmpty()) {
            return "";
        }
        kbp kbp2 = sFComponentText.pqp().bapz;
        int n = sFComponentText.ovt();
        if (this.axfv.aaa((kbp)kbp2, (String)string).W <= n) {
            return string;
        }
        String string2 = "...";
        for (int i = string.length() - 1; i > 0; --i) {
            String string3 = string.substring(0, i) + "...";
            if (this.axfv.aaa((kbp)kbp2, (String)string3).W > n) continue;
            return string3;
        }
        return "...";
    }

    private static kwy aaa(kwy kwy2, Color color) {
        if (!(kwy2 instanceof kxa)) {
            return kwy2;
        }
        kxa kxa2 = (kxa)kwy2;
        return new kxa(kxa2.bapz, new SFColorRGBA(color), kxa2.baqd, kxa2.baqe);
    }

    private static kwy aab(kwy kwy2, Color color) {
        if (!(kwy2 instanceof kwz)) {
            return kwy2;
        }
        kwz kwz2 = (kwz)kwy2;
        return new kwz(kwz2.bapz, new SFColorRGBA(color), kwz2.baqd, kwz2.baqe, kwz2.baqc);
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void mug() {
        super.mug();
        this.axvy.bew(false);
    }

    @Override
    public void muh() {
        super.muh();
        this.axvy.bew(true);
    }
}

