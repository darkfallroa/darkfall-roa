// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFSkillExtension {
    public static final int xqo = 1;
    public static final int xqp = 2;
    public static final int xqq = 1;
    public static final int xqr = 1;
    public static final int xqs = 2;
    public static final int xqt = 1;
    public static final int xqu = 2;
    public final int xqv;
    public final SFSkillExtension$ExtensionType[] xqw;
    public final int[] xqx;
    public final float[] corz;
    private static final SFListItemTree xqy = SFGamelogicInfo.sbz();

    public SFSkillExtension(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this(n, new SFSkillExtension$ExtensionType[]{sFSkillExtension$ExtensionType}, null);
    }

    public SFSkillExtension(int n, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        this(n, sFSkillExtension$ExtensionTypeArray, null);
    }

    public SFSkillExtension(int n, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray, int[] nArray) {
        this(n, sFSkillExtension$ExtensionTypeArray, nArray, null);
    }

    public SFSkillExtension(int n, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray, int[] nArray, float[] fArray) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionTypeArray != null);
        assert (sFSkillExtension$ExtensionTypeArray.length > 0);
        this.xqv = n;
        this.xqw = sFSkillExtension$ExtensionTypeArray;
        this.xqx = nArray;
        this.corz = fArray;
    }

    public SFSkillExtension$ExtensionType[] aac(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (sFSkillExtension$ExtensionType != null);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[this.xqw.length + 1];
        for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionTypeArray[var3_3] : this.xqw) {
        }
        sFSkillExtension$ExtensionTypeArray[this.xqw.length] = sFSkillExtension$ExtensionType;
        return sFSkillExtension$ExtensionTypeArray;
    }

    public static int aag(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (xqy.adz(n, SFSkillConstants.wad)) {
            switch (sFSkillExtension$ExtensionType.ordinal()) {
                case 10: 
                case 12: 
                case 13: {
                    return 1;
                }
                case 0: 
                case 11: {
                    return 2;
                }
            }
            nhv.aav(5, "SFSkillExtension", "getGroupNumber() Invalid archery extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            nhv.aav(5, "SFSkillExtension", "getGroupNumber() SkillName='" + xqy.dww(n) + "'");
            assert (false);
            return -1;
        }
        if (xqy.adz(n, SFSkillConstants.wap)) {
            switch (sFSkillExtension$ExtensionType.ordinal()) {
                case 6: 
                case 8: 
                case 9: 
                case 15: {
                    return 1;
                }
                case 7: 
                case 14: {
                    return 2;
                }
            }
            nhv.aav(5, "SFSkillExtension", "getGroupNumber() Invalid melee extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            nhv.aav(5, "SFSkillExtension", "getGroupNumber() SkillName='" + xqy.dww(n) + "'");
            assert (false);
            return -1;
        }
        return 1;
    }

    public boolean izz() {
        int n;
        if (this.xqw.length == 1) {
            return false;
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = this.xqw.length;
        for (n = 0; n < n4; ++n) {
            int n5 = SFSkillExtension.aag(this.xqv, this.xqw[n]);
            if (n5 == 1) {
                ++n2;
                continue;
            }
            if (n5 == 2) {
                ++n3;
                continue;
            }
            nhv.aav(5, "SFSkillExtension", "containsDuplicateExtensionTypes() Extension " + String.valueOf((Object)this.xqw[n]) + " has invalid groupnumber: " + n5);
        }
        n = 1;
        return n2 > n || n3 > n;
    }

    public int aao(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (this.xqw == null || this.xqx == null) {
            return 250;
        }
        for (int i = 0; i < this.xqw.length && i < this.xqx.length; ++i) {
            if (this.xqw[i] != sFSkillExtension$ExtensionType) continue;
            return this.xqx[i];
        }
        return 250;
    }

    public float aap(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (this.xqw == null || this.corz == null) {
            return 1.1f;
        }
        for (int i = 0; i < this.xqw.length && i < this.corz.length; ++i) {
            if (this.xqw[i] != sFSkillExtension$ExtensionType || Float.isNaN(this.corz[i])) continue;
            return this.corz[i];
        }
        return 1.1f;
    }

    public static float aai(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        SFSkillExtension sFSkillExtension = dho.byo(n);
        if (sFSkillExtension == null) {
            return 1.1f;
        }
        return sFSkillExtension.aap(sFSkillExtension$ExtensionType);
    }

    public boolean aad(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        int n = this.xqw.length;
        for (int i = 0; i < n; ++i) {
            if (this.xqw[i] != sFSkillExtension$ExtensionType) continue;
            return true;
        }
        return false;
    }

    public boolean cbj(int n) {
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(n);
        if (sFSkillExtension$ExtensionType == null) {
            nhv.aav(5, "SFSkillExtension", "containsExtensionType() ExtensionTypeOrdinal is invalid.");
            return false;
        }
        return this.aad(sFSkillExtension$ExtensionType);
    }

    public int cbk(int n) {
        assert (this.xqw.length == 2);
        int n2 = SFSkillExtension.aag(this.xqv, this.xqw[0]);
        if (n2 == n) {
            return 0;
        }
        return 1;
    }

    public int[] jaa() {
        int[] nArray = new int[this.xqw.length];
        int n = this.xqw.length;
        for (int i = 0; i < n; ++i) {
            nArray[i] = this.xqw[i].ordinal();
        }
        return nArray;
    }

    public int cbl(int n) {
        assert (n >= 0);
        assert (this.xqw.length > n);
        return SFSkillExtension.aag(this.xqv, this.xqw[n]);
    }

    public String getSkillName() {
        return xqy.dww(this.xqv);
    }

    public SFSkillExtension$ExtensionType[] aae(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (sFSkillExtension$ExtensionType != null);
        if (this.xqw.length == 1) {
            assert (this.xqw[0] == sFSkillExtension$ExtensionType);
            return new SFSkillExtension$ExtensionType[0];
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[this.xqw.length - 1];
        int n = 0;
        int n2 = this.xqw.length;
        for (int i = 0; i < n2; ++i) {
            if (this.xqw[i] == sFSkillExtension$ExtensionType) continue;
            sFSkillExtension$ExtensionTypeArray[n] = this.xqw[i];
            ++n;
        }
        return sFSkillExtension$ExtensionTypeArray;
    }

    public String toString() {
        assert (this.xqv > 0);
        assert (this.xqw != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillExtension: SkillType='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' ExtensionTypes=[");
        int n = this.xqw.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append((Object)this.xqw[i]);
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

