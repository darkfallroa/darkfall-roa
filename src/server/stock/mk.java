// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mk {
    public static int ub;
    public static int uc;
    public static int ud;
    public static int ue;
    public static int uf;
    public static int ug;
    public static int uh;
    public static int ui;
    public static int uj;
    public static int uk;
    public static int ul;
    public static int um;
    public static int un;
    public static int uo;
    public static int up;
    public static int uq;
    public static int ur;
    public static int us;
    public static int ut;
    public static int uu;
    public static int uv;
    public static int uw;
    public static int ux;
    public static int uy;
    public static int uz;
    public static int uA;
    public static int uB;
    public static int uC;
    public static int uD;
    public static int uE;
    public static int uF;
    public static int uG;
    public static int uH;
    public static int uI;
    public static int uJ;
    public static int uK;
    public static int uL;
    public static int uM;
    public static int uN;
    public static int uO;
    public static int uP;
    public static int uQ;
    public static int uR;
    private static dux si;

    private mk() {
    }

    public static final void iu() {
        ub = mk.ad("Acid Damage");
        uc = mk.ad("General Damage");
        ud = mk.ad("Negative Effect");
        ue = mk.ad("Positive Effect");
        uf = mk.ad("Weapon Damage");
        ug = mk.ad("Acid Protection Bonus");
        uh = mk.ad("Arcane Protection Bonus");
        ui = mk.ad("Base Attribute Bonus");
        uj = mk.ad("Benefaction");
        uk = mk.ad("Cold Protection Bonus");
        ul = mk.ad("Decapitate");
        um = mk.ad("Fire Protection Bonus");
        un = mk.ad("Health Bonus");
        uo = mk.ad("Health Penalty");
        up = mk.ad("Holy Protection Bonus");
        uq = mk.ad("Impact Damage");
        ur = mk.ad("Lightning Protection Bonus");
        us = mk.ad("Mana Penalty");
        ut = mk.ad("Max Health Bonus");
        uu = mk.ad("Max Mana Penalty");
        uv = mk.ad("Melee Power Effects");
        uw = mk.ad("Nourishment");
        ux = mk.ad("Piercing Damage");
        uy = mk.ad("Poison Damage");
        uz = mk.ad("Resting");
        uA = mk.ad("Slashing Damage");
        uB = mk.ad("Unholy Protection Bonus");
        uC = mk.ad("Untouchable");
        uD = mk.ad("Aquatic Shot");
        uE = mk.ad("Destroyer");
        uF = mk.ad("Double Jump");
        uG = mk.ad("Efficient Archery");
        uH = mk.ad("Extension Effects");
        uI = mk.ad("Guardsman");
        uJ = mk.ad("Increased Damage");
        uK = mk.ad("Increased Distance");
        uL = mk.ad("Increased Velocity");
        uM = mk.ad("Jump Shot");
        uN = mk.ad("Mage Killer");
        uO = mk.ad("Mana Shield");
        uP = mk.ad("Master Scout");
        uQ = mk.ad("Sidestep");
        uR = mk.ad("Unfazed");
    }

    public static final String aT(int n2) {
        return si.getName(n2);
    }

    public static final boolean aU(int n2) {
        return si.isDescendant(n2, ud);
    }

    private static int ad(String string) {
        assert (string != null);
        int n2 = si.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFEffectConstants", "getEffectType() EffectName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return n2;
    }

    static {
        si = hsj.bvG();
    }
}

