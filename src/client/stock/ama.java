// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ama {
    private static final dep ewf = new dep(true);
    public static final long ewg = 0xFFFFFFFFFFFFL;
    private static final int[] ewh = new int[]{SFResourceConstants.ugd, SFResourceConstants.uge, SFResourceConstants.ugf, SFResourceConstants.ugg, SFResourceConstants.ugh, SFResourceConstants.ugi, SFResourceConstants.ugm, SFResourceConstants.ugn, SFResourceConstants.ugt, SFResourceConstants.ugu, SFResourceConstants.ugv, SFResourceConstants.ugw};
    private static final float ewi = 65.0f;
    private static final float ewj = 0.5f;
    private static final float ewk = 25.0f;

    private static void aaa(cdi cdi2, cdi cdi3, ekm ekm2) {
        SFPhysicalObject sFPhysicalObject;
        if (cdi2 == null || cdi2.getGUID() == null || ekm2 == null) {
            return;
        }
        SFPhysicalObject sFPhysicalObject2 = ewf.aas(cdi2.getResourceType(), true);
        if (sFPhysicalObject2 == null) {
            return;
        }
        sFPhysicalObject2.setGUID(cdi2.getGUID());
        if (cdi2.byd() > 1) {
            sFPhysicalObject2.bho(cdi2.byd());
            sFPhysicalObject2.gwj();
        }
        SFPhysicalObject sFPhysicalObject3 = sFPhysicalObject = cdi3 != null ? (SFPhysicalObject)ekm2.aad(cdi3.getGUID()) : null;
        if (sFPhysicalObject != null) {
            Map map2 = sFPhysicalObject.gvx().anq();
            Map map3 = sFPhysicalObject2.gvx().anq();
            for (Map.Entry entry : map2.entrySet()) {
                afm afm2 = (afm)entry.getValue();
                if (afm2 == null || afm2.getType() == 1104) continue;
                afm afm3 = (afm)map3.get(afm2.getType());
                if (afm3 == null) {
                    afm afm4 = afm2.anj();
                    if (afm4 == null) continue;
                    sFPhysicalObject2.gvx().aab(afm4);
                    continue;
                }
                afm3.aae(afm2.anl());
            }
        }
        ekm2.aaa(sFPhysicalObject2);
    }

    private static void aaa(cdi cdi2, cdi cdi3) {
        if (cdi2 == null || cdi3 == null) {
            return;
        }
        List list = cdi2.fof();
        if (list == null) {
            return;
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            afm afm2;
            afm afm3 = (afm)list.get(i);
            if (afm3 == null || (afm2 = afm3.anj()) == null) continue;
            cdi3.aag(afm2);
        }
    }

    private static void aaa(cem cem2, List list) {
        if (cem2 == null) {
            return;
        }
        List list2 = cem2.frv();
        if (list2 == null) {
            return;
        }
        for (cem cem3 : list2) {
            ceh ceh2;
            if (cem3 == null || !((ceh2 = cem3.frw()) instanceof cdi)) continue;
            list.add((cdi)ceh2);
        }
    }

    private static List aaa(cec cec2, SFGUID sFGUID) {
        return ama.aaa(cec2, sFGUID, null, null);
    }

    private static List aaa(cec cec2, SFGUID sFGUID, long[] lArray, long[] lArray2) {
        Set set2 = ama.aaa(lArray);
        Set set3 = ama.aaa(lArray2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ama.aaa(cec2.fqg(), sFGUID, set2, set3, false, arrayList, arrayList2);
        if (arrayList.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(arrayList.size() + arrayList2.size());
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    private static Set aaa(long[] lArray) {
        if (lArray == null || lArray.length == 0) {
            return Collections.emptySet();
        }
        HashSet<Long> hashSet = new HashSet<Long>(lArray.length * 2);
        for (long l : lArray) {
            long l2 = l & 0xFFFFFFFFFFFFL;
            if (l2 == 0L) continue;
            hashSet.add(l2);
        }
        return hashSet;
    }

    private static Set aaa(long[] lArray, long[] lArray2) {
        HashSet hashSet = new HashSet();
        hashSet.addAll(ama.aaa(lArray));
        hashSet.addAll(ama.aaa(lArray2));
        return hashSet;
    }

    private static void aaa(List list, SFGUID sFGUID, Set set2, Set set3, boolean bl, List list2, List list3) {
        if (list == null) {
            return;
        }
        for (cdi cdi2 : list) {
            List list4;
            cem cem2;
            long l;
            if (cdi2 == null || sFGUID != null && sFGUID.equals(cdi2.getGUID())) continue;
            SFGUID sFGUID2 = cdi2.getGUID();
            long l2 = l = sFGUID2 != null ? sFGUID2.getGUID() & 0xFFFFFFFFFFFFL : 0L;
            if (l != 0L && set3.contains(l)) continue;
            boolean bl2 = bl || l != 0L && set2.contains(l);
            (bl2 ? list2 : list3).add(cdi2);
            if (!cdi2.fnx() || (cem2 = cdi2.fqo()) == null || (list4 = cem2.frv()) == null) continue;
            ArrayList<cdi> arrayList = new ArrayList<cdi>();
            for (cem cem3 : list4) {
                if (cem3 == null || !(cem3.frw() instanceof cdi)) continue;
                arrayList.add((cdi)cem3.frw());
            }
            ama.aaa(arrayList, sFGUID, set2, set3, bl2, list2, list3);
        }
    }

    private static cdx aac(aiq aiq2) {
        if (aiq2 == null) {
            return null;
        }
        cux cux2 = aiq2.axi();
        if (cux2 == null || cux2.hag() == null) {
            return null;
        }
        return (cdx)cux2.hag().fgb();
    }

    private static cec aaa(SFSessionObjectPlayer sFSessionObjectPlayer) {
        if (sFSessionObjectPlayer == null || sFSessionObjectPlayer.bet() == null || sFSessionObjectPlayer.bet().hag() == null) {
            return null;
        }
        return (cec)sFSessionObjectPlayer.bet().hag().fgb();
    }

    private static cec aab(SFSessionObjectPlayer sFSessionObjectPlayer) {
        if (sFSessionObjectPlayer == null || sFSessionObjectPlayer.beu() == null || sFSessionObjectPlayer.beu().hag() == null) {
            return null;
        }
        return (cec)sFSessionObjectPlayer.beu().hag().fgb();
    }

    private static boolean abg(float f) {
        return Math.abs(f - 65.0f) < 0.5f;
    }

    private static int ail(int n) {
        if (n <= 0) {
            return 0;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return 0;
        }
        for (int n2 : ewh) {
            if (n2 <= 0 || !sFListItemTree.adz(n, n2)) continue;
            return n2;
        }
        return 0;
    }

    private static int[] aim(int n) {
        int n2;
        if (n <= 0) {
            return new int[0];
        }
        int n3 = ama.ail(n);
        if (n3 <= 0) {
            return new int[0];
        }
        float f = SFResourceConstants.bsk(n);
        if (ama.abg(f)) {
            return new int[0];
        }
        float f2 = SFResourceConstants.adw(n, 624);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.dxj(n3);
        if (ngx2 == null) {
            return new int[0];
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (ngx ngx3 : sFListItemTree.aaa(ngx2, true, false)) {
            float f3;
            if (ngx3 == null || (n2 = ngx3.getType()) <= 0 || n2 == n || ama.abg(f3 = SFResourceConstants.bsk(n2)) || Float.compare(f3, f) != 0) continue;
            float f4 = SFResourceConstants.adw(n2, 624);
            if (f2 > 0.0f && f4 > 0.0f && Float.compare(f4, f2) != 0) continue;
            arrayList.add(n2);
        }
        Object object = new int[arrayList.size()];
        n2 = arrayList.size();
        for (int i = 0; i < n2; ++i) {
            object[i] = (Integer)arrayList.get(i);
        }
        return object;
    }

    private static int[] aaa(cet cet2) {
        if (cet2 == null || !cet2.ftk()) {
            return new int[0];
        }
        return ama.aim(cet2.getResourceType());
    }

    private static boolean aab(int[] nArray, int n) {
        if (nArray == null) {
            return false;
        }
        for (int n2 : nArray) {
            if (n2 != n) continue;
            return true;
        }
        return false;
    }

    private static cet aaa(cet cet2, int n) {
        cet cet3 = new cet(n, cet2.byd(), cet2.ftb());
        cet3.bcw(cet2.ftc());
        cet3.aho(cet2.ftd());
        cet3.ahp(cet2.fte());
        cet3.bcx(cet2.ftf());
        cet3.ahq(cet2.ftg());
        cet3.ahr(cet2.fth());
        cet3.ahs(cet2.fti());
        cet3.aht(cet2.ftj());
        cet3.alq(cet2.ftk());
        return cet3;
    }

    private static int aaa(aiq aiq2, cec cec2, cet cet2, int[] nArray) {
        cew cew2;
        if (cec2 == null || cet2 == null || nArray == null || nArray.length == 0) {
            return 0;
        }
        int n = cet2.ftb();
        int n2 = 0;
        ArrayList arrayList = new ArrayList(ama.aaa(cec2, null));
        cew cew3 = cew2 = cec2.fmi() != null ? cec2.fmi().frg() : null;
        if (cew2 != null) {
            ama.aaa(cew2.fqo(), arrayList);
        }
        for (cdi cdi2 : arrayList) {
            cet cet3;
            int n3;
            if (cdi2 == null || !ama.aab(nArray, n3 = cdi2.getResourceType()) || n != 0 && cdi2.fnm() != n || !ama.aaa(aiq2, cdi2, cet3 = ama.aaa(cet2, n3)) || !ama.aaa(cdi2, cet3)) continue;
            n2 += cdi2.byd();
        }
        return n2;
    }

    public static fzr[] aaa(aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, cer cer2, boolean bl, boolean bl2, String string) {
        return ama.aaa(aiq2, sFSessionObjectPlayer, cer2, bl, bl2, string, null, null);
    }

    public static fzr[] aaa(aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, cer cer2, boolean bl, boolean bl2, String string, long[] lArray, long[] lArray2) {
        ArrayList<fzr> arrayList = new ArrayList<fzr>();
        if (cer2 == null || cer2.isEmpty()) {
            return new fzr[0];
        }
        cdx cdx2 = ama.aac(aiq2);
        cec cec2 = ama.aaa(sFSessionObjectPlayer);
        if (cdx2 == null || cec2 == null) {
            return new fzr[0];
        }
        cec cec3 = ama.aab(sFSessionObjectPlayer);
        SFGUID sFGUID = null;
        if (bl2 && (sFGUID = ama.aaa(cec2, cec3, cdx2, string, ama.aaa(lArray, lArray2))) == null && aiq2 != null) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsln);
        }
        for (cet cet2 : cer2.fst()) {
            int n;
            int[] nArray;
            int n2;
            if (cet2 == null) continue;
            int n3 = cet2.getResourceType();
            int n4 = cet2.byd();
            if (n3 <= 0 || n4 <= 0) continue;
            int n5 = ama.aab(aiq2, cdx2, cet2);
            int n6 = n4 - n5;
            if (n6 <= 0) {
                arrayList.add(new fzr(n3, n4, n4));
                continue;
            }
            int n7 = ama.aaa(aiq2, cec2, (cec)cdx2, sFGUID, cet2, n6, false, lArray, lArray2);
            if (n7 < n6 && cec3 != null) {
                n7 += ama.aaa(aiq2, cec3, (cec)cdx2, sFGUID, cet2, n6 - n7, false, lArray, lArray2);
            }
            int n8 = n2 = (nArray = ama.aaa(cet2)).length > 0 ? ama.aaa(aiq2, (cec)cdx2, cet2, nArray) : 0;
            if (nArray.length > 0 && n7 < n6) {
                n = n6 - n7 - n2;
                for (int n9 : nArray) {
                    if (n <= 0) break;
                    cet cet3 = ama.aaa(cet2, n9);
                    int n10 = ama.aaa(aiq2, cec2, (cec)cdx2, sFGUID, cet3, n, false, lArray, lArray2);
                    if (n10 < n && cec3 != null) {
                        n10 += ama.aaa(aiq2, cec3, (cec)cdx2, sFGUID, cet3, n - n10, false, lArray, lArray2);
                    }
                    n -= n10;
                    n7 += n10;
                }
            }
            if (n7 < n6 && bl && (n7 += ama.aaa(aiq2, cec2, (cec)cdx2, sFGUID, cet2, n = n6 - n7, true, lArray, lArray2)) < n6 && cec3 != null) {
                n7 += ama.aaa(aiq2, cec3, (cec)cdx2, sFGUID, cet2, n6 - n7, true, lArray, lArray2);
            }
            if ((n = n5 + n7 + n2) > n4) {
                n = n4;
            }
            arrayList.add(new fzr(n3, n4, n));
        }
        return arrayList.toArray(new fzr[arrayList.size()]);
    }

    public static amd aaa(aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, long[] lArray, long[] lArray2) {
        amd amd2 = new amd();
        cdx cdx2 = ama.aac(aiq2);
        cec cec2 = ama.aaa(sFSessionObjectPlayer);
        if (cdx2 == null || cec2 == null) {
            return amd2;
        }
        cec cec3 = ama.aab(sFSessionObjectPlayer);
        cdi cdi2 = ama.aaa(cdx2);
        if (cdi2 == null || !cdi2.fnx()) {
            return amd2;
        }
        amd2.clev = cdi2.getResourceType();
        cem cem2 = cdi2.fqo();
        if (cem2 == null) {
            return amd2;
        }
        ArrayList arrayList = new ArrayList();
        ama.aab(cem2, arrayList);
        for (cdi cdi3 : arrayList) {
            int n;
            if (cdi3 == null || (n = cdi3.byd()) <= 0) continue;
            if (cdi3.getResourceType() == SFResourceConstants.ukv) {
                if (!cdx2.fmj().aso(cdi3.getGUID())) continue;
                cdx2.abf(cdi3);
                if (cdx2.ase(cdi3.getGUID()) != null) continue;
                amd2.cler += n;
                continue;
            }
            if (ama.acr(cdi3)) continue;
            int n2 = ama.aaa(cdx2, cec2, cec3, cdi3, lArray, lArray2);
            int n3 = n - n2;
            if (n3 > 0) {
                amd2.ewq += n3;
            }
            if (n2 <= 0) continue;
            amd2.ewr += n2;
        }
        ama.aaa(cdi2, cdx2, cec2, cec3, lArray, lArray2, amd2);
        return amd2;
    }

    private static void aaa(cdi cdi2, cdx cdx2, cec cec2, cec cec3, long[] lArray, long[] lArray2, amd amd2) {
        if (cdi2 == null) {
            return;
        }
        cem cem2 = cdi2.fqo();
        if (cem2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ama.aaa(cem2, arrayList);
        for (cdi cdi3 : arrayList) {
            int n;
            if (cdi3 == null || !cdi3.fnx()) continue;
            ama.aaa(cdi3, cdx2, cec2, cec3, lArray, lArray2, amd2);
            cem cem3 = cdi3.fqo();
            if (cem3 != null && cem3.frx() || (n = cdi3.byd()) <= 0) continue;
            int n2 = ama.aaa(cdx2, cec2, cec3, cdi3, lArray, lArray2);
            int n3 = n - n2;
            if (n3 > 0) {
                amd2.ewq += n3;
            }
            if (n2 <= 0) continue;
            amd2.ewr += n2;
        }
    }

    private static boolean acr(cdi cdi2) {
        int n = cdi2.getResourceType();
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vfy)) {
            return true;
        }
        if (SFResourceConstants.erl(n)) {
            return false;
        }
        if (SFResourceConstants.bup(n)) {
            return true;
        }
        String string = cdi2.adm(4100);
        return SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE.name().equalsIgnoreCase(string);
    }

    private static void aab(cem cem2, List list) {
        if (cem2 == null) {
            return;
        }
        List list2 = cem2.frv();
        if (list2 == null) {
            return;
        }
        for (cem cem3 : list2) {
            ceh ceh2;
            if (cem3 == null || !((ceh2 = cem3.frw()) instanceof cdi)) continue;
            cdi cdi2 = (cdi)ceh2;
            if (cdi2.fnx()) {
                ama.aab(cem3, list);
                continue;
            }
            list.add(cdi2);
        }
    }

    private static cdi aaa(cdx cdx2) {
        if (cdx2 == null || cdx2.fmi() == null) {
            return null;
        }
        cew cew2 = cdx2.fmi().frg();
        if (cew2 == null || cew2.fqo() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ama.aaa(cew2.fqo(), arrayList);
        for (cdi cdi2 : arrayList) {
            if (cdi2 == null || cdi2.fnn() != SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG) continue;
            return cdi2;
        }
        return null;
    }

    public static ame aaa(aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, cer cer2, String string, long[] lArray, long[] lArray2) {
        ame ame2 = new ame();
        if (cer2 == null || cer2.isEmpty()) {
            return ame2;
        }
        cdx cdx2 = ama.aac(aiq2);
        cec cec2 = ama.aaa(sFSessionObjectPlayer);
        if (cdx2 == null || cec2 == null) {
            return ame2;
        }
        cec cec3 = ama.aab(sFSessionObjectPlayer);
        ArrayList<fzr> arrayList = new ArrayList<fzr>();
        int n = 0;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (cet cet2 : cer2.fst()) {
            int n2;
            int n3;
            int n4;
            int n5;
            if (cet2 == null) continue;
            int n6 = cet2.getResourceType();
            int n7 = cet2.byd();
            if (n6 <= 0 || n7 <= 0) continue;
            int n8 = ama.aab(aiq2, cdx2, cet2);
            int n9 = ama.aaa((cec)cdx2, cet2);
            int[] nArray = ama.aaa(cet2);
            int n10 = n5 = nArray.length > 0 ? ama.aaa(aiq2, (cec)cdx2, cet2, nArray) : 0;
            if (n8 < n7) {
                n4 = n7 - n8;
                n3 = ama.aaa(aiq2, cec2, (cec)cdx2, null, cet2, n4, false, lArray, lArray2);
                if (n3 < n4 && cec3 != null) {
                    n3 += ama.aaa(aiq2, cec3, (cec)cdx2, null, cet2, n4 - n3, false, lArray, lArray2);
                }
                n8 += n3;
                n9 += n3;
            }
            if (nArray.length > 0 && n8 + n5 < n7) {
                n4 = n7 - n8 - n5;
                for (int n11 : nArray) {
                    if (n4 <= 0) break;
                    cet cet3 = ama.aaa(cet2, n11);
                    n2 = ama.aaa(aiq2, cec2, (cec)cdx2, null, cet3, n4, false, lArray, lArray2);
                    if (n2 < n4 && cec3 != null) {
                        n2 += ama.aaa(aiq2, cec3, (cec)cdx2, null, cet3, n4 - n2, false, lArray, lArray2);
                    }
                    n4 -= n2;
                    n5 += n2;
                }
            }
            if ((n4 = n9 + n5) > n7) {
                int n12;
                int n11;
                int n13 = n4 - n7;
                int n14 = 0;
                if (nArray.length > 0 && n5 > 0) {
                    int[] nArray2 = nArray;
                    n11 = nArray2.length;
                    for (int i = 0; i < n11; ++i) {
                        n2 = nArray2[i];
                        if (n14 >= n13) break;
                        cet cet4 = ama.aaa(cet2, n2);
                        int n15 = n13 - n14;
                        int n16 = ama.aaa(aiq2, cdx2, cec2, cec3, cet4, n15, lArray, lArray2);
                        int n17 = n15 - n16;
                        n14 += n17;
                        n5 -= n17;
                    }
                }
                if ((n12 = n13 - n14) > 0) {
                    n11 = ama.aaa(aiq2, cdx2, cec2, cec3, cet2, n12, lArray, lArray2);
                    int n18 = n12 - n11;
                    if (n8 > (n9 -= n18)) {
                        n8 = n9;
                    }
                    n += n11;
                }
            }
            if ((n3 = n8 + n5) < n7) {
                hashSet.add(n6);
            }
            if (n3 > n7) {
                n3 = n7;
            }
            arrayList.add(new fzr(n6, n7, n3));
        }
        ama.aaa(cdx2, cer2);
        ama.aaa(aiq2, cdx2, cer2);
        ame2.ews = arrayList.toArray(new fzr[arrayList.size()]);
        ame2.ewt = n += ama.aaa(cdx2, cec2, cec3, cer2, lArray, lArray2, hashSet);
        return ame2;
    }

    private static void aaa(cdx cdx2, cer cer2) {
        if (cdx2 == null || cer2 == null) {
            return;
        }
        List list = cdx2.fqg();
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        for (cdi cdi2 : arrayList) {
            if (cdi2 == null || cdi2.dpb() || cdi2.fnx() || !ama.aaa(cdi2.fnn()) || !ama.aaa(cdi2, cer2)) continue;
            cdx2.abb(cdi2);
        }
    }

    private static boolean aaa(cdi cdi2, cec cec2, cec cec3, String string) {
        if (cdi2 == null) {
            return false;
        }
        if (cec2 != null && cec2.abg(cdi2)) {
            return true;
        }
        if (cec3 != null && cec3 != cec2 && cec3.abg(cdi2)) {
            nhv.aav(3, "SFLoadoutHandler", "Item recovered to fallback inventory \u00e2\u20ac\u201d " + string + " itemGUID=" + String.valueOf(cdi2.getGUID()) + " RT=" + cdi2.getResourceType() + " qty=" + cdi2.byd());
            return true;
        }
        nhv.aav(5, "SFLoadoutHandler", "CRITICAL ITEM LOSS \u00e2\u20ac\u201d " + string + " itemGUID=" + String.valueOf(cdi2.getGUID()) + " RT=" + cdi2.getResourceType() + " qty=" + cdi2.byd() + " grade=" + cdi2.fnm() + " \u00e2\u20ac\u201d GM RECOVERY NEEDED");
        return false;
    }

    private static void aaa(aiq aiq2, cdx cdx2, cer cer2) {
        if (aiq2 == null || cdx2 == null || cer2 == null) {
            return;
        }
        ArrayList<nlg> arrayList = new ArrayList<nlg>();
        for (cet object : cer2.fst()) {
            int[] nArray;
            int n;
            if (object == null) continue;
            int n2 = object.getResourceType();
            int n3 = object.byd();
            if (n2 <= 0 || n3 <= 0) continue;
            int n4 = ama.aab(aiq2, cdx2, object);
            int n5 = n4 + (n = (nArray = ama.aaa(object)).length > 0 ? ama.aaa(aiq2, (cec)cdx2, object, nArray) : 0);
            if (n5 < n3) {
                int n6 = n3 - n5;
                arrayList.add(nfb.bslo.aad(new nls(n6), new nly(ama.ain(n2))));
            }
            for (cdi cdi2 : ama.aaa(aiq2, (cec)cdx2, object)) {
                float f = ama.aac(cdi2);
                if (!(f >= 0.0f) || !(f < 25.0f)) continue;
                arrayList.add(nfb.bslp.aad(new nly(ama.ain(n2)), new nls((int)f)));
            }
        }
        for (nlg nlg2 : arrayList) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nlg2);
        }
    }

    private static List aaa(aiq aiq2, cec cec2, cet cet2) {
        cew cew2;
        ArrayList<cdi> arrayList = new ArrayList<cdi>();
        if (cec2 == null || cet2 == null) {
            return arrayList;
        }
        int n = cet2.getResourceType();
        int n2 = cet2.ftb();
        ArrayList arrayList2 = new ArrayList(ama.aaa(cec2, null));
        cew cew3 = cew2 = cec2.fmi() != null ? cec2.fmi().frg() : null;
        if (cew2 != null) {
            ama.aaa(cew2.fqo(), arrayList2);
        }
        for (cdi cdi2 : arrayList2) {
            if (cdi2 == null || cdi2.getResourceType() != n || n2 != 0 && cdi2.fnm() != n2 || !ama.aaa(aiq2, cdi2, cet2) || !ama.aaa(cdi2, cet2)) continue;
            arrayList.add(cdi2);
        }
        return arrayList;
    }

    private static float aac(cdi cdi2) {
        if (cdi2 == null || cdi2.fnz()) {
            return -1.0f;
        }
        afu afu2 = (afu)cdi2.acx(1232);
        afu afu3 = (afu)cdi2.acx(1234);
        if (afu2 == null || afu3 == null) {
            return -1.0f;
        }
        float f = afu3.aom();
        if (f <= 0.0f) {
            return -1.0f;
        }
        return afu2.aom() / f * 100.0f;
    }

    private static String ain(int n) {
        String string;
        nlg nlg2;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null) {
            return "type " + n;
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        if (ngx2 != null && (nlg2 = ngx2.getNameUtterance()) != null && (string = nlg2.fjh()) != null && string.length() > 0) {
            return string;
        }
        return SFResourceConstants.aam(n, sFListItemTree.dww(n));
    }

    private static int aaa(cdx cdx2, cec cec2, cec cec3, cer cer2, long[] lArray, long[] lArray2, Set set2) {
        ArrayList arrayList;
        cew cew2;
        int n = 0;
        cew cew3 = cew2 = cdx2.fmi() != null ? cdx2.fmi().frg() : null;
        if (cew2 != null && cew2.fqo() != null) {
            arrayList = new ArrayList();
            ama.aaa(cew2.fqo(), arrayList);
            for (cdi cdi2 : arrayList) {
                if (cdi2 == null || !ama.aaa(cdi2.fnn()) || ama.aaa(cdi2, cer2) || set2 != null && set2.contains(cdi2.getResourceType())) continue;
                cdx2.aba(cdi2);
            }
        }
        arrayList = new ArrayList(ama.aaa((cec)cdx2, null));
        for (cdi cdi2 : arrayList) {
            if (cdi2 == null || cdi2.dpb() || cdi2.fnx() || SFResourceConstants.bue(cdi2.getResourceType()) || SFResourceConstants.buf(cdi2.getResourceType()) || ama.aaa(cdi2, cer2) || set2 != null && set2.contains(cdi2.getResourceType())) continue;
            int n2 = ama.aaa(cdx2, cec2, cec3, cdi2, lArray, lArray2);
            n += n2;
        }
        return n;
    }

    private static boolean aaa(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes == null) {
            return false;
        }
        for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes2 : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
            if (sFPaperdollConstants$LayerTypes2 != sFPaperdollConstants$LayerTypes) continue;
            return true;
        }
        return false;
    }

    private static boolean aaa(cdi cdi2, cer cer2) {
        if (cdi2 == null || cer2 == null) {
            return false;
        }
        int n = cdi2.getResourceType();
        for (cet cet2 : cer2.fst()) {
            int n2;
            int[] nArray;
            boolean bl;
            if (cet2 == null) continue;
            int n3 = cet2.getResourceType();
            boolean bl2 = bl = n == n3;
            if (!bl && cet2.ftk() && ama.aab(nArray = ama.aaa(cet2), n)) {
                bl = true;
            }
            if (!bl || (n2 = cet2.ftb()) != 0 && cdi2.fnm() != n2) continue;
            return true;
        }
        return false;
    }

    private static boolean aaa(cec cec2, cdi cdi2, cec cec3, cdi cdi3, int n) {
        if (!cec2.aaj(cdi2, n)) {
            return false;
        }
        if (cec3.abk(cdi3.getGUID(), n)) {
            return true;
        }
        if (!cec2.abk(cdi2.getGUID(), n)) {
            nhv.aav(5, "SFLoadoutHandler", "mergeIntoStack() the source stack " + String.valueOf(cdi3.getGUID()) + " refused the take and the credit of " + n + " on stack " + String.valueOf(cdi2.getGUID()) + " could not be undone - the stack is DUPLICATED");
        }
        return false;
    }

    private static int aaa(cdx cdx2, cec cec2, cec cec3, cdi cdi2, long[] lArray, long[] lArray2) {
        if (cdi2 == null || cdx2 == null || cec2 == null) {
            return 0;
        }
        int n = cdi2.byd();
        if (n <= 0) {
            return 0;
        }
        if (!cdx2.fmj().aso(cdi2.getGUID())) {
            return n;
        }
        int n2 = cdi2.getResourceType();
        int n3 = cdi2.fnm();
        ekm ekm2 = cdx2.getMessageDelegator();
        amc amc2 = ama.aaa(cec2, cec3, n2, n3, cdi2.fnz(), ama.act(cdi2), lArray, lArray2);
        if (amc2 == null) {
            return n;
        }
        if (cdi2.fnz() && amc2.ewo != null) {
            if (ama.aaa(amc2.ewn, amc2.ewo, (cec)cdx2, cdi2, n)) {
                return 0;
            }
            nhv.aav(5, "SFLoadoutHandler", "pushSingleItemToBank() merge/decrease failed for resourceType=" + n2);
            return n;
        }
        if (cdx2.abi(cdi2)) {
            boolean bl;
            cdi2.fod();
            if (amc2.ewp != null) {
                ceo ceo2 = new ceo();
                ceo2.orf = cdi2;
                bl = amc2.ewn.aaa(ceo2, amc2.ewp, false);
            } else {
                bl = amc2.ewn.abg(cdi2);
            }
            if (bl) {
                return 0;
            }
            ama.aaa(cdi2, (cec)cdx2, amc2.ewn, "pushSingleItemToBank: bank add failed, restoring");
            if (ekm2 != null) {
                // empty if block
            }
        }
        return n;
    }

    private static SFGUID aaa(cec cec2, cec cec3, cdx cdx2, String string, Set set2) {
        SFGUID sFGUID = ama.aaa(cec2, cdx2, string, set2);
        if (sFGUID != null) {
            return sFGUID;
        }
        if (cec3 != null) {
            sFGUID = ama.aaa(cec3, cdx2, string, set2);
        }
        return sFGUID;
    }

    private static SFGUID aaa(cec cec2, cdx cdx2, String string, Set set2) {
        List list = ama.aaa(cec2, set2);
        for (cdi cdi2 : list) {
            if (!cec2.abi(cdi2)) continue;
            if (string != null && !string.isEmpty()) {
                agi agi2 = new agi();
                agi2.setType(10368);
                agi2.ach(string);
                cdi2.aag(agi2);
            }
            if (!cdx2.abg(cdi2)) {
                if (string != null && !string.isEmpty()) {
                    cdi2.acy(10368);
                }
                ama.aaa(cdi2, cec2, cdx2, "tryMoveOneEmptyBagToBackpack: backpack add failed, restoring");
                continue;
            }
            if (string != null && !string.isEmpty()) {
                cdx2.aaa(cdi2, string);
            }
            return cdi2.getGUID();
        }
        return null;
    }

    public static int[] aaa(aiq aiq2, cet cet2, Set set2) {
        cew cew2;
        int[] nArray = new int[4];
        if (aiq2 == null || cet2 == null) {
            return nArray;
        }
        cdx cdx2 = ama.aac(aiq2);
        if (cdx2 == null) {
            return nArray;
        }
        ArrayList arrayList = new ArrayList(ama.aaa((cec)cdx2, null));
        cew cew3 = cew2 = cdx2.fmi() != null ? cdx2.fmi().frg() : null;
        if (cew2 != null) {
            ama.aaa(cew2.fqo(), arrayList);
        }
        int n = cet2.getResourceType();
        int n2 = cet2.ftb();
        int n3 = cet2.ftc();
        int n4 = cet2.ftf();
        for (cdi cdi2 : arrayList) {
            if (cdi2 == null) continue;
            int n5 = cdi2.getResourceType();
            if ((n3 > 0 || n4 > 0) && set2 != null && set2.contains(n5)) {
                if (n3 > 0 && ama.aaa(aiq2, cdi2, n3, cet2.ftd(), cet2.fte())) {
                    nArray[2] = nArray[2] + cdi2.byd();
                }
                if (n4 <= 0 || !ama.aaa(aiq2, cdi2, n4, cet2.ftg(), cet2.fth())) continue;
                nArray[3] = nArray[3] + cdi2.byd();
                continue;
            }
            if (n5 != n || n2 != 0 && cdi2.fnm() != n2 || !ama.aaa(cdi2, cet2)) continue;
            int n6 = cdi2.byd();
            nArray[0] = nArray[0] + n6;
            if (!ama.aaa(aiq2, cdi2, cet2)) continue;
            nArray[1] = nArray[1] + n6;
        }
        return nArray;
    }

    private static boolean aaa(aiq aiq2, cdi cdi2, int n, float f, float f2) {
        Object object;
        Object object2;
        if (cdi2 == null || n <= 0) {
            return false;
        }
        aft aft2 = null;
        aft aft3 = null;
        if (aiq2 != null && cdi2.getGUID() != null && aiq2.getMessageDelegator() != null && (object2 = aiq2.getMessageDelegator().aad(cdi2.getGUID())) instanceof SFPhysicalObject) {
            object = (SFPhysicalObject)object2;
            aft2 = (aft)((SFPhysicalObject)object).gvx().acx(1600);
            aft3 = (aft)((SFPhysicalObject)object).gvx().acx(1584);
        }
        if (aft2 == null) {
            aft2 = (aft)cdi2.acx(1600);
        }
        if (aft3 == null) {
            aft3 = (aft)cdi2.acx(1584);
        }
        object2 = null;
        if (aft2 != null && aft2.aoc() == n) {
            object2 = aft2;
        } else if (aft3 != null && aft3.aoc() == n) {
            object2 = aft3;
        }
        if (object2 == null) {
            return false;
        }
        if (f <= 0.0f && f2 <= 0.0f) {
            return true;
        }
        object = (azm)SFGamelogicInfo.scf().get(n);
        if (object == null) {
            return true;
        }
        float f3 = ((azm)object).getEnchantmentMagnitude();
        if (f3 <= 0.0f) {
            return true;
        }
        float f4 = ((aft)object2).aog();
        float f5 = f4 * 10.0f / f3;
        float f6 = f > 0.0f ? SFEnchantmentConstants.acg(f) : 0.0f;
        float f7 = f2 > 0.0f ? SFEnchantmentConstants.acg(f2) : 0.0f;
        float f8 = 0.3f;
        if (f6 > 0.0f && f5 < f6 - 0.3f) {
            return false;
        }
        return !(f7 > 0.0f) || !(f5 > f7 + 0.3f);
    }

    private static int aab(aiq aiq2, cec cec2, cet cet2) {
        cew cew2;
        if (cec2 == null || cet2 == null) {
            return 0;
        }
        int n = cet2.getResourceType();
        int n2 = cet2.ftb();
        int n3 = 0;
        ArrayList arrayList = new ArrayList(ama.aaa(cec2, null));
        cew cew3 = cew2 = cec2.fmi() != null ? cec2.fmi().frg() : null;
        if (cew2 != null) {
            ama.aaa(cew2.fqo(), arrayList);
        }
        for (cdi cdi2 : arrayList) {
            if (cdi2 == null || cdi2.getResourceType() != n || n2 != 0 && cdi2.fnm() != n2 || !ama.aaa(aiq2, cdi2, cet2) || !ama.aaa(cdi2, cet2)) continue;
            n3 += cdi2.byd();
        }
        return n3;
    }

    private static int aaa(cec cec2, cet cet2) {
        cew cew2;
        if (cec2 == null || cet2 == null) {
            return 0;
        }
        int n = cet2.getResourceType();
        int n2 = cet2.ftb();
        int n3 = 0;
        ArrayList arrayList = new ArrayList(ama.aaa(cec2, null));
        cew cew3 = cew2 = cec2.fmi() != null ? cec2.fmi().frg() : null;
        if (cew2 != null) {
            ama.aaa(cew2.fqo(), arrayList);
        }
        for (cdi cdi2 : arrayList) {
            if (cdi2 == null || cdi2.getResourceType() != n || n2 != 0 && cdi2.fnm() != n2) continue;
            n3 += cdi2.byd();
        }
        return n3;
    }

    static boolean aaa(cdi cdi2, cet cet2) {
        float f = cet2.fti();
        float f2 = cet2.ftj();
        if (f <= 0.0f && f2 <= 0.0f || cdi2.fnz()) {
            return true;
        }
        afu afu2 = (afu)cdi2.acx(1232);
        afu afu3 = (afu)cdi2.acx(1234);
        if (afu2 == null || afu3 == null) {
            return true;
        }
        float f3 = afu3.aom();
        if (f3 <= 0.0f) {
            return true;
        }
        float f4 = afu2.aom() / f3 * 100.0f;
        if (f > 0.0f && f4 < f) {
            return false;
        }
        return !(f2 > 0.0f) || !(f4 > f2);
    }

    private static aft aaa(aiq aiq2, cdi cdi2, int n) {
        aft aft2;
        SFObject sFObject;
        if (cdi2 == null) {
            return null;
        }
        if (aiq2 != null && cdi2.getGUID() != null && aiq2.getMessageDelegator() != null && (sFObject = aiq2.getMessageDelegator().aad(cdi2.getGUID())) instanceof SFPhysicalObject && (aft2 = (aft)((SFPhysicalObject)sFObject).gvx().acx(n)) != null) {
            return aft2;
        }
        return (aft)cdi2.acx(n);
    }

    static boolean aaa(aiq aiq2, cdi cdi2, cet cet2) {
        int n = cet2.ftc();
        if (n == -1) {
            return true;
        }
        aft aft2 = ama.aaa(aiq2, cdi2, 1600);
        aft aft3 = ama.aaa(aiq2, cdi2, 1584);
        if (n == 0) {
            return aft2 == null && aft3 == null;
        }
        aft aft4 = null;
        aft aft5 = null;
        if (aft2 != null && aft2.aoc() == n) {
            aft4 = aft2;
            aft5 = aft3;
        } else if (aft3 != null && aft3.aoc() == n) {
            aft4 = aft3;
            aft5 = aft2;
        }
        if (aft4 == null) {
            return false;
        }
        if (!ama.aaa(aft4, n, cet2.ftd(), cet2.fte())) {
            return false;
        }
        int n2 = cet2.ftf();
        if (n2 <= 0) {
            return true;
        }
        if (aft5 == null || aft5.aoc() != n2) {
            return false;
        }
        return ama.aaa(aft5, n2, cet2.ftg(), cet2.fth());
    }

    private static boolean aaa(aft aft2, int n, float f, float f2) {
        if (f <= 0.0f && f2 <= 0.0f) {
            return true;
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        if (azm2 == null) {
            return true;
        }
        float f3 = azm2.getEnchantmentMagnitude();
        if (f3 <= 0.0f) {
            return true;
        }
        float f4 = aft2.aog();
        float f5 = f4 * 10.0f / f3;
        float f6 = f > 0.0f ? SFEnchantmentConstants.acg(f) : 0.0f;
        float f7 = f2 > 0.0f ? SFEnchantmentConstants.acg(f2) : 0.0f;
        float f8 = 0.05f;
        if (f6 > 0.0f && f5 < f6 - 0.05f) {
            return false;
        }
        return !(f7 > 0.0f) || !(f5 > f7 + 0.05f);
    }

    private static int aaa(aiq aiq2, cec cec2, cec cec3, SFGUID sFGUID, cet cet2, int n, boolean bl, long[] lArray, long[] lArray2) {
        if (n <= 0 || cec2 == null || cec3 == null || cet2 == null) {
            return 0;
        }
        int n2 = cet2.getResourceType();
        int n3 = cet2.ftb();
        int n4 = 0;
        ekm ekm2 = cec3.getMessageDelegator();
        List list = ama.aaa(cec2, sFGUID, lArray, lArray2);
        for (cdi cdi2 : new ArrayList(list)) {
            boolean bl2;
            Object object;
            if (n4 >= n) break;
            if (cdi2 == null || cdi2.getResourceType() != n2 || n3 != 0 && cdi2.fnm() != n3 || !bl && !ama.aaa(aiq2, cdi2, cet2) || !bl && !ama.aaa(cdi2, cet2) || cdi2.fnx() && cdi2.fqo() != null && cdi2.fqo().frx()) continue;
            int n5 = cdi2.byd();
            int n6 = Math.min(n5, n - n4);
            if (!cec2.fmj().aso(cdi2.getGUID())) continue;
            if (cdi2.fnz() && sFGUID == null && cec3.aaf(n2, n3, n6)) {
                if (cec2.abk(cdi2.getGUID(), n6)) {
                    n4 += n6;
                    continue;
                }
                nhv.aav(5, "SFLoadoutHandler", "moveItemsFromBank() merge succeeded but bank decreaseItemQuantity failed for resourceType=" + n2 + " qty=" + n6 + " \u00e2\u20ac\u201d dest may have extra " + n6 + " items.");
            }
            if (!cdi2.fnz() || n6 >= n5) {
                if (!cec2.abi(cdi2)) continue;
                cdi2.fod();
                boolean bl3 = false;
                if (sFGUID != null) {
                    object = new ceo();
                    ((ceo)object).orf = cdi2;
                    bl3 = cec3.aaa((ceo)object, sFGUID, false);
                } else {
                    bl3 = cec3.abg(cdi2);
                }
                if (bl3) {
                    n4 += n5;
                    continue;
                }
                ama.aaa(cdi2, cec2, cec3, "moveItemsFromBank: dest add failed, restoring");
                continue;
            }
            float f = SFResourceConstants.bcp(n2);
            object = (cdi)cdi2.flo();
            if (object == null) continue;
            ama.aaa(cdi2, (cdi)object);
            ((ceh)object).ath(cec3.fqe());
            ((cdi)object).ami(0);
            ((cdi)object).fod();
            ((cdi)object).akx(n6);
            afu afu2 = new afu();
            afu2.setType(1104);
            afu2.aak(f * (float)n6);
            ((cdi)object).aag(afu2);
            ama.aaa((cdi)object, cdi2, ekm2);
            if (sFGUID != null) {
                ceo ceo2 = new ceo();
                ceo2.orf = object;
                bl2 = cec3.aaa(ceo2, sFGUID, false);
            } else {
                bl2 = cec3.abg((cdi)object);
            }
            if (!bl2) {
                if (ekm2 == null) continue;
                ekm2.aoi(((ceh)object).getGUID());
                continue;
            }
            if (cec2.abk(cdi2.getGUID(), n6)) {
                n4 += n6;
                continue;
            }
            cec3.abi((cdi)object);
            if (ekm2 == null) continue;
            ekm2.aoi(((ceh)object).getGUID());
        }
        return n4;
    }

    private static int aaa(aiq aiq2, cdx cdx2, cec cec2, cec cec3, cet cet2, int n, long[] lArray, long[] lArray2) {
        Object object22;
        if (n <= 0 || cdx2 == null || cec2 == null || cet2 == null) {
            return n;
        }
        int n2 = cet2.getResourceType();
        int n3 = cet2.ftb();
        ekm ekm2 = cdx2.getMessageDelegator();
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (Object object22 : new ArrayList(ama.aaa((cec)cdx2, null))) {
            if (object22 == null || ((cdi)object22).getResourceType() != n2 || n3 != 0 && ((cdi)object22).fnm() != n3 || ((cdi)object22).dpb() || ((cdi)object22).fnx() && ((ceh)object22).fqo() != null && ((ceh)object22).fqo().frx()) continue;
            arrayList.add(object22);
        }
        cet cet3 = cet2;
        object22 = aiq2;
        Collections.sort(arrayList, new amb((aiq)object22, cet3));
        int n4 = 0;
        for (cdi cdi2 : arrayList) {
            boolean bl;
            Object object3;
            if (n4 >= n) break;
            int n5 = cdi2.byd();
            int n6 = Math.min(n5, n - n4);
            if (!cdx2.fmj().aso(cdi2.getGUID())) continue;
            amc amc2 = ama.aaa(cec2, cec3, n2, n3, cdi2.fnz(), ama.act(cdi2), lArray, lArray2);
            if (amc2 == null) break;
            if (cdi2.fnz() && amc2.ewo != null) {
                if (ama.aaa(amc2.ewn, amc2.ewo, (cec)cdx2, cdi2, n6)) {
                    n4 += n6;
                    continue;
                }
                nhv.aav(5, "SFLoadoutHandler", "pushItemsToBank() merge/decrease failed for resourceType=" + n2);
            }
            cec cec4 = amc2.ewn;
            if (!cdi2.fnz() || n6 >= n5) {
                if (!cdx2.abi(cdi2)) continue;
                cdi2.fod();
                boolean bl2 = false;
                if (amc2.ewp != null) {
                    object3 = new ceo();
                    ((ceo)object3).orf = cdi2;
                    bl2 = cec4.aaa((ceo)object3, amc2.ewp, false);
                } else {
                    bl2 = cec4.abg(cdi2);
                }
                if (bl2) {
                    n4 += n5;
                    continue;
                }
                ama.aaa(cdi2, (cec)cdx2, cec3 != null ? cec3 : cec2, "pushItemsToBank: bank add failed, restoring");
                continue;
            }
            float f = SFResourceConstants.bcp(n2);
            object3 = (cdi)cdi2.flo();
            if (object3 == null) continue;
            ama.aaa(cdi2, (cdi)object3);
            ((ceh)object3).ath(cec4.fqe());
            ((cdi)object3).ami(0);
            ((cdi)object3).fod();
            ((cdi)object3).akx(n6);
            afu afu2 = new afu();
            afu2.setType(1104);
            afu2.aak(f * (float)n6);
            ((cdi)object3).aag(afu2);
            ama.aaa((cdi)object3, cdi2, ekm2);
            if (amc2.ewp != null) {
                ceo ceo2 = new ceo();
                ceo2.orf = object3;
                bl = cec4.aaa(ceo2, amc2.ewp, false);
            } else {
                bl = cec4.abg((cdi)object3);
            }
            if (bl && cdx2.abk(cdi2.getGUID(), n6)) {
                n4 += n6;
                continue;
            }
            cec4.abi((cdi)object3);
            if (ekm2 == null) continue;
            ekm2.aoi(((ceh)object3).getGUID());
        }
        return n - n4;
    }

    /*
     * WARNING - void declaration
     */
    private static amc aaa(cec cec2, cec cec3, int n, int n2, boolean bl, boolean bl2, long[] lArray, long[] lArray2) {
        Object object;
        Set set2 = ama.aaa(lArray);
        Set set3 = ama.aaa(lArray2);
        if (!set2.isEmpty()) {
            void object6;
            object = new cec[]{cec2, cec3};
            int n3 = ((cec[])object).length;
            boolean bl3 = false;
            while (object6 < n3) {
                cec cec4 = object[object6];
                if (cec4 != null) {
                    for (cdi cdi2 : ama.aaa(cec4, null)) {
                        Object object2;
                        Object object3;
                        long l;
                        if (cdi2 == null || !cdi2.fnx() || (l = (object3 = cdi2.getGUID()) != null ? ((SFGUID)object3).getGUID() & 0xFFFFFFFFFFFFL : 0L) == 0L || !set2.contains(l) || set3.contains(l)) continue;
                        if (bl && (object2 = ama.aaa(cdi2, n, n2, bl2)) != null) {
                            amc amc2 = new amc();
                            amc2.ewn = cec4;
                            amc2.ewo = object2;
                            amc2.ewp = object3;
                            return amc2;
                        }
                        object2 = new amc();
                        ((amc)object2).ewn = cec4;
                        ((amc)object2).ewo = null;
                        ((amc)object2).ewp = object3;
                        return object2;
                    }
                }
                ++object6;
            }
        }
        if (bl) {
            object = null;
            cec object5 = null;
            for (cec cec5 : new cec[]{cec2, cec3}) {
                if (cec5 == null) continue;
                for (cdi cdi3 : ama.aaa(cec5, null, null, lArray2)) {
                    if (cdi3 == null || !cdi3.fnz() || cdi3.getResourceType() != n || n2 != 0 && cdi3.fnm() != n2 || ama.act(cdi3) != bl2 || object != null && cdi3.byd() <= ((cdi)object).byd()) continue;
                    object = cdi3;
                    object5 = cec5;
                }
            }
            if (object != null) {
                amc amc3 = new amc();
                amc3.ewn = object5;
                amc3.ewo = object;
                amc3.ewp = null;
                return amc3;
            }
        }
        if (cec2 != null) {
            object = new amc();
            ((amc)object).ewn = cec2;
            ((amc)object).ewo = null;
            ((amc)object).ewp = null;
            return object;
        }
        return null;
    }

    private static float aaa(aft aft2, int n) {
        if (aft2 == null || n <= 0) {
            return 0.0f;
        }
        if (aft2.aoc() != n) {
            return 0.0f;
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        if (azm2 == null) {
            return 0.0f;
        }
        float f = azm2.getEnchantmentMagnitude();
        if (f <= 0.0f) {
            return 0.0f;
        }
        float f2 = aft2.aog() * 10.0f / f;
        return SFEnchantmentConstants.ach(f2);
    }

    private static cet aad(cdi cdi2) {
        if (cdi2 == null) {
            return null;
        }
        if (cdi2.dpb()) {
            return null;
        }
        cet cet2 = new cet(cdi2.getResourceType(), cdi2.byd(), cdi2.fnm());
        aft aft2 = (aft)cdi2.acx(1600);
        aft aft3 = (aft)cdi2.acx(1584);
        if (aft2 == null && aft3 == null) {
            cet2.bcw(0);
            return cet2;
        }
        aft aft4 = aft2;
        aft aft5 = aft3;
        if (aft4 == null || aft5 != null && aft5.aoc() < aft4.aoc()) {
            aft aft6 = aft4;
            aft4 = aft5;
            aft5 = aft6;
        }
        int n = aft4.aoc();
        float f = ama.aaa(aft4, n);
        cet2.bcw(n);
        cet2.aho(f);
        cet2.ahp(f);
        if (aft5 != null) {
            int n2 = aft5.aoc();
            float f2 = ama.aaa(aft5, n2);
            cet2.bcx(n2);
            cet2.ahq(f2);
            cet2.ahr(f2);
        }
        return cet2;
    }

    public static cet[] aae(cdi cdi2) {
        if (cdi2 == null || !cdi2.fnx()) {
            return new cet[0];
        }
        cem cem2 = cdi2.fqo();
        if (cem2 == null) {
            return new cet[0];
        }
        List list = cem2.frv();
        if (list == null) {
            return new cet[0];
        }
        ArrayList<cet> arrayList = new ArrayList<cet>();
        for (cem cem3 : list) {
            cet cet2;
            cdi cdi3;
            ceh ceh2;
            if (cem3 == null || !((ceh2 = cem3.frw()) instanceof cdi) || (cdi3 = (cdi)ceh2).fnx() || (cet2 = ama.aad(cdi3)) == null) continue;
            boolean bl = false;
            for (cet cet3 : arrayList) {
                if (cet3.getResourceType() != cet2.getResourceType() || cet3.ftb() != cet2.ftb() || cet3.ftc() != cet2.ftc() || Float.compare(cet3.ftd(), cet2.ftd()) != 0 || cet3.ftf() != cet2.ftf() || Float.compare(cet3.ftg(), cet2.ftg()) != 0) continue;
                cet3.akx(cet3.byd() + cet2.byd());
                bl = true;
                break;
            }
            if (bl) continue;
            arrayList.add(cet2);
        }
        return arrayList.toArray(new cet[arrayList.size()]);
    }

    private static cdi aaa(cdi cdi2, int n, int n2, boolean bl) {
        if (cdi2 == null) {
            return null;
        }
        cem cem2 = cdi2.fqo();
        if (cem2 == null) {
            return null;
        }
        List list = cem2.frv();
        if (list == null) {
            return null;
        }
        for (cem cem3 : list) {
            cdi cdi3;
            ceh ceh2;
            if (cem3 == null || !((ceh2 = cem3.frw()) instanceof cdi) || !(cdi3 = (cdi)ceh2).fnz() || cdi3.getResourceType() != n || n2 != 0 && cdi3.fnm() != n2 || ama.act(cdi3) != bl) continue;
            return cdi3;
        }
        return null;
    }

    private static boolean act(cdi cdi2) {
        return cdi2.wvv();
    }

    private static List aaa(cec cec2, Set set2) {
        ArrayList<cdi> arrayList = new ArrayList<cdi>();
        List list = ama.aaa(cec2, null);
        for (cdi cdi2 : list) {
            SFGUID sFGUID;
            if (cdi2 == null || !cdi2.fnx() || cdi2.dpb() || !ama.aaf(cdi2) || set2 != null && !set2.isEmpty() && (sFGUID = cdi2.getGUID()) != null && set2.contains(sFGUID.getGUID() & 0xFFFFFFFFFFFFL)) continue;
            arrayList.add(cdi2);
        }
        return arrayList;
    }

    private static cdi aab(cec cec2, Set set2) {
        List list = ama.aaa(cec2, set2);
        return list.isEmpty() ? null : (cdi)list.get(0);
    }

    private static boolean aaf(cdi cdi2) {
        cem cem2 = cdi2.fqo();
        if (cem2 == null) {
            return true;
        }
        List list = cem2.frv();
        if (list == null) {
            return true;
        }
        for (cem cem3 : list) {
            ceh ceh2;
            if (cem3 == null || !((ceh2 = cem3.frw()) instanceof cdi)) continue;
            return false;
        }
        return true;
    }

    public static int aaa(aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, cer cer2) {
        return ama.aaa(aiq2, sFSessionObjectPlayer, cer2, null, null);
    }

    public static int aaa(aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, cer cer2, long[] lArray, long[] lArray2) {
        if (cer2 == null || cer2.isEmpty()) {
            return 0;
        }
        cec cec2 = ama.aaa(sFSessionObjectPlayer);
        if (cec2 == null) {
            return -1;
        }
        cec cec3 = ama.aab(sFSessionObjectPlayer);
        Set set2 = ama.aaa(lArray, lArray2);
        cdi cdi2 = ama.aab(cec2, set2);
        cec cec4 = null;
        if (cdi2 != null) {
            cec4 = cec2;
        } else if (cec3 != null && (cdi2 = ama.aab(cec3, set2)) != null) {
            cec4 = cec3;
        }
        if (cdi2 == null || cec4 == null) {
            return -1;
        }
        int n = 0;
        for (cet cet2 : cer2.fst()) {
            if (cet2 == null) continue;
            int n2 = cet2.getResourceType();
            int n3 = cet2.byd();
            if (n2 <= 0 || n3 <= 0) continue;
            int n4 = ama.aaa(aiq2, cec2, cec4, cdi2, cet2, n3, false, lArray, lArray2);
            if (n4 < n3 && cec3 != null && cec3 != cec2) {
                n4 += ama.aaa(aiq2, cec3, cec4, cdi2, cet2, n3 - n4, false, lArray, lArray2);
            }
            n += n4;
        }
        return n;
    }

    private static int aaa(aiq aiq2, cec cec2, cec cec3, cdi cdi2, cet cet2, int n, boolean bl, long[] lArray, long[] lArray2) {
        if (n <= 0 || cec2 == null || cec3 == null || cdi2 == null || cet2 == null) {
            return 0;
        }
        int n2 = cet2.getResourceType();
        int n3 = cet2.ftb();
        int n4 = 0;
        SFGUID sFGUID = cdi2.getGUID();
        if (sFGUID == null) {
            return 0;
        }
        ekm ekm2 = cec3.getMessageDelegator();
        List list = ama.aaa(cec2, cec2 == cec3 ? sFGUID : null, lArray, lArray2);
        for (cdi cdi3 : new ArrayList(list)) {
            if (n4 >= n) break;
            if (cdi3 == null || cdi3.getResourceType() != n2 || n3 != 0 && cdi3.fnm() != n3 || sFGUID.equals(cdi3.getGUID()) || !bl && !ama.aaa(aiq2, cdi3, cet2) || !bl && !ama.aaa(cdi3, cet2) || cdi3.fnx() && cdi3.fqo() != null && cdi3.fqo().frx()) continue;
            int n5 = cdi3.byd();
            int n6 = Math.min(n5, n - n4);
            if (!cdi3.fnz() || n6 >= n5) {
                if (!cec2.abi(cdi3)) continue;
                cdi3.fod();
                ceo ceo2 = new ceo();
                ceo2.orf = cdi3;
                if (cec3.aaa(ceo2, sFGUID, false)) {
                    n4 += n5;
                    continue;
                }
                ama.aaa(cdi3, cec2, cec3, "packItemsIntoContainer: container add failed, restoring");
                continue;
            }
            float f = SFResourceConstants.bcp(n2);
            cdi cdi4 = (cdi)cdi3.flo();
            if (cdi4 == null) continue;
            ama.aaa(cdi3, cdi4);
            cdi4.ath(cec3.fqe());
            cdi4.ami(0);
            cdi4.fod();
            cdi4.akx(n6);
            afu afu2 = new afu();
            afu2.setType(1104);
            afu2.aak(f * (float)n6);
            cdi4.aag(afu2);
            ama.aaa(cdi4, cdi3, ekm2);
            ceo ceo3 = new ceo();
            ceo3.orf = cdi4;
            if (cec3.aaa(ceo3, sFGUID, false)) {
                if (cec2.abk(cdi3.getGUID(), n6)) {
                    n4 += n6;
                    continue;
                }
                cec3.abi(cdi4);
                if (ekm2 == null) continue;
                ekm2.aoi(cdi4.getGUID());
                continue;
            }
            if (ekm2 == null) continue;
            ekm2.aoi(cdi4.getGUID());
        }
        return n4;
    }
}

