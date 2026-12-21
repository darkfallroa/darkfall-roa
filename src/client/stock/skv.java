// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class skv
extends kay {
    private static final int cwor = 168;
    private static final int cwos = 8;
    private static final int cwot = 30;
    private static final int cwou = 3;
    private static final int cwov = 6;
    static final nkh cwow = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    static final nkh cwox = new nkh(5, 5, "gui/button/row/edge_bottom.dds", true, true);
    private static final Map cwoy = new HashMap();
    final SFGuiDarkfall cwoz;
    final skx cwpa;
    private final List cwpb = new ArrayList();
    final kwy cwpc;
    final kwy cwpd;
    int cijl = -1;
    private kvo cwpe;
    private SFComponent cwpf;

    public skv(SFGuiDarkfall sFGuiDarkfall, skx skx2, SFSize sFSize) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFSize);
        Integer n;
        this.cwoz = sFGuiDarkfall;
        this.cwpa = skx2;
        this.cwpc = new kxa(sFGuiDarkfall.awtk.awiu, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cwpd = new kxa(sFGuiDarkfall.awtk.awiu, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        if (this.ypn()) {
            this.cwpe = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(174, sFSize.H), sFGuiDarkfall.awtk.awmg);
            this.aal(this.cwpe);
        }
        if (this.ypn()) {
            for (int i = 0; i < skx2.cwpn.size(); ++i) {
                skw skw2 = new skw(this, i, new SFPoint(8, 8 + i * 30), new SFSize(152, 30));
                this.aal(skw2);
                this.cwpb.add(skw2);
            }
        }
        this.frh((n = (Integer)cwoy.get(skx2.cwpl)) != null && n < skx2.cwpn.size() ? n : 0);
    }

    public static void adm(String string, int n) {
        cwoy.put(string, n);
    }

    private boolean ypn() {
        return this.cwpa.cwpn.size() > 1;
    }

    private int ypo() {
        return this.ypn() ? 174 : 0;
    }

    private SFSize ypp() {
        return new SFSize(Math.max(1, this.ovt() - this.ypo()), Math.max(1, this.ovu()));
    }

    public final void frh(int n) {
        if (n < 0 || n >= this.cwpa.cwpn.size() || n == this.cijl) {
            return;
        }
        this.cijl = n;
        cwoy.put(this.cwpa.cwpl, n);
        if (this.cwpf != null) {
            this.cwpf.ous();
        }
        this.cwpf = ((skz)this.cwpa.cwpn.get((int)n)).cwpr.abo(this.ypp());
        this.cwpf.ahl(this.ypo(), 0);
        this.aal(this.cwpf);
        for (skw skw2 : this.cwpb) {
            skw2.yhx();
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.cwpe != null) {
            this.cwpe.ous();
            this.cwpe = new kvo((kbr)this.cwoz, null, SFPoint.ZERO, new SFSize(174, Math.max(1, this.ovu())), this.cwoz.awtk.awmg);
            this.aal(this.cwpe);
            this.aan(this.cwpe);
        }
        if (this.cwpf != null) {
            SFSize sFSize = this.ypp();
            this.cwpf.ahm(sFSize.W, sFSize.H);
        }
    }

    @Override
    public boolean cww(int n) {
        if (this.cwpf != null && this.cwpf.ddz(n)) {
            return true;
        }
        return super.cww(n);
    }
}

