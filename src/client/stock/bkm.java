// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public abstract class bkm
extends bja {
    protected SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    protected des ksi = new des();
    protected SFListItemTree kps = SFGamelogicInfo.sbz();

    public bkm(bbf bbf2) {
        super(bbf2);
    }

    private static int cjl(String string) {
        String string2 = string.trim();
        for (int i = SFResourceConstants.vij; i <= SFResourceConstants.viq; ++i) {
            if (!SFResourceConstants.bqm(i).getName().equalsIgnoreCase(string2)) continue;
            return i;
        }
        return 0;
    }

    private static void aaf(List list, int n, int n2) {
        for (int i = n; i < list.size(); ++i) {
            ddr ddr2 = (ddr)list.get(i);
            if (!SFResourceConstants.bqr(ddr2.ResourceType)) continue;
            dem dem2 = SFResourceConstants.bsp(ddr2.ResourceType);
            if (dem2 == null || dem2.bpj() == null) {
                nhv.aav(4, "SFChatProxyUtil", "gradeEquipmentItems() No listed attributes for resource type " + ddr2.ResourceType + ", left ungraded.");
                continue;
            }
            afm[] afmArray = dem2.bpj();
            afm[] afmArray2 = new afm[afmArray.length];
            for (int j = 0; j < afmArray.length; ++j) {
                afmArray2[j] = afmArray[j] != null ? afmArray[j].anj() : null;
            }
            ddr2.caq = dec.aab(afmArray2, n2);
        }
    }

    protected final List aiz(String string) {
        assert (string != null);
        ArrayList arrayList = ner.rzj();
        StringTokenizer stringTokenizer = new StringTokenizer(string.trim(), ";");
        Object object = null;
        ddr ddr2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            rcw rcw2;
            String string2 = stringTokenizer.nextToken().trim();
            ddr2 = new ddr();
            int n = 0;
            int n2 = string2.indexOf(58);
            Object object2 = (n2 < 0 ? string2 : string2.substring(0, n2)).trim();
            if (!((String)object2).startsWith("r_")) {
                object2 = "r_" + (String)object2;
            }
            if ((rcw2 = rcw.cgw((String)object2 + ":probe")) != null && rcw2.wfy()) {
                rcw rcw3;
                rcw rcw4 = rcw3 = n2 < 0 ? null : rcw.cgw((String)object2 + string2.substring(n2));
                if (rcw3 == null) {
                    nhv.aav(5, "SFChatProxyUtil", "createEquipmentItems() Cosmetic scroll requires resource:catalog_name.");
                    continue;
                }
                ddr2.ResourceType = this.ResourceTree.arm(rcw3.getResourceName());
                if (ddr2.ResourceType <= 0) {
                    nhv.aav(5, "SFChatProxyUtil", "createEquipmentItems() Cosmetic scroll resource is unavailable.");
                    continue;
                }
                agi agi2 = new agi();
                agi2.setType(3079);
                agi2.ach("");
                ddr2.caq = rcw3.aam(new afm[]{agi2});
                ddr2.gjm = 1;
                arrayList.add(ddr2);
                continue;
            }
            int n3 = string2.indexOf(58);
            if (n3 < 0) {
                object = string2;
                ddr2.gjm = 0;
            } else {
                object = string2.substring(0, n3).trim();
                String string3 = string2.substring(n3 + 1, string2.length()).trim();
                if ((n3 = string3.indexOf(58)) < 0) {
                    if (string3.equalsIgnoreCase("true") || string3.equalsIgnoreCase("false")) {
                        ddr2.twr = Boolean.parseBoolean(string3);
                    } else {
                        ddr2.gjm = this.aih(string3);
                    }
                } else {
                    String string4 = string3.substring(0, n3);
                    ddr2.gjm = this.aih(string4);
                    String string5 = string3.substring(n3 + 1, string3.length());
                    n = bkm.cjl(string5);
                    if (n == 0) {
                        ddr2.twr = Boolean.parseBoolean(string5);
                    }
                }
            }
            if (((String)object).startsWith("*")) {
                object = ((String)object).replace("*", "");
                if (ddr2.gjm > 0) {
                    this.ksi.aaa((String)object, ddr2.gjm, arrayList);
                    continue;
                }
                this.ksi.aab((String)object, arrayList);
                continue;
            }
            if (!((String)object).startsWith("r_")) {
                object = "r_" + (String)object;
            }
            ddr2.ResourceType = this.ResourceTree.arm((String)object);
            if (ddr2.ResourceType <= 0) {
                nhv.aav(5, "SFChatProxyUtil", "createEquipmentItems() ResourceName '" + (String)object + "' is invalid.");
                continue;
            }
            int n4 = arrayList.size();
            this.ksi.aaa(ddr2.ResourceType, ddr2.gjm, ddr2.twr, (List)arrayList);
            if (n <= 0) continue;
            bkm.aaf(arrayList, n4, n);
        }
        return arrayList;
    }

    private int aih(String string) {
        try {
            int n = Integer.parseInt(string);
            if (n < 0) {
                nhv.aav(5, "SFChatProxyUtil", "parseQuantityString() QuantityString '" + string + "' is invalid.");
                return 0;
            }
            return n;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyUtil", "parseQuantityString() " + String.valueOf(numberFormatException));
            return 0;
        }
    }
}

