// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

import java.lang.reflect.InvocationTargetException;
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;

public final class SFClanRole
extends Enum {
    public static final /* enum */ SFClanRole NONE = new SFClanRole("NONE", 0, nfb.bsbt.fjh(), nfb.bsbu.fjh());
    public static final /* enum */ SFClanRole MEMBER = new SFClanRole("MEMBER", 1, nfb.bsbv.fjh(), nfb.bsbw.fjh());
    public static final /* enum */ SFClanRole SECURITY_OFFICER = new SFClanRole("SECURITY_OFFICER", 2, nfb.bsbx.fjh(), nfb.bsby.fjh());
    public static final /* enum */ SFClanRole CITY_MANAGER = new SFClanRole("CITY_MANAGER", 3, nfb.bsbz.fjh(), nfb.bsca.fjh());
    public static final /* enum */ SFClanRole AUDITOR = new SFClanRole("AUDITOR", 4, nfb.bscb.fjh(), nfb.bscc.fjh());
    public static final /* enum */ SFClanRole COMMUNICATIONS_OFFICER = new SFClanRole("COMMUNICATIONS_OFFICER", 5, nfb.bscd.fjh(), nfb.bsce.fjh());
    public static final /* enum */ SFClanRole CONSTRUCTION_AUDITOR = new SFClanRole("CONSTRUCTION_AUDITOR", 6, nfb.bscf.fjh(), nfb.bscg.fjh());
    public static final /* enum */ SFClanRole CONSTRUCTION_MANAGER = new SFClanRole("CONSTRUCTION_MANAGER", 7, nfb.bsch.fjh(), nfb.bsci.fjh());
    public static final /* enum */ SFClanRole PERSONNEL_AUDITING = new SFClanRole("PERSONNEL_AUDITING", 8, nfb.bscj.fjh(), nfb.bsck.fjh());
    public static final /* enum */ SFClanRole PERSONNEL_MANAGER = new SFClanRole("PERSONNEL_MANAGER", 9, nfb.bscl.fjh(), nfb.bscm.fjh());
    public static final /* enum */ SFClanRole VIEW_DIPLOMACY = new SFClanRole("VIEW_DIPLOMACY", 10, nfb.bscn.fjh(), nfb.bsco.fjh());
    public static final /* enum */ SFClanRole DIPLOMAT = new SFClanRole("DIPLOMAT", 11, nfb.bscp.fjh(), nfb.bscq.fjh());
    public static final /* enum */ SFClanRole WARFARE_SPECIALIST = new SFClanRole("WARFARE_SPECIALIST", 12, nfb.bscr.fjh(), nfb.bscs.fjh());
    public static final /* enum */ SFClanRole DIRECTOR = new SFClanRole("DIRECTOR", 13, nfb.bsct.fjh(), nfb.bscu.fjh());
    public static final /* enum */ SFClanRole VAULT_ONE_QUERY = new SFClanRole("VAULT_ONE_QUERY", 14, nfb.bscv.fjh(), nfb.bscw.fjh());
    public static final /* enum */ SFClanRole VAULT_ONE_TAKE = new SFClanRole("VAULT_ONE_TAKE", 15, nfb.bscx.fjh(), nfb.bscy.fjh());
    public static final /* enum */ SFClanRole VAULT_ONE_CONTAINER_TAKE = new SFClanRole("VAULT_ONE_CONTAINER_TAKE", 16, nfb.bscz.fjh(), nfb.bsda.fjh());
    public static final /* enum */ SFClanRole VAULT_TWO_QUERY = new SFClanRole("VAULT_TWO_QUERY", 17, nfb.bsdb.fjh(), nfb.bsdc.fjh());
    public static final /* enum */ SFClanRole VAULT_TWO_TAKE = new SFClanRole("VAULT_TWO_TAKE", 18, nfb.bsdd.fjh(), nfb.bsde.fjh());
    public static final /* enum */ SFClanRole VAULT_TWO_CONTAINER_TAKE = new SFClanRole("VAULT_TWO_CONTAINER_TAKE", 19, nfb.bsdf.fjh(), nfb.bsdg.fjh());
    public static final /* enum */ SFClanRole VAULT_THREE_QUERY = new SFClanRole("VAULT_THREE_QUERY", 20, nfb.bsdh.fjh(), nfb.bsdi.fjh());
    public static final /* enum */ SFClanRole VAULT_THREE_TAKE = new SFClanRole("VAULT_THREE_TAKE", 21, nfb.bsdj.fjh(), nfb.bsdk.fjh());
    public static final /* enum */ SFClanRole VAULT_THREE_CONTAINER_TAKE = new SFClanRole("VAULT_THREE_CONTAINER_TAKE", 22, nfb.bsdl.fjh(), nfb.bsdm.fjh());
    public static final /* enum */ SFClanRole PERSONNEL_NOTES = new SFClanRole("PERSONNEL_NOTES", 23, nfb.cgsw.fjh(), nfb.cgsx.fjh());
    private static SFClanRole[] lkg;
    private String lir;
    private String lkh;
    public static final SFClanRole[] Values;
    private static final /* synthetic */ SFClanRole[] lki;

    public static SFClanRole[] values() {
        return (SFClanRole[])lki.clone();
    }

    public static SFClanRole valueOf(String string) {
        return Enum.valueOf(SFClanRole.class, string);
    }

    public static SFClanRole[] getValuesArray() {
        if (lkg == null) {
            lkg = SFClanRole.values();
        }
        return lkg;
    }

    /*
     * WARNING - void declaration
     */
    private SFClanRole() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.lir = var3_1;
        this.lkh = var4_2;
    }

    public String displayName() {
        return this.lkh;
    }

    public String getDescription() {
        return this.lir;
    }

    public static EnumSet getDefaultAccess(SFClanAccessLevelType sFClanAccessLevelType) {
        EnumSet<SFClanRole> enumSet;
        switch (sFClanAccessLevelType) {
            case Recruit: 
            case Private: 
            case Corporal: 
            case Sergeant: 
            case Lieutenant: {
                enumSet = EnumSet.of(MEMBER, SECURITY_OFFICER, VAULT_ONE_QUERY, VAULT_ONE_TAKE);
                break;
            }
            case Captain: 
            case Major: 
            case Colonel: {
                enumSet = EnumSet.of(MEMBER, SECURITY_OFFICER, VAULT_ONE_QUERY, VAULT_ONE_TAKE, VAULT_ONE_CONTAINER_TAKE);
                break;
            }
            case General: {
                enumSet = EnumSet.allOf(SFClanRole.class);
                break;
            }
            case SupremeGeneral: {
                enumSet = EnumSet.allOf(SFClanRole.class);
                break;
            }
            default: {
                return EnumSet.noneOf(SFClanRole.class);
            }
        }
        return enumSet;
    }

    public static SFClanRole getClanRoleFromOrdinal(int n) {
        if (!SFClanRole.isValidOrdinal(n)) {
            return NONE;
        }
        return SFClanRole.values()[n];
    }

    public static int getDefaultAccessInteger(SFClanAccessLevelType sFClanAccessLevelType) {
        return SFClanRole.encode(SFClanRole.getDefaultAccess(sFClanAccessLevelType));
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Values.length;
    }

    public nmc getUtteranceString() {
        return new nmc(this.toString());
    }

    public static int encode(EnumSet enumSet) {
        int n = 0;
        for (Enum enum_ : enumSet) {
            n |= 1 << enum_.ordinal();
        }
        return n;
    }

    public static boolean isLockedRole(SFClanRole sFClanRole) {
        return sFClanRole == MEMBER;
    }

    public static boolean ensureMemberRole(EnumSet enumSet) {
        return enumSet != null && enumSet.add(MEMBER);
    }

    public static EnumSet applyRoleDependencies(EnumSet enumSet, SFClanRole sFClanRole, boolean bl) {
        if (bl) {
            enumSet.add(sFClanRole);
        } else {
            enumSet.remove((Object)sFClanRole);
        }
        switch (sFClanRole.ordinal()) {
            case 1: {
                enumSet.add(MEMBER);
                break;
            }
            case 6: {
                if (bl) break;
                enumSet.remove((Object)CONSTRUCTION_MANAGER);
                break;
            }
            case 7: {
                if (!bl) break;
                enumSet.add(CONSTRUCTION_AUDITOR);
                break;
            }
            case 8: {
                if (bl) break;
                enumSet.remove((Object)PERSONNEL_MANAGER);
                break;
            }
            case 9: {
                if (!bl) break;
                enumSet.add(PERSONNEL_AUDITING);
                break;
            }
            case 10: {
                if (bl) break;
                enumSet.remove((Object)DIPLOMAT);
                break;
            }
            case 11: {
                if (!bl) break;
                enumSet.add(VIEW_DIPLOMACY);
                break;
            }
            case 13: {
                if (bl) {
                    enumSet = EnumSet.allOf(SFClanRole.class);
                    break;
                }
                enumSet = EnumSet.of(MEMBER, SECURITY_OFFICER, VAULT_ONE_QUERY, VAULT_ONE_TAKE);
                break;
            }
            case 14: {
                if (bl) break;
                enumSet.remove((Object)VAULT_ONE_TAKE);
                enumSet.remove((Object)VAULT_ONE_CONTAINER_TAKE);
                break;
            }
            case 15: {
                if (bl) {
                    enumSet.add(VAULT_ONE_QUERY);
                    break;
                }
                enumSet.remove((Object)VAULT_ONE_CONTAINER_TAKE);
                break;
            }
            case 16: {
                if (!bl) break;
                enumSet.add(VAULT_ONE_QUERY);
                enumSet.add(VAULT_ONE_TAKE);
                break;
            }
            case 17: {
                if (bl) break;
                enumSet.remove((Object)VAULT_TWO_TAKE);
                enumSet.remove((Object)VAULT_TWO_CONTAINER_TAKE);
                break;
            }
            case 18: {
                if (bl) {
                    enumSet.add(VAULT_TWO_QUERY);
                    break;
                }
                enumSet.remove((Object)VAULT_TWO_CONTAINER_TAKE);
                break;
            }
            case 19: {
                if (!bl) break;
                enumSet.add(VAULT_TWO_QUERY);
                enumSet.add(VAULT_TWO_TAKE);
                break;
            }
            case 20: {
                if (bl) break;
                enumSet.remove((Object)VAULT_THREE_TAKE);
                enumSet.remove((Object)VAULT_THREE_CONTAINER_TAKE);
                break;
            }
            case 21: {
                if (bl) {
                    enumSet.add(VAULT_THREE_QUERY);
                    break;
                }
                enumSet.remove((Object)VAULT_THREE_CONTAINER_TAKE);
                break;
            }
            case 22: {
                if (!bl) break;
                enumSet.add(VAULT_THREE_QUERY);
                enumSet.add(VAULT_THREE_TAKE);
                break;
            }
        }
        return enumSet;
    }

    public static EnumSet decode(int n, Class clazz) {
        try {
            Enum[] enumArray = (Enum[])clazz.getMethod("values", new Class[0]).invoke(null, new Object[0]);
            EnumSet<Enum> enumSet = EnumSet.noneOf(clazz);
            while (n != 0) {
                int n2 = Integer.numberOfTrailingZeros(n);
                n ^= Integer.lowestOneBit(n);
                enumSet.add(enumArray[n2]);
            }
            return enumSet;
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new RuntimeException(illegalAccessException);
        }
        catch (InvocationTargetException invocationTargetException) {
            throw (RuntimeException)invocationTargetException.getCause();
        }
        catch (NoSuchMethodException noSuchMethodException) {
            throw new RuntimeException(noSuchMethodException);
        }
    }

    private static /* synthetic */ SFClanRole[] ehb() {
        return new SFClanRole[]{NONE, MEMBER, SECURITY_OFFICER, CITY_MANAGER, AUDITOR, COMMUNICATIONS_OFFICER, CONSTRUCTION_AUDITOR, CONSTRUCTION_MANAGER, PERSONNEL_AUDITING, PERSONNEL_MANAGER, VIEW_DIPLOMACY, DIPLOMAT, WARFARE_SPECIALIST, DIRECTOR, VAULT_ONE_QUERY, VAULT_ONE_TAKE, VAULT_ONE_CONTAINER_TAKE, VAULT_TWO_QUERY, VAULT_TWO_TAKE, VAULT_TWO_CONTAINER_TAKE, VAULT_THREE_QUERY, VAULT_THREE_TAKE, VAULT_THREE_CONTAINER_TAKE, PERSONNEL_NOTES};
    }

    static {
        lki = SFClanRole.ehb();
        Values = (SFClanRole[])SFClanRole.class.getEnumConstants();
    }
}

