// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionEvent;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class jpv
implements kaa {
    private final int avke;
    private final int avkf;
    private final int avkg;
    private final int avkh;
    private final int avki;
    private final ndf avkj = new jpw(this);
    public static final nhw avkk = hhq.akxy;
    private final njj avkl;
    private final SFManagerForCharacter avkm;
    private final jjx avkn;
    private final nfo avko = new nfo();
    private final nfo avkp = new nfo();
    private final nfo avkq = new nfo();
    private jzz avkr;
    hsc avks;
    hsc avkt;
    private int wxh;
    private int ahwn;
    private dhn[] asmh = new dhn[0];
    private SFGUID avku;
    private hsf avkv;
    private boolean avkw;
    private List avkx = new ArrayList();
    private double qyp = 0.0;
    private boolean ckmd = true;
    private dhn avky = null;
    public static final float avkz = 1.0f;
    double avla = 0.0;
    boolean avlb;
    private int[] ckme = new int[0];
    private final Map ckmf = new HashMap();

    public jpv(njj njj2, SFManagerForCharacter sFManagerForCharacter, jjx jjx2) {
        this.avkl = njj2;
        this.avkm = sFManagerForCharacter;
        this.avkn = jjx2;
        this.avke = SFResourceConstants.apv("r_potion health minor");
        this.avkf = SFResourceConstants.apv("r_potion mana minor");
        this.avkg = SFResourceConstants.apv("r_potion stamina minor");
        this.avkh = bsb.akk("Bloodcraft Bonus");
        this.avki = bsb.akk("Shadecraft Bonus");
        this.bal(true);
        this.avkm.dcd(esz.afzp);
    }

    public void dispose() {
        this.bal(false);
    }

    public final void ona() {
    }

    public final void acs(SFGUID sFGUID, int n) {
        grh grh2 = grh.aae(this.avkl.btqa);
        grh2.bfa(this.avkm.aumn);
        grh2.SkillType = SFSkillConstants.wdo;
        grh2.TargetObjectGUID = sFGUID;
        grh2.ConfigType = 20;
        grh2.xep = n;
        this.avkl.btqb.aah(grh2);
    }

    void aaa(hsc hsc2, SFGUID sFGUID, int n) {
        if (hsc2 == null || sFGUID == null) {
            return;
        }
        grh grh2 = grh.aae(this.avkl.btqa);
        grh2.SkillType = SFSkillConstants.wdn;
        grh2.ConfigType = 148;
        grh2.TargetObjectGUID = hsc2.mkj().getGUID();
        grh2.xok = sFGUID;
        grh2.xep = n;
        grh2.bfa(this.avkm.aumn);
        this.avkl.btqb.aah(grh2);
        this.oji();
    }

    public dhn onb() {
        return this.avky;
    }

    public void aek(double d) {
        if (this.avlb) {
            this.avlb = false;
            this.aef(this.avkx);
        }
        if (this.ckmd) {
            this.ckmd = false;
            this.qyp = d + 60.0;
            return;
        }
        if (d < this.qyp) {
            return;
        }
        this.qyp = d + 60.0;
        this.avky = null;
        if (this.asmh == null) {
            return;
        }
        for (dhn dhn2 : this.asmh) {
            if (!dhn2.isActive() || dhn2.fns() <= 0.0f) continue;
            this.avky = dhn2;
            boolean bl = dhc.eqs(dhn2.aod());
            float f = qzs.aac(dhn2.wxn, bl, dhn2.iqk()) * qzs.bfu(dhn2.iql());
            if (f <= 0.0f) {
                dhn2.setActive(false);
                continue;
            }
            float f2 = dhn2.wxn;
            dhn2.ale(1.0f);
            dhn2.wxn = f2 + (f /= 1.0f);
            this.avkq.say();
        }
    }

    public nfo onc() {
        return this.avko;
    }

    public nfo ond() {
        return this.avkp;
    }

    public nfo one() {
        return this.avkq;
    }

    public void aez(dhf dhf2) {
        if (this.avky == null) {
            return;
        }
        if (this.avky.aod() == dhf2.aod()) {
            // empty if block
        }
    }

    public int dcv(int n) {
        Object object;
        Object object2 = SFGuiManagerDarkfall.aoff.aofz.aag(hsa.cxo(n));
        if (object2 == null) {
            return 0;
        }
        if (((hsf)object2).mkr() >= 100.0f && (object = SFGuiManagerDarkfall.aoff.aofz.aag(hsa.cxo(n = dhc.bwg(n)))) != null) {
            object2 = object;
        }
        object = SFSkillConstants.bwo(n);
        boolean bl = ((String)object).toLowerCase().contains("mastery");
        int n2 = SFSkillConstants.aad(((hsf)object2).mkr(), bl);
        if (this.asmh != null) {
            for (dhn dhn2 : this.asmh) {
                String string;
                int n3;
                if (dhn2.aod() != n || n2 >= (n3 = SFSkillConstants.aad(dhn2.wxo, (string = SFSkillConstants.bwo(n)).toLowerCase().contains("mastery")))) continue;
                n2 = n3;
            }
        }
        return n2;
    }

    public float dcw(int n) {
        hsf hsf2;
        hsf hsf3 = SFGuiManagerDarkfall.aoff.aofz.aag(hsa.cxo(n));
        if (hsf3 == null) {
            return 0.0f;
        }
        if (hsf3.mkr() >= 100.0f && (hsf2 = SFGuiManagerDarkfall.aoff.aofz.aag(hsa.cxo(n = dhc.bwg(n)))) != null) {
            hsf3 = hsf2;
        }
        float f = hsf3.mkr();
        for (dhn dhn2 : this.asmh) {
            float f2;
            if (dhn2.aod() != n || !(f < (f2 = dhn2.wxo))) continue;
            f = f2;
        }
        return f;
    }

    @Override
    public boolean aaa(jzz jzz2, fps fps2) {
        if (SFGuiManagerDarkfall.aoff.aoft.omm()) {
            SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nly("This action cannot be performed while market is open!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return false;
        }
        hsc hsc2 = null;
        for (hsc hsc3 : nle.aaa(this.avkm.aumq.mmo(), hsc.class)) {
            if (hsc3 == null || !hsc3.mkj().getGUID().equals(fps2.ahxo)) continue;
            hsc2 = hsc3;
            break;
        }
        if (hsc2 == null) {
            SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nly("Blank Schematic not found!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return false;
        }
        this.avkr = jzz2;
        this.avks = hsc2;
        SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
        if (sFGuiDarkfall != null) {
            sFGuiDarkfall.aac(sFGuiDarkfall.annr.amtk);
        }
        return true;
    }

    @Override
    public void oji() {
        SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
        if (sFGuiDarkfall != null) {
            sFGuiDarkfall.ozt();
        }
        this.avks = null;
        this.wxh = 0;
        this.ahwn = 0;
        if (this.avkr != null) {
            this.avkr.aaa(SFItemInteractionDispatcher$InteractionType.CLICK, this);
            this.avkr = null;
        }
    }

    @Override
    public boolean aaa(SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType, SFItemInteractionDispatcher$InteractionEvent sFItemInteractionDispatcher$InteractionEvent, Object[] objectArray) {
        switch (sFItemInteractionDispatcher$InteractionEvent) {
            case LEFT_CLICK_PRESSED: {
                if (objectArray.length != 1 || !(objectArray[0] instanceof ipi)) break;
                if (this.avkr == null) {
                    this.oji();
                    return false;
                }
                ipi ipi2 = (ipi)objectArray[0];
                this.avkt = ipi2.ngb();
                String string = SFResourceConstants.brt(this.avkt.aobs.Type);
                agi agi2 = this.avks.adl(12576);
                if (agi2 == null) {
                    avkk.bro("No research attribute found");
                    this.oji();
                    SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nly(string)}, SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_AVAILABLE);
                    return false;
                }
                if (ddt.txy && this.avkt.acz(12592) == null) {
                    nhv.acz("SFManagerForResearch", "item is not crafted and cannot be used for research");
                    this.oji();
                    SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nly(string)}, SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_CRAFTED);
                    return false;
                }
                String string2 = agi2.aqc();
                if (!string2.contains("Skill:")) {
                    avkk.bro("Research Skills attribute String Error [invalid skills]");
                    this.oji();
                    return false;
                }
                if (!string2.contains("Resources:")) {
                    avkk.bro("Research Skills attribute String Error [invalid resources]");
                    this.oji();
                    return false;
                }
                String[] stringArray = string2.split("Skill:");
                HashMap hashMap = new HashMap();
                for (String object : stringArray) {
                    String[] stringArray2;
                    String[] stringArray3;
                    String string3;
                    int n;
                    String string4 = object.trim();
                    if (string4.equals("") || (n = SFSkillConstants.aqr(string3 = (stringArray3 = object.split("Resources:"))[0].trim())) <= 0) continue;
                    ArrayList<Integer> arrayList = new ArrayList<Integer>();
                    for (String string5 : stringArray2 = stringArray3[1].split(",")) {
                        int n2 = SFResourceConstants.apv(string5.trim());
                        if (n2 <= 0) continue;
                        arrayList.add(n2);
                    }
                    hashMap.put(n, arrayList);
                }
                this.avkx = new ArrayList();
                for (Map.Entry entry : hashMap.entrySet()) {
                    int n = (Integer)entry.getKey();
                    int[] nArray = new int[((List)entry.getValue()).size()];
                    for (int i = 0; i < nArray.length; ++i) {
                        nArray[i] = (Integer)((List)entry.getValue()).get(i);
                        if (!SFResourceConstants.adz(this.avkt.aobs.Type, nArray[i])) continue;
                        this.avkx.add(n);
                    }
                }
                if (this.avkx.isEmpty()) {
                    this.oji();
                    SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nly(string + " is an invalid target!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    return false;
                }
                int n = this.avkt.aobs.Type;
                if (this.avkx.contains(SFSkillConstants.wdt) && (n == this.avke || n == this.avkf || n == this.avkg)) {
                    this.avkx.remove((Object)SFSkillConstants.wdt);
                }
                if (this.avkx.contains(SFSkillConstants.wfv)) {
                    if (!SFResourceConstants.bqt(n)) {
                        this.avkx.remove((Object)SFSkillConstants.wfv);
                    } else {
                        aft aft2 = this.avkt.cxr(1440);
                        if (aft2 == null || !aft2.getEnchantmentInfo().Name.toLowerCase().startsWith("bloodcraft")) {
                            this.avkx.remove((Object)SFSkillConstants.wfv);
                        }
                    }
                }
                if (this.avkx.contains(SFSkillConstants.wgp)) {
                    if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ujb)) {
                        this.avkx.remove((Object)SFSkillConstants.wgp);
                    } else if (SFResourceConstants.bqt(n)) {
                        this.avkx.remove((Object)SFSkillConstants.wgp);
                    } else {
                        aft aft3 = this.avkt.cxr(1440);
                        if (aft3 == null || !aft3.getEnchantmentInfo().Name.toLowerCase().startsWith("shadecraft")) {
                            this.avkx.remove((Object)SFSkillConstants.wgp);
                        }
                    }
                }
                if (this.avkx.contains(SFSkillConstants.wdu)) {
                    agi agi3 = this.avkt.adl(12544);
                    if (agi3 == null) {
                        this.avkx.remove((Object)SFSkillConstants.wdu);
                    } else if (dhc.aae(agi3) <= 0) {
                        this.avkx.remove((Object)SFSkillConstants.wdu);
                    }
                }
                if (this.avkx.size() == 1) {
                    this.aaa(this.avkt, this.avks.mkj().getGUID(), (Integer)this.avkx.get(0));
                    this.oji();
                    return true;
                }
                this.avlb = true;
                SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
                if (sFGuiDarkfall != null) {
                    sFGuiDarkfall.ozt();
                }
                if (this.avkr != null) {
                    this.avkr.aaa(SFItemInteractionDispatcher$InteractionType.CLICK, this);
                    this.avkr = null;
                }
                return true;
            }
            case RIGHT_CLICK_PRESSED: {
                if (this.avkr != null) {
                    this.oji();
                    return true;
                }
                return false;
            }
            case KEY_PRESSED: {
                if (objectArray.length != 2 || !(objectArray[0] instanceof Integer)) {
                    return false;
                }
                int n = (Integer)objectArray[0];
                if (this.avkr != null && n == 27) {
                    this.oji();
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private void aef(List list) {
        ljb ljb2 = new ljb(SFGuiManagerDarkfall.aoff.mkz());
        for (Integer n : list) {
            String string = SFSkillConstants.bwo(n);
            ljb2.aaa(string, new jpx(this, n));
        }
        ljb2.pzv();
    }

    public dhn[] onf() {
        return this.asmh;
    }

    void aaa(gre gre2) {
        dhn[] dhnArray = gre2.ajrj != null ? gre2.ajrj : new dhn[]{};
        ArrayList<dhn> arrayList = new ArrayList<dhn>();
        this.ckmf.clear();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        for (dhn dhn2 : dhnArray) {
            if (dhn2 == null) continue;
            if (dhn2.fns() > 0.0f) {
                arrayList.add(dhn2);
                continue;
            }
            if (dhn2.getResourceType() > 0) {
                arrayList2.add(dhn2.getResourceType());
                continue;
            }
            this.ckmf.put(dhn2.aod(), dhn2.iqk());
        }
        this.ckme = new int[arrayList2.size()];
        for (int i = 0; i < this.ckme.length; ++i) {
            this.ckme[i] = (Integer)arrayList2.get(i);
        }
        SFClientStateInfo.kaj().abj(this.ckme);
        this.asmh = arrayList.toArray(new dhn[arrayList.size()]);
        this.ckmd = true;
        this.avky = null;
        HashMap<Integer, Float> hashMap = new HashMap<Integer, Float>();
        for (dhn dhn3 : this.asmh) {
            dhn3.wxn = this.avkm.dby(dhn3.aod());
            hsf hsf2 = this.avkm.aag(hsa.cxo(dhn3.aod()));
            if (hsf2 == null) continue;
            dhn3.wxp = hsf2.getAdvancementRate();
            double d = dhn3.fns();
            Float f = (Float)hashMap.get(dhn3.aod());
            if (f == null) {
                f = Float.valueOf(hsf2.mkr());
            }
            boolean bl = dhc.eqs(dhn3.aod());
            f = Float.valueOf(this.aaa(d, f.floatValue(), hsf2.getAdvancementRate(), dhn3.iqk(), bl, dhn3.iql()));
            float f2 = this.eqx(dhn3.aod());
            if (f.floatValue() > f2) {
                f = Float.valueOf(f2);
            }
            dhn3.wxo = f.floatValue();
            hashMap.put(dhn3.aod(), f);
        }
        this.avkp.say();
    }

    public float eqx(int n) {
        float f;
        float f2;
        int n2;
        boolean bl;
        boolean bl2 = dhc.eqs(n);
        int n3 = bl2 ? dhc.eqt(n) : n;
        int n4 = bl2 ? n : dhc.bwg(n3);
        boolean bl3 = bl = dhc.eqq(n3) || n4 > 0 && dhc.eqq(n4);
        if (!bl) {
            return 100.0f;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (n2 = 0; n2 < this.ckme.length; ++n2) {
            int n5 = dhc.eqo(this.ckme[n2]);
            if (n5 <= 0 || dhc.eqt(n5) != n3) continue;
            hashSet.add(dhc.eqp(this.ckme[n2]));
        }
        n2 = qzq.abl(hashSet);
        Integer n6 = (Integer)this.ckmf.get(n3);
        if (n6 != null && n6 > n2) {
            n2 = n6;
        }
        return (f2 = qzq.aaj(bl2, n2)) < (f = this.avkm.dby(n)) ? f : f2;
    }

    public boolean eqy(int n) {
        return this.eqx(n) < 100.0f;
    }

    public float aaa(double d, float f, float f2, int n, boolean bl, float f3) {
        float f4 = qzs.bfu(f3);
        int n2 = 0;
        while ((double)n2 < d) {
            float f5 = qzs.aac(f, bl, n) * f4;
            if (!(f5 <= 0.0f)) {
                f += f5;
            }
            ++n2;
        }
        return f;
    }

    private void bal(boolean bl) {
        this.avkl.btpz.aab(bl, gre.class, this.avkj);
    }
}

