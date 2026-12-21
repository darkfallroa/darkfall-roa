// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class bsb {
    public static int mpf;
    public static int mpg;
    public static int mph;
    public static int mpi;
    public static int mpj;
    public static int mpk;
    public static int mpl;
    public static int mpm;
    public static int mpn;
    public static int mpo;
    public static int mpp;
    public static int mpq;
    public static int mpr;
    public static int mps;
    public static int mpt;
    public static int mpu;
    public static int mpv;
    public static int mpw;
    public static int mpx;
    public static int mpy;
    public static int mpz;
    public static int mqa;
    public static int mqb;
    public static int chxb;
    public static int clww;
    public static int clwx;
    public static int mqc;
    public static int mqd;
    public static int mqe;
    public static int mqf;
    public static int mqg;
    public static int mqh;
    public static int mqi;
    public static int mqj;
    public static int mqk;
    public static int mql;
    public static int mqm;
    public static int mqn;
    public static int mqo;
    public static int mqp;
    public static int mqq;
    public static int mqr;
    public static int cnbq;
    public static int mqs;
    public static int mqt;
    public static int mqu;
    public static int mqv;
    public static int mqw;
    public static int mqx;
    public static int mqy;
    public static int mqz;
    public static int mra;
    public static int mrb;
    public static int mrc;
    public static int mrd;
    public static int mre;
    public static int mrf;
    public static int mrg;
    public static int mrh;
    public static int mri;
    public static int mrj;
    public static int mrk;
    public static int mrl;
    public static int mrm;
    public static int mrn;
    public static int mro;
    public static int mrp;
    public static int mrq;
    public static int mrr;
    public static int mrs;
    public static int mrt;
    private static SFListItemTree caw;
    public static Map mru;

    private bsb() {
    }

    public static final void exq() {
        mpf = bsb.akk("Acid Damage");
        mpg = bsb.akk("Fire Damage");
        mph = bsb.akk("Lightning Damage");
        mpi = bsb.akk("Cold Damage");
        mpj = bsb.akk("Holy Damage");
        mpk = bsb.akk("Unholy Damage");
        mpl = bsb.akk("Arcane Damage");
        mpm = bsb.akk("Arrow Damage");
        mpn = bsb.akk("General Damage");
        mpo = bsb.akk("Negative Effect");
        mpp = bsb.akk("Positive Effect");
        mpq = bsb.akk("Weapon Damage");
        mpr = bsb.akk("Acid Protection Bonus");
        mps = bsb.akk("Arcane Protection Bonus");
        mpt = bsb.akk("Feather Fall");
        mpu = bsb.akk("Base Attribute Bonus");
        mpv = bsb.akk("Benefaction");
        mpw = bsb.akk("Bludgeoning Damage");
        mpx = bsb.akk("Cold Protection Bonus");
        mpy = bsb.akk("Decapitate");
        mpz = bsb.akk("Fire Protection Bonus");
        mqa = bsb.akk("Health Bonus");
        mqb = bsb.akk("Health Penalty");
        chxb = bsb.akk("Shield Slam");
        clww = bsb.akk("Sanctuary");
        clwx = bsb.akk("Communion");
        mqc = bsb.akk("Holy Protection Bonus");
        mqd = bsb.akk("Impact Damage");
        mqe = bsb.akk("Lightning Protection Bonus");
        mqf = bsb.akk("Mana Penalty");
        mqg = bsb.akk("Max Health Bonus");
        mqh = bsb.akk("Max Mana Penalty");
        mqi = bsb.akk("Melee Power Effects");
        mqj = bsb.akk("Nourishment");
        mqk = bsb.akk("Piercing Damage");
        mql = bsb.akk("Poison Damage");
        mqm = bsb.akk("Resting");
        mqn = bsb.akk("Camping");
        mqo = bsb.akk("Slashing Damage");
        mqp = bsb.akk("Unholy Protection Bonus");
        mqq = bsb.akk("Untouchable");
        mqr = bsb.akk("In Combat");
        cnbq = bsb.akk("PvP Combat");
        mqs = bsb.akk("Aquatic Shot");
        mqt = bsb.akk("Destroyer");
        mqu = bsb.akk("Double Jump");
        mqv = bsb.akk("Efficient Archery");
        mqw = bsb.akk("Extension Effects");
        mqx = bsb.akk("Guardsman");
        mqy = bsb.akk("Increased Damage");
        mqz = bsb.akk("Increased Distance");
        mra = bsb.akk("Increased Velocity");
        mrb = bsb.akk("Jump Shot");
        mrc = bsb.akk("Mage Killer");
        mrd = bsb.akk("Mana Shield");
        mre = bsb.akk("Master Scout");
        mrf = bsb.akk("Sidestep");
        mrg = bsb.akk("Unfazed");
        mrh = bsb.akk("Sprain");
        mri = bsb.akk("Stamina Degeneration");
        mro = bsb.akk("Obelisk Decapitation Boost");
        mrp = bsb.akk("Obelisk Quickening Drink");
        mrq = bsb.akk("Obelisk Haste Ganking");
        mrr = bsb.akk("Obelisk Haste Reviving");
        mrs = bsb.akk("Obelisk City Stealth Bonus");
        mrt = bsb.akk("Obelisk Demolition Bonus");
        bsb.exr();
    }

    public static final String axz(int n) {
        return caw.dww(n);
    }

    public static final boolean aya(int n) {
        return caw.adz(n, mpo);
    }

    public static final boolean ayb(int n) {
        if (n == mrl) {
            return true;
        }
        if (n == mrm) {
            return true;
        }
        if (n == mrk) {
            return true;
        }
        if (n == mrn) {
            return true;
        }
        return n == mrj;
    }

    public static int akk(String string) {
        assert (string != null);
        int n = caw.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFEffectConstants", "getEffectType() EffectName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return n;
    }

    private static void exr() {
        int[] nArray = bsb.exs();
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            nfl nfl2 = (nfl)caw.dxj(n);
            if (nfl2.sau() == null || nfl2.sau().length == 0) continue;
            int n2 = nfl2.sau()[0].AttributeType;
            nkh nkh2 = nfl2.fja();
            if (nkh2 == null) continue;
            nkh nkh3 = new nkh(nkh2.btxx.W, nkh2.btxx.H, nkh2.btxv, true, true);
            mru.put(n2, nkh3);
        }
    }

    public static int[] exs() {
        return new int[]{mrs, mro, mrq, mrr, mrp, mrt};
    }

    static {
        caw = SFGamelogicInfo.sbv();
        mru = ner.rzk();
    }
}

