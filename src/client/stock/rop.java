// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rop {
    private static final String[] cpgo = new String[]{"se_arc_wall_of_force_main", "se_wall_of_fire01", "se_em_acid_rain_impact", "se_wat_toxic_rain", "se_nm_death_fog", "se_wat_ice_storm", "se_air_thunderstorm", "se_fm_volcano01", "se_sc_manablast_impact", "se_gm_telekinesis_main", "se_arc_flames_vengeance", "se_sc_healingchant01", "se_sc_soothingchant", "se_pe_mastery_healing_ward", "se_pe_mastery_healing_ward_stars", "se_pe_mastery_healing_ward_glow", "se_pe_mastery_healing_ward_pulse", "se_pe_mastery_sanctuary_dome", "se_deadeye_rain_of_arrows_fall"};
    public static final int cpgp = 64;
    private static final LinkedHashMap cpgq = new roq(16, 0.75f, false);
    private final SFGUID cpgr;
    private final SFGUID cpgs;
    private final SFVector3 cpgt;

    private rop(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        this.cpgr = sFGUID;
        this.cpgs = sFGUID2;
        this.cpgt = sFVector3;
    }

    public SFVector3 getOffset() {
        return this.cpgt;
    }

    public SFGUID wqg() {
        return this.cpgs;
    }

    public SFGUID xjd() {
        return this.cpgr;
    }

    public SFVector3 xje() {
        return this.ang(new SFVector3());
    }

    public SFVector3 ang(SFVector3 sFVector3) {
        nip nip2 = qtm.bsh(this.cpgr);
        if (nip2 == null) {
            return null;
        }
        SFVector3 sFVector32 = new SFVector3(this.cpgt.x + sFVector3.x, this.cpgt.y + sFVector3.y, this.cpgt.z + sFVector3.z);
        return qxp.aab(new nip(nip2.btmc, sFVector32, new nir(), true), nip2).shh();
    }

    public SFVector3 anh(SFVector3 sFVector3) {
        nip nip2 = qtm.bsh(this.cpgr);
        if (nip2 == null) {
            return new SFVector3(sFVector3);
        }
        nir nir2 = nip2.shj();
        nir2.sho();
        return nir2.akc(sFVector3);
    }

    public SFVector3 aay(SFVector3 sFVector3, float f) {
        SFVector3 sFVector32 = this.xje();
        if (sFVector32 == null) {
            return null;
        }
        if (sFVector3 != null && SFVector3.distance(sFVector32, sFVector3) < f) {
            return null;
        }
        return sFVector32;
    }

    public SFGUID aci(SFGUID sFGUID, boolean bl) {
        return bl ? sFGUID : this.cpgs;
    }

    public SFVector3 bxr(boolean bl) {
        return bl ? null : this.cpgt;
    }

    public static synchronized void aaa(SFGUID sFGUID, rop rop2) {
        if (sFGUID != null && rop2 != null) {
            cpgq.put(sFGUID, rop2);
        }
    }

    public static synchronized rop bwv(SFGUID sFGUID) {
        return sFGUID == null ? null : (rop)cpgq.remove(sFGUID);
    }

    public static synchronized int xjf() {
        return cpgq.size();
    }

    public static boolean cmr(String string) {
        if (string == null) {
            return false;
        }
        if (rop.cms(string = rcr.cgs(string))) {
            return true;
        }
        int n = string.length();
        if (n > 2 && string.charAt(n - 2) == '_' && Character.isDigit(string.charAt(n - 1))) {
            return rop.cms(string.substring(0, n - 2));
        }
        return false;
    }

    private static boolean cms(String string) {
        for (int i = 0; i < cpgo.length; ++i) {
            if (!cpgo[i].equals(string)) continue;
            return true;
        }
        return false;
    }

    public static SFGUID adw(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return null;
        }
        SFGUID sFGUID3 = qtm.bsf(sFGUID);
        if (sFGUID3 != null) {
            return sFGUID3;
        }
        if (sFGUID2 != null && qtm.bsj(sFGUID2) != null) {
            return sFGUID2;
        }
        return qtm.bvj(sFGUID);
    }

    public static SFGUID abo(SFObject sFObject) {
        if (!(sFObject instanceof cjc)) {
            return null;
        }
        SFGUID sFGUID = sFObject instanceof cji ? ((cji)sFObject).wxd() : null;
        return rop.adw(sFObject.getGUID(), sFGUID);
    }

    public static rop aas(SFGUID sFGUID, SFVector3 sFVector3) {
        if (sFGUID == null || sFVector3 == null) {
            return null;
        }
        SFGUID sFGUID2 = qtm.bsj(sFGUID);
        nip nip2 = qtm.bsh(sFGUID);
        if (sFGUID2 == null || nip2 == null) {
            return null;
        }
        nip nip3 = new nip(nip2.btmc, sFVector3, new nir(), true);
        SFVector3 sFVector32 = qxp.aaa(nip3, nip2).shh();
        if (!qxp.aaq(new nip(nip2.btmc, sFVector32, new nir(), true))) {
            return null;
        }
        return new rop(sFGUID, sFGUID2, sFVector32);
    }
}

