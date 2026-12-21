// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class efc {
    public static final int fie = 1;
    public static final int fif = 2;
    public static final int fig = 1;
    public static final int fih = 1;
    public static final int fii = 2;
    public static final int fij = 1;
    public static final int fik = 2;
    public final int SkillType;
    public final SFSkillExtension$ExtensionType[] fil;
    public final int[] fim;
    private static final dux Xl = hsj.bvK();

    public efc(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this(n2, new SFSkillExtension$ExtensionType[]{sFSkillExtension$ExtensionType}, null);
    }

    public efc(int n2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        this(n2, sFSkillExtension$ExtensionTypeArray, null);
    }

    public efc(int n2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray, int[] nArray) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionTypeArray != null);
        assert (sFSkillExtension$ExtensionTypeArray.length > 0);
        this.SkillType = n2;
        this.fil = sFSkillExtension$ExtensionTypeArray;
        this.fim = nArray;
    }

    public SFSkillExtension$ExtensionType[] c(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (sFSkillExtension$ExtensionType != null);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[this.fil.length + 1];
        for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionTypeArray[var3_3] : this.fil) {
        }
        sFSkillExtension$ExtensionTypeArray[this.fil.length] = sFSkillExtension$ExtensionType;
        return sFSkillExtension$ExtensionTypeArray;
    }

    public static int a(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (Xl.isDescendant(n2, arc.aRE)) {
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: 
                case MAGE_HUNTER: 
                case MASTER_SCOUT: {
                    return 1;
                }
                case ALLOW_JUMPING: 
                case MAGE_KILLER: 
                case MANA_SHIELD: {
                    return 2;
                }
            }
            dkh.c(5, "SFSkillExtension", "getGroupNumber() Invalid archery extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
            dkh.c(5, "SFSkillExtension", "getGroupNumber() SkillName='" + Xl.getName(n2) + "'");
            assert (false);
            return -1;
        }
        if (Xl.isDescendant(n2, arc.aRQ)) {
            switch (sFSkillExtension$ExtensionType) {
                case DESTROYER: 
                case GUARDSMAN: 
                case INDESTRUCTIBLE: 
                case UNFAZED: {
                    return 1;
                }
                case DOUBLE_JUMP: 
                case SIDE_STEP: {
                    return 2;
                }
            }
            dkh.c(5, "SFSkillExtension", "getGroupNumber() Invalid melee extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
            dkh.c(5, "SFSkillExtension", "getGroupNumber() SkillName='" + Xl.getName(n2) + "'");
            assert (false);
            return -1;
        }
        return 1;
    }

    public boolean aBD() {
        if (this.fil.length == 1) {
            return false;
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = this.fil.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = efc.a(this.SkillType, this.fil[i2]);
            if (n5 == 1) {
                ++n2;
                continue;
            }
            if (n5 == 2) {
                ++n3;
                continue;
            }
            dkh.c(5, "SFSkillExtension", "containsDuplicateExtensionTypes() Extension " + (Object)((Object)this.fil[i2]) + " has invalid groupnumber: " + n5);
        }
        return n2 > 1 || n3 > 1;
    }

    public boolean d(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        int n2 = this.fil.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.fil[i2] != sFSkillExtension$ExtensionType) continue;
            return true;
        }
        return false;
    }

    public boolean qc(int n2) {
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(n2);
        if (sFSkillExtension$ExtensionType == null) {
            dkh.c(5, "SFSkillExtension", "containsExtensionType() ExtensionTypeOrdinal is invalid.");
            return false;
        }
        return this.d(sFSkillExtension$ExtensionType);
    }

    public int qd(int n2) {
        assert (this.fil.length == 2);
        int n3 = efc.a(this.SkillType, this.fil[0]);
        if (n3 == n2) {
            return 0;
        }
        return 1;
    }

    public int[] aBE() {
        int[] nArray = new int[this.fil.length];
        int n2 = this.fil.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            nArray[i2] = this.fil[i2].ordinal();
        }
        return nArray;
    }

    public int qe(int n2) {
        assert (n2 >= 0);
        assert (this.fil.length > n2);
        return efc.a(this.SkillType, this.fil[n2]);
    }

    public String getSkillName() {
        return Xl.getName(this.SkillType);
    }

    public SFSkillExtension$ExtensionType[] e(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (sFSkillExtension$ExtensionType != null);
        if (this.fil.length == 1) {
            assert (this.fil[0] == sFSkillExtension$ExtensionType);
            return new SFSkillExtension$ExtensionType[0];
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[this.fil.length - 1];
        int n2 = 0;
        int n3 = this.fil.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.fil[i2] == sFSkillExtension$ExtensionType) continue;
            sFSkillExtension$ExtensionTypeArray[n2] = this.fil[i2];
            ++n2;
        }
        return sFSkillExtension$ExtensionTypeArray;
    }

    public String toString() {
        assert (this.SkillType > 0);
        assert (this.fil != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillExtension: SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' ExtensionTypes=[");
        int n2 = this.fil.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append((Object)this.fil[i2]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

