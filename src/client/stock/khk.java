// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class khk
extends kgd {
    private final SFGuiDarkfall aygu;
    private final khs aygv;
    private final SFComponentText aygw;
    private final ixk aygx;
    public static final int cwmx = 0;
    public static final int cwmy = 1;
    public static final int cwmz = 2;
    private khb aygy;
    private kho aygz;
    private kgx ayha;
    private static final int ayhb = 40;
    private static final int ayhc = 16;

    public khk(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.aygu = sFGuiDarkfall;
        this.aygv = new khs();
        this.aygw = new SFComponentText(sFGuiDarkfall, "Social panel header", new SFPoint(16, 8), new SFSize(Math.max(0, this.ovt() - 32), 40), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.bssb.fjh());
        this.aal(this.aygw);
        this.aygx = new ixk(sFGuiDarkfall, "Social sub-tab panel", new SFPoint(0, 40), new SFSize(this.ovt(), Math.max(0, this.ovu() - 40)), sFGuiDarkfall.axco, false, false);
        this.aygx.aaa(new khl(this));
        this.aygx.aaa(new khm(this));
        this.aygx.aaa(new khn(this));
        this.aal(this.aygx);
        this.aygx.czy(0);
        this.aygv.aaa(this);
    }

    public khk(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, int n) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.aygu = sFGuiDarkfall;
        this.aygv = new khs();
        this.aygw = null;
        this.aygx = null;
        SFComponent sFComponent = n == 1 ? this.abq(sFSize) : (n == 2 ? this.abr(sFSize) : this.abp(sFSize));
        this.aal(sFComponent);
        this.aygv.aaa(this);
    }

    SFComponent abp(SFSize sFSize) {
        this.aygz = null;
        this.ayha = null;
        this.aygy = new khb(this.aygu, "Friends sub-tab content", sFSize, this.aygv);
        this.aygv.imx();
        return this.aygy;
    }

    SFComponent abq(SFSize sFSize) {
        this.aygy = null;
        this.ayha = null;
        this.aygz = new kho(this.aygu, "Requests sub-tab content", sFSize, this.aygv);
        this.aygv.pfi();
        this.aygv.imx();
        return this.aygz;
    }

    SFComponent abr(SFSize sFSize) {
        this.aygy = null;
        this.aygz = null;
        this.ayha = new kgx(this.aygu, "Blocked sub-tab content", sFSize, this.aygv);
        this.aygv.imx();
        return this.ayha;
    }

    static String[] bde(String string) {
        if (string == null) {
            return null;
        }
        int n = (string = string.trim()).indexOf(32);
        if (n <= 0 || n >= string.length() - 1) {
            return null;
        }
        String string2 = string.substring(0, n).trim();
        String string3 = string.substring(n + 1).trim();
        if (string2.isEmpty() || string3.isEmpty()) {
            return null;
        }
        return new String[]{string2, string3};
    }

    public void aac(Map map2, Map map3) {
        if (this.aygy != null) {
            this.aygy.aac(map2, map3);
        }
    }

    public void aad(Map map2, Map map3) {
        if (this.aygz != null) {
            this.aygz.aad(map2, map3);
        }
    }

    public void aax(Map map2) {
        if (this.ayha != null) {
            this.ayha.aax(map2);
        }
    }

    public void aae(boolean bl, String string) {
        if (this.aygy != null) {
            this.aygy.aae(bl, string);
        }
    }

    public void pfh() {
        if (this.aygy != null) {
            this.aygy.pfc();
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aygv.initialize();
    }

    @Override
    public void cne() {
        super.cne();
        this.aygv.abg();
    }
}

