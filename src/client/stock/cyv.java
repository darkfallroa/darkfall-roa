// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;

public class cyv {
    private static final String sum = "se_mount_watersplash";
    private static final String sun = "se_mount_watersplash";
    private static final String suo = "se_mount_watersplash";
    private static final String sup = "se_mount_watersplash";
    private static final String suq = "se_mount_landimpact";
    private static boolean Initialized = false;
    private static final float sur = 5.0f;
    private static final float sus = 0.01f;
    private static final float sut = 0.1f;
    private static ArrayList rdv = ner.dwb(5);
    private static ArrayList rdw = ner.dwb(5);
    private static ArrayList rdx = ner.dwb(5);
    private static ArrayList rdy = ner.dwb(5);
    private static ArrayList rdz = ner.dwb(5);
    private static final boolean suu = false;
    private final cyp suv;

    public cyv(cyp cyp2) {
        this.suv = cyp2;
        cyv.initialize();
    }

    public static void initialize() {
        int n;
        if (Initialized) {
            return;
        }
        for (n = 1; n < 6; ++n) {
            rdv.add(SFSpecialEffectConstants.ago("se_mount_watersplash" + n));
            rdw.add(SFSpecialEffectConstants.ago("se_mount_watersplash" + n));
            rdx.add(SFSpecialEffectConstants.ago("se_mount_watersplash" + n));
            rdy.add(SFSpecialEffectConstants.ago("se_mount_watersplash" + n));
        }
        for (n = 1; n < 6; ++n) {
            rdz.add(SFSpecialEffectConstants.ago(suq + n));
        }
        Initialized = true;
    }

    public final void aaf(float f, float f2, int n) {
        if (n == SFResourceConstants.vbi) {
            this.aam(f, f2);
        } else if (n == SFResourceConstants.vbk) {
            this.aan(f, f2);
        } else if (n == SFResourceConstants.vbl) {
            this.aao(f, f2);
        }
        if (n == SFResourceConstants.vbm) {
            this.aal(f, f2);
        } else {
            this.aal(f, f2);
        }
    }

    public final void aaf(float f, float f2, int[] nArray) {
        int n = (Integer)rdz.get(this.aap(f, f2));
        if (n < 0) {
            return;
        }
        this.biw(n);
    }

    public final float aac(float f, float f2, int[] nArray, float f3, float f4) {
        if (f3 <= 5.0f) {
            return 0.0f;
        }
        int n = this.aap(f, f2);
        if (n < 3) {
            return 0.0f;
        }
        float f5 = 0.0f;
        f5 = n < 4 ? f4 * 0.01f : f4 * 0.1f;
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

    private int aap(float f, float f2) {
        float f3 = Math.abs(f);
        float f4 = Math.abs(f2);
        if (f < 1.0f) {
            return 0;
        }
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

    private void biw(int n) {
        assert (n > 0);
        SFGUID sFGUID = net.bpfw;
        SFGUID sFGUID2 = null;
        if (this.suv.gvu()) {
            sFGUID = net.bpfx;
            sFGUID2 = this.suv.htl();
        }
        gsk gsk2 = (gsk)this.suv.getMessageDelegator().aap(13057, this.suv.getGUID(), sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.suv.gdz().getGUID();
        gsk2.TargetPosition = this.suv.gdz().gav();
        gsk2.IgnoreSubscriberGUID = sFGUID2;
        this.suv.getMessageDelegator().abd(gsk2);
    }
}

