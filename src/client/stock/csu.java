// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Random;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class csu {
    private static final String rdm = "se_pe_watersplash";
    private static final String rdn = "se_pe_watersplash";
    private static final String rdo = "se_pe_watersplash";
    private static final String rdp = "se_pe_watersplash";
    private static final String rdq = "se_pe_landimpact";
    private static final String rdr = "se_pe_itemimpact";
    private static boolean Initialized = false;
    private static final float rds = 5.0f;
    private static final float rdt = 0.1f;
    private static final float rdu = 0.4f;
    private static ArrayList rdv = ner.dwb(5);
    private static ArrayList rdw = ner.dwb(5);
    private static ArrayList rdx = ner.dwb(5);
    private static ArrayList rdy = ner.dwb(5);
    private static ArrayList rdz = ner.dwb(5);
    private static int[] rea = new int[1];
    private final css reb;
    private static final boolean rec = false;
    private Random ree = new Random();

    public csu(css css2) {
        this.reb = css2;
        csu.initialize();
    }

    public static void initialize() {
        int n;
        if (Initialized) {
            return;
        }
        for (n = 1; n < 6; ++n) {
            rdv.add(SFSpecialEffectConstants.ago("se_pe_watersplash" + n));
            rdw.add(SFSpecialEffectConstants.ago("se_pe_watersplash" + n));
            rdx.add(SFSpecialEffectConstants.ago("se_pe_watersplash" + n));
            rdy.add(SFSpecialEffectConstants.ago("se_pe_watersplash" + n));
        }
        for (n = 1; n < 6; ++n) {
            rdz.add(SFSpecialEffectConstants.ago(rdq + n));
        }
        csu.rea[0] = SFSpecialEffectConstants.ago("se_pe_itemimpact1");
        Initialized = true;
    }

    public final void aab(float f, float f2, int n) {
        if (n == SFResourceConstants.vbi) {
            this.aam(f, f2);
        } else if (n == SFResourceConstants.vbk) {
            this.aan(f, f2);
        } else if (n == SFResourceConstants.vbl) {
            this.aao(f, f2);
        } else if (n == SFResourceConstants.vbm) {
            this.aal(f, f2);
        } else {
            this.aal(f, f2);
        }
    }

    public final void aem(SFVector3 sFVector3) {
        int n = this.ree.nextInt(rea.length);
        this.aak(rea[n], sFVector3);
    }

    public final void aab(float f, float f2, int[] nArray) {
        int n = (Integer)rdz.get(this.aap(f, f2));
        if (n < 0) {
            return;
        }
        this.biw(n);
    }

    public final float aaa(float f, float f2, int[] nArray, float f3, float f4) {
        if (f3 <= 5.0f) {
            return 0.0f;
        }
        int n = this.aap(f, f2);
        if (n < 3) {
            return 0.0f;
        }
        float f5 = 0.0f;
        f5 = n < 4 ? f4 * 0.1f : f4 * 0.4f;
        if (this.reb.dph()) {
            f5 = cuq.aaa((cux)this.reb, f5);
        }
        if (f3 - f5 <= 5.0f) {
            f5 = f3 - 5.0f;
        }
        return f5;
    }

    private void aal(float f, float f2) {
        int n = (Integer)rdv.get(this.aap(f, f2));
        if (n < 0) {
            return;
        }
        this.biw(n);
    }

    private void aam(float f, float f2) {
        int n = (Integer)rdw.get(this.aap(f, f2));
        if (n < 0) {
            return;
        }
        this.biw(n);
    }

    private void aan(float f, float f2) {
        int n = (Integer)rdy.get(this.aap(f, f2));
        if (n < 0) {
            return;
        }
        this.biw(n);
    }

    private void aao(float f, float f2) {
        int n = (Integer)rdx.get(this.aap(f, f2));
        if (n < 0) {
            return;
        }
        this.biw(n);
    }

    public int aap(float f, float f2) {
        float f3 = Math.abs(f);
        float f4 = Math.abs(f2);
        if (f4 < 3.0f) {
            return 0;
        }
        if (f4 < 8.0f) {
            return 1;
        }
        if (f4 < 13.0f) {
            return 2;
        }
        if (f4 < 20.0f) {
            return 3;
        }
        return 4;
    }

    private void aak(int n, SFVector3 sFVector3) {
        if (this.reb.gdz() == null) {
            return;
        }
        SFGUID sFGUID = net.bpfw;
        if (this.reb.gvu()) {
            sFGUID = net.bpfx;
        }
        gsk gsk2 = (gsk)this.reb.getMessageDelegator().aap(13057, this.reb.getGUID(), sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.reb.gdz().getGUID();
        gsk2.TargetPosition = sFVector3;
        gsk2.IgnoreSubscriberGUID = null;
        this.reb.getMessageDelegator().abd(gsk2);
    }

    private void biw(int n) {
        if (this.reb.gdz() == null) {
            return;
        }
        assert (n > 0);
        SFGUID sFGUID = net.bpfw;
        SFGUID sFGUID2 = null;
        if (this.reb.gvu()) {
            sFGUID = net.bpfx;
            sFGUID2 = this.reb.has().asi();
        }
        gsk gsk2 = (gsk)this.reb.getMessageDelegator().aap(13057, this.reb.getGUID(), sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.reb.gdz().getGUID();
        gsk2.TargetPosition = this.reb.gdz().gav();
        gsk2.IgnoreSubscriberGUID = sFGUID2;
        this.reb.getMessageDelegator().abd(gsk2);
    }
}

