// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFTimeOfDay;
import spenefett.util.SFTimeOfDay$Phase;

public class sbq
extends kay {
    public static final int cuel = 20;
    private static final nkh cuem = new nkh(32, 32, "gui/icons/daynight/daynight_disc.dds", true, true);
    private static final nkh cuen = new nkh(32, 32, "gui/icons/daynight/daynight_ring.dds", true, true);
    private static final nkh[] cueo = new nkh[]{new nkh(32, 32, "gui/icons/daynight/daynight_dawn.dds", true, true), new nkh(32, 32, "gui/icons/daynight/daynight_day.dds", true, true), new nkh(32, 32, "gui/icons/daynight/daynight_dusk.dds", true, true), new nkh(32, 32, "gui/icons/daynight/daynight_night.dds", true, true)};
    private static final nlg[] cuep = new nlg[]{nfb.cyid, nfb.cyie, nfb.cyif, nfb.cyig};
    private static final float cueq = 0.8f;
    private static final int cuer = -10000;
    private final SFGuiDarkfall cues;
    private final kvo cuet;
    private SFTimeOfDay$Phase cueu;
    private SFPoint cuev;
    private final ndk cuew = new sbr(this);

    public sbq(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(20, 20));
        this.cues = sFGuiDarkfall;
        SFColorRGBA sFColorRGBA = sjj.cwcy;
        this.aal(this.aab(cuem, new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 0.8f)));
        this.aal(this.aab(cuen, sjj.cwcp));
        this.cuet = this.aab(cueo[SFTimeOfDay$Phase.DAY.ordinal()], null);
        this.aal(this.cuet);
        this.bew(true);
        this.ahl(-10000, -10000);
    }

    public void arh(int n, int n2) {
        this.cuev = new SFPoint(n, n2);
        this.yab();
    }

    private void yab() {
        if (this.cueu != null && this.cuev != null) {
            this.abk(this.cuev);
        } else {
            this.ahl(-10000, -10000);
        }
    }

    private kvo aab(nkh nkh2, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)this.cues, null, SFPoint.ZERO, new SFSize(20, 20), nkh2);
        kvo2.abi(20.0f / (float)nkh2.btxx.W, 20.0f / (float)nkh2.btxx.H);
        if (sFColorRGBA != null) {
            kvo2.abw(sFColorRGBA);
        }
        return kvo2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cues.axkj.rym().aaa(true, this.cuew);
        this.nmu();
    }

    @Override
    public void cne() {
        this.cues.axkj.rym().aaa(false, this.cuew);
        super.cne();
    }

    void nmu() {
        SFTimeOfDay$Phase sFTimeOfDay$Phase = SFTimeOfDay.yru();
        if (sFTimeOfDay$Phase == this.cueu) {
            return;
        }
        this.cueu = sFTimeOfDay$Phase;
        this.bew(sFTimeOfDay$Phase == null);
        this.yab();
        if (sFTimeOfDay$Phase != null) {
            this.cuet.aag(cueo[sFTimeOfDay$Phase.ordinal()]);
        }
    }

    @Override
    public void lzu() {
        super.lzu();
        int n = SFTimeOfDay.yrt();
        SFTimeOfDay$Phase sFTimeOfDay$Phase = SFTimeOfDay.fsi(n);
        if (sFTimeOfDay$Phase == null) {
            return;
        }
        String string = String.format("%02d:%02d", n / 3600, n / 60 % 60);
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.cues.axbn, nfb.cyih.aad(cuep[sFTimeOfDay$Phase.ordinal()], new nly(string)).fjh()));
        double d = SFTimeOfDay.fsk(n);
        if (d >= 0.0) {
            nlg nlg2 = cuep[SFTimeOfDay.aaa(sFTimeOfDay$Phase).ordinal()];
            nlg nlg3 = d < 60.0 ? nfb.cyij.aad(nlg2) : nfb.cyii.aad(nlg2, new nly(Long.toString(Math.max(1L, Math.round(d / 60.0)))));
            arrayList.add(new kdu(this.cues.cfun, nlg3.fjh()));
        }
        this.cues.aaa(null, arrayList);
    }
}

