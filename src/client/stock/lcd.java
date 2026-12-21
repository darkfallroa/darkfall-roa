// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierSourceObject;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierType;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lcd
extends kay {
    private static final int bbhk = 8;
    private static final int bbhl = 30;
    private static final int bbhm = 6;
    private static final int bbhn = 6;
    private static final nkh bbho = new nkh(32, 32, "gui/resources/question_mark.dds", true, true);
    private final SFGuiDarkfall bbhp;
    private final lev bbhq;
    private final int bbhr;
    private laz aqdd;
    private final List bbhs = new ArrayList();
    private final ndk bbht = new lce(this);
    private final List cxbu = new ArrayList();
    private static final int clee = 3;
    private static final int clef = 8;

    public lcd(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.bbhp = sFGuiDarkfall;
        this.aal(new kvo((kbr)this.bbhp, null, SFPoint.ZERO, sFSize, this.bbhp.awtk.awmg));
        this.aal(new SFComponentText(this.bbhp, "Modifiers title", new SFPoint(12, 8), new SFSize(sFSize.W - 24, 16), this.bbhp.awvr, nfb.brsw.fjh()));
        int n = sFSize.W - 12;
        this.bbhr = n - 25;
        this.bbhq = new lev((kbr)this.bbhp, null, new SFPoint(6, 30), new SFSize(n, sFSize.H - 30 - 6), this.bbhp.axaf);
        this.aal(this.bbhq);
        this.aqdd = new laz(this.bbhp, null, SFPoint.ZERO, new SFSize(this.bbhr, 1), laz.bbdj);
        this.bbhq.pvk().ouf().aaa(this.aqdd);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
        this.mxv();
    }

    @Override
    public void cne() {
        super.cne();
        this.bdb(false);
    }

    @Override
    public boolean cww(int n) {
        if (this.bbhq.own()) {
            int n2 = this.bbhq.pvk().ouf().otl().H;
            int n3 = Math.max(0, this.aqdd.ovu() - n2);
            int n4 = Math.abs(n) * this.bbhp.pac() * 10;
            int n5 = this.aqdd.ovo() + n4 * n;
            if (n5 > 0) {
                n5 = 0;
            }
            if (n5 < -n3) {
                n5 = -n3;
            }
            this.aqdd.ddv(n5);
        }
        return super.cww(n);
    }

    private void bdb(boolean bl) {
        this.ptf().ojb().aaa(bl, this.bbht);
        try {
            this.bbhp.mfz().aofz.ylg().aaa(bl, this.bbht);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(4, "SFComponentModifiersTab", "PvP combat flag not ready: " + String.valueOf(runtimeException));
        }
    }

    private jnm ptf() {
        return this.bbhp.mfz().aogc;
    }

    void mxv() {
        Object object2;
        for (Object object2 : this.bbhs) {
            ((SFComponent)object2).ous();
        }
        this.bbhs.clear();
        for (Object object2 : this.cxbu) {
            ((SFComponent)object2).ous();
        }
        this.cxbu.clear();
        int n = 0;
        n = this.frv(n);
        object2 = this.ptf().oiz();
        float[] fArray = this.ptf().oja();
        int n2 = object2 == null ? 0 : ((Object)object2).length;
        for (int i = 0; i < n2; ++i) {
            SFEffectModifierInfo sFEffectModifierInfo = SFGamelogicInfo.sdl().app((int)object2[i]);
            if (sFEffectModifierInfo == null) continue;
            float f = fArray != null && i < fArray.length ? fArray[i] : 0.0f;
            List list = this.aae(sFEffectModifierInfo);
            LinkedList<nkh> linkedList = new LinkedList<nkh>();
            LinkedList<String> linkedList2 = new LinkedList<String>();
            for (Integer n3 : list) {
                linkedList.add(this.die(n3));
                linkedList2.add(this.dig(n3));
            }
            lcc lcc2 = new lcc(this.bbhp, null, new SFPoint(0, n), this.bbhr, this.did(sFEffectModifierInfo.cjv()), this.aaa(sFEffectModifierInfo, f), this.aad(sFEffectModifierInfo), linkedList, linkedList2);
            this.aqdd.aal(lcc2);
            this.bbhs.add(lcc2);
            n += lcc2.ovu() + 6;
        }
        this.aqdd.ahm(this.bbhr, Math.max(1, n));
    }

    private int frv(int n) {
        int n2;
        Object object2;
        htr htr2 = this.bbhp.mfz().aofz.aums;
        if (htr2 == null) {
            return n;
        }
        List list = htr2.fli(this.bbhp.mfz().aofz.ylf());
        if (list.isEmpty()) {
            return n;
        }
        boolean bl = this.bbhp.mfz().aofz.xav();
        String string = list.size() == 1 ? "Slayer Talisman" : "Slayer Talismans";
        n = this.aaa(n, this.bbhp.awvr, (String)(bl ? string + " - OFF in PvP combat" : string), "Talisman section title");
        if (bl) {
            n = this.aaa(n, this.bbhp.awvv, "Back on when the PvP Combat icon runs out.", "Talisman silent line");
        }
        float[][] fArray = new float[63][list.size()];
        int n3 = 0;
        for (Object object2 : list) {
            String string2 = SFGamelogicInfo.sby().dww(((hsc)object2).aobs.Type);
            if (string2 != null && string2.startsWith("r_")) {
                string2 = string2.substring(2);
            }
            if (string2 != null && string2.length() > 0) {
                n = this.aaa(n, this.bbhp.awyl, string2, "Talisman name line");
            }
            for (int i = 0; i < fArray.length; ++i) {
                afu afu2 = ((hsc)object2).adb(rnv.covt[i]);
                if (afu2 == null) continue;
                fArray[i][n3] = afu2.aom();
            }
            ++n3;
        }
        n += 3;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        object2 = new float[fArray.length];
        for (n2 = 0; n2 < fArray.length; ++n2) {
            if (sFSlayerConfig != null) {
                object2[n2] = sFSlayerConfig.stackTalismanStat(n2, fArray[n2]);
                continue;
            }
            for (float f : fArray[n2]) {
                Object object3 = object2;
                int n4 = n2;
                object3[n4] = object3[n4] + f;
            }
        }
        n2 = 0;
        for (int i = 0; i < ((Object)object2).length; ++i) {
            if (object2[i] == 0.0f) continue;
            n = this.aab(n, rnv.feu(i), rnv.aby(i, (float)object2[i]), null);
            ++n2;
        }
        if (n2 == 0) {
            n = this.aaa(n, this.bbhp.awyl, list.size() == 1 ? "No rolled stats - this talisman is doing nothing." : "No rolled stats - these talismans are doing nothing.", "Talisman empty line");
        }
        return n + 6;
    }

    private int aaa(int n, kwy kwy2, String string, String string2) {
        int n2 = this.aae(kwy2);
        SFComponentText sFComponentText = new SFComponentText(this.bbhp, null, new SFPoint(8, n), new SFSize(this.bbhr - 16, n2), kwy2, string);
        this.aqdd.aal(sFComponentText);
        this.cxbu.add(sFComponentText);
        return n + n2 + 3;
    }

    private int aab(int n, String string, String string2, nkh nkh2) {
        LinkedList<nkh> linkedList = null;
        LinkedList<String> linkedList2 = null;
        if (nkh2 != null) {
            linkedList = new LinkedList<nkh>();
            linkedList.add(nkh2);
            linkedList2 = new LinkedList<String>();
            linkedList2.add(string);
        }
        lcc lcc2 = new lcc(this.bbhp, null, new SFPoint(0, n), this.bbhr, string, string2, null, linkedList, linkedList2);
        this.aqdd.aal(lcc2);
        this.cxbu.add(lcc2);
        return n + lcc2.ovu() + 6;
    }

    private int aae(kwy kwy2) {
        return Math.round(kwy2.bapz.axkb * 2);
    }

    private String did(int n) {
        return new nmc("paperdoll_effect_modifier_" + n).fjh();
    }

    private String aaa(SFEffectModifierInfo sFEffectModifierInfo, float f) {
        return this.aab(sFEffectModifierInfo, f) + " damage " + this.aaa(sFEffectModifierInfo);
    }

    private String aaa(SFEffectModifierInfo sFEffectModifierInfo) {
        boolean bl;
        Object object2;
        boolean bl2 = false;
        boolean bl3 = false;
        ArrayList arrayList = new ArrayList();
        List list = this.aac(sFEffectModifierInfo);
        if (list != null) {
            for (Object object2 : list) {
                if (object2 instanceof bao) {
                    bl2 = true;
                    continue;
                }
                if (object2 instanceof bap) {
                    bl3 = true;
                    continue;
                }
                if (!(object2 instanceof ban)) continue;
                arrayList.addAll(((ban)object2).ckj());
            }
        }
        Object object3 = object2 = (bl = this.aab(sFEffectModifierInfo)) ? "against " : "taken from ";
        if (bl2) {
            return (String)object2 + "monsters";
        }
        if (bl3) {
            return (String)object2 + "players";
        }
        if (arrayList.size() == 1) {
            return (String)object2 + this.dif((Integer)arrayList.get(0));
        }
        if (arrayList.size() > 1) {
            return (String)object2 + (bl ? "specific victims" : "specific attackers");
        }
        return bl ? "against anyone" : "taken from anyone";
    }

    private String aab(SFEffectModifierInfo sFEffectModifierInfo, float f) {
        String string;
        float f2 = sFEffectModifierInfo.ckb().aco(f);
        String string2 = string = f2 >= 0.0f ? "+" : "";
        if (sFEffectModifierInfo.cjw() == SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_MULTIPLIER) {
            return string + Math.round(f2 * 100.0f) + "%";
        }
        return string + this.att(f2);
    }

    private String att(float f) {
        if (f == (float)Math.round(f)) {
            return String.valueOf(Math.round(f));
        }
        return String.valueOf(f);
    }

    private boolean aab(SFEffectModifierInfo sFEffectModifierInfo) {
        boolean bl = this.aep(sFEffectModifierInfo.cka());
        boolean bl2 = this.aep(sFEffectModifierInfo.cjz());
        if (bl && !bl2) {
            return true;
        }
        if (bl2 && !bl) {
            return false;
        }
        return sFEffectModifierInfo.cjx() == SFEffectModifierInfo$ModifierSourceObject.CAUSE_OBJECT;
    }

    private boolean aep(List list) {
        if (list == null) {
            return false;
        }
        for (bam bam2 : list) {
            if (!(bam2 instanceof bap)) continue;
            return true;
        }
        return false;
    }

    private List aac(SFEffectModifierInfo sFEffectModifierInfo) {
        return this.aab(sFEffectModifierInfo) ? sFEffectModifierInfo.cjz() : sFEffectModifierInfo.cka();
    }

    private List aad(SFEffectModifierInfo sFEffectModifierInfo) {
        boolean bl = false;
        ArrayList arrayList = new ArrayList();
        List list = this.aac(sFEffectModifierInfo);
        if (list != null) {
            for (Object object : list) {
                if (object instanceof bao || object instanceof bap) {
                    bl = true;
                    continue;
                }
                if (!(object instanceof ban)) continue;
                arrayList.addAll(((ban)object).ckj());
            }
        }
        if (arrayList.isEmpty()) {
            return new LinkedList();
        }
        if (!bl && arrayList.size() == 1) {
            return new LinkedList();
        }
        LinkedList linkedList = new LinkedList();
        for (Integer n : arrayList) {
            linkedList.add(this.dif(n));
        }
        return linkedList;
    }

    private List aae(SFEffectModifierInfo sFEffectModifierInfo) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List list = sFEffectModifierInfo.cjy();
        if (list != null) {
            for (bar bar2 : list) {
                if (bar2.ckk() == null) continue;
                linkedHashSet.addAll(bar2.ckk());
            }
        }
        return new ArrayList(linkedHashSet);
    }

    private nkh die(int n) {
        hsa hsa2;
        nkh nkh2 = null;
        ngx ngx2 = SFGamelogicInfo.sbz().dxj(n);
        if (ngx2 instanceof njq) {
            nkh2 = ((njq)ngx2).fja();
        }
        if (nkh2 == null && (hsa2 = hsa.cxo(n)) != null) {
            nkh2 = hsa2.fja();
        }
        if (nkh2 == null) {
            return bbho;
        }
        return new nkh(nkh2.btxw, nkh2.btxx, nkh2.btxv, true, true);
    }

    private String dif(int n) {
        return new nmc("display_name_" + SFGamelogicInfo.sby().dww(n)).fjh();
    }

    private String dig(int n) {
        return new nmc(SFGamelogicInfo.sbz().dww(n)).fjh();
    }
}

