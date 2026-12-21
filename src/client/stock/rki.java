// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rki {
    private rki() {
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3, float f) {
        rki.aaa(ekm2, sFGUID, sFVector3, f, null, -1);
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3, float f, SFGUID sFGUID2, int n) {
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.y += 1.25f;
        rki.aaa(ekm2, sFGUID, "se_pe_mastery_healing_ward_stars", sFVector32, f, sFGUID2, n);
    }

    public static void aab(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3, float f) {
        rki.aab(ekm2, sFGUID, sFVector3, f, null, -1);
    }

    public static void aab(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3, float f, SFGUID sFGUID2, int n) {
        rki.aaa(ekm2, sFGUID, "se_pe_mastery_healing_ward_glow", sFVector3, f, sFGUID2, n);
    }

    public static void aab(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3) {
        rki.aaa(ekm2, sFGUID, sFVector3, null, -1);
    }

    public static void aaa(ekm ekm2, SFGUID sFGUID, SFVector3 sFVector3, SFGUID sFGUID2, int n) {
        rki.aaa(ekm2, sFGUID, "se_pe_mastery_healing_ward_pulse", sFVector3, 0.0f, sFGUID2, n);
        rki.aaa(ekm2, sFGUID, "se_sc_hymnskill_mesh_impact", sFVector3, 0.0f, null, -1);
    }

    static void aaa(gsk gsk2, int n, SFVector3 sFVector3, float f, SFGUID sFGUID, int n2, int n3) {
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = sFGUID != null ? sFGUID : net.bpgj;
        gsk2.TargetResourceType = sFGUID != null ? n2 : n3;
        gsk2.TargetPosition = new SFVector3(sFVector3);
        gsk2.SourceObjectGUID = null;
        gsk2.SourcePosition = new SFVector3(sFVector3);
        int n4 = 34;
        if (f > 0.0f) {
            gsk2.setDuration(f);
            n4 |= 8;
        }
        gsk2.ctm(n4);
    }

    private static boolean aaa(ekm ekm2, SFGUID sFGUID, String string, SFVector3 sFVector3, float f, SFGUID sFGUID2, int n) {
        if (ekm2 == null || sFVector3 == null) {
            return false;
        }
        int n2 = SFSpecialEffectConstants.ago(string);
        if (n2 <= 0) {
            nhv.aav(5, "SFHealingWardFx", "start() effect '" + string + "' is not in specialeffects.xml");
            return false;
        }
        gsk gsk2 = (gsk)ekm2.aap(13057, sFGUID, net.bpfx);
        if (gsk2 == null) {
            return false;
        }
        rki.aaa(gsk2, n2, sFVector3, f, sFGUID2, n, SFResourceConstants.ulj);
        ekm2.abd(gsk2);
        return true;
    }
}

