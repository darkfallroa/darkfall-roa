// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iln
extends kay
implements bbb {
    public ilw[] aquz;
    private static final kuw aqva = new kuw(nfb.bqlc);
    static final kuw aqvb = new kuw(nfb.bqla);
    private static final kuw aqvc = new kuw(nfb.bqlb);
    private final kuh aqvd;
    private final SFGuiDarkfall aqve;
    private iwe aqvf;
    private kuh apgk;
    private kvo apgm;
    private lfp aqvg;
    private lfp aqvh;
    ilw aqvi;
    private ilv aqvj;
    private final Set ctny = EnumSet.noneOf(SFSkillExtension$ExtensionType.class);
    private final SFGUID aqvk;
    private bbc aqac;
    private fun aqvl;
    private int aqvm;
    kdw albd = null;
    private final ndk aqvn = new ilo(this);
    private final ndk aqvo = new ilp(this);
    private final ndk aqvp = new ilq(this);
    private ndk alid = new ilr(this);
    private ndk apgc = new ils(this);
    private ndk aqvq = new ilt(this);

    public iln(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID, boolean bl) {
        super(kbr2, string, sFPoint, sFSize);
        this.aqve = (SFGuiDarkfall)kbr2;
        this.aqvk = sFGUID;
        this.aqac = new bbc(this);
        this.aqac.ckr();
        int n = bl ? SFSkillConstants.wad : SFSkillConstants.wap;
        this.cyy(n);
        this.aqvd = new kuh(kbr2, "test", SFPoint.ZERO, new SFSize(this.ovt(), this.ovu()), this.aqve.axar);
        this.aal(this.aqvd);
        kuh kuh2 = new kuh(kbr2, "header background", SFPoint.ZERO, new SFSize(this.ovt(), 30), this.aqve.axar);
        this.aal(kuh2);
        kvo kvo2 = new kvo(kbr2, null, new SFPoint(0, 25), new SFSize(this.ovt(), 4), this.aqve.annr.amrg);
        this.aal(kvo2);
        Object object = new SFComponentText(this.aqve, "Header", new SFPoint(14, 7), new SFSize(this.ovt() - 28, 14), this.aqve.awvu, nfb.cxjg.aad(new nly(this.aquz[0].DisplayName)).fjh());
        this.aal((SFComponent)object);
        int n2 = 40;
        int n3 = this.ovu() - n2;
        this.apgm = new kvo(kbr2, null, new SFPoint(0, n3 - 4), new SFSize(this.ovt(), 4), this.aqve.annr.amrg);
        this.aal(this.apgm);
        this.apgk = new kuh(kbr2, "BottomPanel", new SFPoint(0, n3), new SFSize(this.ovt(), n2), this.aqve.axar);
        this.aal(this.apgk);
        this.aqvg = new lfp(kbr2, "Purchase Button", new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, this.aqve.awyx, "Upgrade Skill");
        this.aqvg.pti().aaa(true, this.apgc);
        this.aqvg.bga(true);
        this.apgk.aal(this.aqvg);
        this.aqvh = new lfp(kbr2, "Remove Button", new SFPoint(200, 4), new SFSize(128, 32), SFControlButton$Mode.Click, this.aqve.awyx, "Remove Upgrade");
        this.aqvh.pti().aaa(true, this.aqvq);
        this.aqvh.bga(true);
        this.apgk.aal(this.aqvh);
        object = (gqu)this.aqac.getMessageDelegator().aap(4613, this.aqac.getGUID(), ((SFGuiManagerDarkfall)this.aqve.bcbv).aofz.aumn);
        ((gqu)object).ajre = 1;
        this.aqac.getMessageDelegator().abc((SFMessageBase)object);
        this.aqve.axkj.rym().aaa(true, this.alid);
        this.aaa(this.aquz[0]);
    }

    @Override
    public void cne() {
        super.cne();
        this.aqac.cks();
    }

    @Override
    public boolean cww(int n) {
        if (this.aqvf != null) {
            this.aqvf.cww(n);
            return true;
        }
        return super.cww(n);
    }

    private final void cyy(int n) {
        TreeMap treeMap = ner.rzt();
        TreeMap treeMap2 = ner.rzt();
        List list = SFGamelogicInfo.sbz().aaa(SFGamelogicInfo.sbz().dxj(n), true, true);
        list.add(0, SFGamelogicInfo.sbz().dxj(n));
        for (ngx ngx2 : list) {
            njq njq2 = (njq)ngx2;
            SFSkillExtension sFSkillExtension = dho.byo(njq2.getType());
            if (sFSkillExtension == null) continue;
            ilw ilw2 = new ilw();
            ilw2.Type = njq2.getType();
            ilw2.Name = njq2.getTypeName();
            ilw2.DisplayName = njq2.getNameUtterance().fjh();
            ilw2.Description = njq2.getDescription();
            ilw2.Texture = njq2.fja();
            for (int i = 0; i < sFSkillExtension.xqw.length; ++i) {
                if (sFSkillExtension.xqw[i] == SFSkillExtension$ExtensionType.ALLOW_FIRING_UNDER_WATER) continue;
                ilv ilv2 = this.aaa(sFSkillExtension.xqw[i], sFSkillExtension.xqx[i]);
                int n2 = SFSkillExtension.aag(sFSkillExtension.xqv, sFSkillExtension.xqw[i]);
                String string = n2 + " " + iln.aaf(sFSkillExtension.xqw[i]);
                treeMap.put(string, ilv2);
            }
            ilw2.aqwd = treeMap.values().toArray(new ilv[treeMap.size()]);
            treeMap2.put(njq2.getType(), ilw2);
            treeMap.clear();
        }
        this.aquz = treeMap2.values().toArray(new ilw[treeMap2.size()]);
    }

    private final ilv aaa(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, int n) {
        ilv ilv2 = new ilv();
        ilv2.aqvy = sFSkillExtension$ExtensionType;
        ilv2.Name = String.valueOf((Object)sFSkillExtension$ExtensionType);
        ilv2.DisplayName = iln.aaf(sFSkillExtension$ExtensionType);
        ilv2.Effect = iln.aah(sFSkillExtension$ExtensionType);
        ilv2.aqvz = iln.aag(sFSkillExtension$ExtensionType);
        ilv2.aqwa = n;
        ilv2.Texture = this.aai(sFSkillExtension$ExtensionType);
        return ilv2;
    }

    private static final String aaf(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case DESTROYER: {
                return "Destroyer";
            }
            case GUARDSMAN: {
                return "Guardsman";
            }
            case INDESTRUCTIBLE: {
                return "Indestructible";
            }
            case MAGE_HUNTER: {
                return "Mage Hunter";
            }
            case MAGE_KILLER: {
                return "Mage Killer";
            }
            case MANA_SHIELD: {
                return "Mana Shield";
            }
            case MASTER_SCOUT: {
                return "Master Scout";
            }
            case SIDE_STEP: {
                return new nmc("skillext_side_step_name").fjh();
            }
            case UNFAZED: {
                return "Unfazed";
            }
        }
        assert (false);
        return String.valueOf((Object)sFSkillExtension$ExtensionType);
    }

    private static final String aag(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case DESTROYER: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case GUARDSMAN: {
                return "Max mana is reduced by 10%.";
            }
            case INDESTRUCTIBLE: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case MAGE_HUNTER: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case MAGE_KILLER: {
                return "Max mana is reduced by 5%. Blocks elemental magic, arcane magic and necromancy.";
            }
            case MANA_SHIELD: {
                return "None.";
            }
            case MASTER_SCOUT: {
                return "None.";
            }
            case SIDE_STEP: {
                return new nmc("skillext_side_step_limitation").fjh();
            }
            case UNFAZED: {
                return "Max mana is reduced by 10%.";
            }
        }
        assert (false);
        return String.valueOf((Object)sFSkillExtension$ExtensionType);
    }

    private static final String aah(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case DESTROYER: {
                return "Increases melee damage against targets wielding a staff by 40%.";
            }
            case GUARDSMAN: {
                return "Reduces stamina drain on parrying by 75%.";
            }
            case INDESTRUCTIBLE: {
                return "Increases magic protections by 4.0, increases max health by 10 points.";
            }
            case MAGE_HUNTER: {
                return "Increases magic protections by 3.0. Increases max health by 10 points.";
            }
            case MAGE_KILLER: {
                return "Increases archery damage against targets wielding a staff by 20%.";
            }
            case MANA_SHIELD: {
                return "10% of incoming damage points is traded against 15% points of mana.";
            }
            case MASTER_SCOUT: {
                return "Increases max ID range by 10 units.";
            }
            case SIDE_STEP: {
                return new nmc("skillext_side_step_effect").fjh();
            }
            case UNFAZED: {
                return "Reduces stamina drain when taking damage with 50%.";
            }
        }
        assert (false);
        return String.valueOf((Object)sFSkillExtension$ExtensionType);
    }

    private final nkh aai(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return this.aqve.annr.awmn;
            }
            case EXTRA_DAMAGE: {
                return this.aqve.annr.awmo;
            }
            case FASTER_MISSILE: {
                return this.aqve.annr.awmp;
            }
            case LONGER_MAX_TRAVEL: {
                return this.aqve.annr.awmq;
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return this.aqve.annr.awmr;
            }
            case CONSUME_LESS_STAMINA: {
                return this.aqve.annr.awms;
            }
            case DESTROYER: {
                return this.aqve.annr.awmt;
            }
            case DOUBLE_JUMP: {
                return this.aqve.annr.awmu;
            }
            case GUARDSMAN: {
                return this.aqve.annr.awmv;
            }
            case INDESTRUCTIBLE: {
                return this.aqve.annr.awmw;
            }
            case MAGE_HUNTER: {
                return this.aqve.annr.awmx;
            }
            case MAGE_KILLER: {
                return this.aqve.annr.awmy;
            }
            case MANA_SHIELD: {
                return this.aqve.annr.awmz;
            }
            case MASTER_SCOUT: {
                return this.aqve.annr.awna;
            }
            case SIDE_STEP: {
                return this.aqve.annr.awnb;
            }
            case UNFAZED: {
                return this.aqve.annr.awnc;
            }
        }
        assert (false);
        return nkh.btxu;
    }

    void aaa(ilv ilv2) {
        this.aqvj = ilv2;
        if (ilv2 == null) {
            this.aqvg.bga(true);
            return;
        }
        int n = SFSkillExtension.aag(this.aqvi.Type, ilv2.aqvy);
        switch (n) {
            case 1: {
                if (this.aqvi.aqwb != ilv2.aqvy) break;
                this.aqvg.bga(true);
                return;
            }
            case 2: {
                if (this.aqvi.aqwc != ilv2.aqvy) break;
                this.aqvg.bga(true);
                return;
            }
        }
        this.aqvg.bga(!this.aaj(ilv2.aqvy) || this.aaq(ilv2.aqvy) != null);
        this.ncs();
    }

    SFSkillExtension$ExtensionType aaq(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType2 = dhd.aam(sFSkillExtension$ExtensionType);
        return sFSkillExtension$ExtensionType2 != null && this.ctny.contains((Object)sFSkillExtension$ExtensionType2) ? sFSkillExtension$ExtensionType2 : null;
    }

    List aab(ilv ilv2) {
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        if (this.aqvi == null || ilv2 == null) {
            return arrayList;
        }
        int n = SFSkillExtension.aag(this.aqvi.Type, ilv2.aqvy);
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = n == 1 ? this.aqvi.aqwb : (n == 2 ? this.aqvi.aqwc : null);
        StringBuilder stringBuilder = new StringBuilder();
        for (ilv ilv3 : this.aqvi.aqwd) {
            if (SFSkillExtension.aag(this.aqvi.Type, ilv3.aqvy) != n) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(ilv3.DisplayName);
        }
        arrayList.add(new kdu(this.aqve.cfuh, nfb.cxji.fjh()));
        arrayList.add(new kdu(this.aqve.cfun, nfb.cxjj.aad(new nly(stringBuilder.toString())).fjh()));
        if (sFSkillExtension$ExtensionType == ilv2.aqvy) {
            arrayList.add(new kdu(this.aqve.axbi, nfb.cxjl.fjh()));
        } else if (sFSkillExtension$ExtensionType != null && this.aaq(ilv2.aqvy) == null) {
            arrayList.add(new kdu(this.aqve.axbg, nfb.cxjk.aad(new nly(iln.aaf(sFSkillExtension$ExtensionType))).fjh()));
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType2 = dhd.aam(ilv2.aqvy);
        if (sFSkillExtension$ExtensionType2 != null) {
            arrayList.add(new kdu(this.aqve.axbt, " "));
            arrayList.add(new kdu(this.aqve.cfuh, nfb.cxjm.fjh()));
            arrayList.add(new kdu(this.aqve.axbh, iln.aaf(sFSkillExtension$ExtensionType2)));
            if (this.ctny.contains((Object)sFSkillExtension$ExtensionType2)) {
                arrayList.add(new kdu(this.aqve.cfun, nfb.cxjn.aad(new nly(iln.aaf(sFSkillExtension$ExtensionType2))).fjh()));
            }
        }
        return arrayList;
    }

    void aaa(ilw ilw2) {
        if (this.aqvf != null) {
            this.aqvf.ous();
            this.aqvf = null;
        }
        this.aqvi = ilw2;
        this.aaa((ilv)null);
        if (ilw2 == null) {
            return;
        }
        this.aqvf = new iwe(this.axfv, "Extension List", new SFPoint(0, 34), new SFSize(this.ovt() - 5, this.ovu() - 34 - 49), ilw2.aqwd, this);
        this.aal(this.aqvf);
        this.ncs();
    }

    private void bay(String string) {
        this.aqve.aaa(string, null, new kuw[]{aqva}, null, aqva, aqva, this.aqvn);
    }

    void bcb(boolean bl) {
        if (this.aqvj == null) {
            this.ncs();
            return;
        }
        if (this.aqvi == null) {
            this.ncs();
            return;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = null;
        int n = SFSkillExtension.aag(this.aqvi.Type, this.aqvj.aqvy);
        switch (n) {
            case 1: {
                if (this.aqvi.aqwb == null) {
                    this.ncs();
                    return;
                }
                sFSkillExtension$ExtensionType = this.aqvi.aqwb;
                break;
            }
            case 2: {
                if (this.aqvi.aqwc == null) {
                    this.ncs();
                    return;
                }
                sFSkillExtension$ExtensionType = this.aqvi.aqwc;
                break;
            }
            default: {
                assert (false);
                this.ncs();
                return;
            }
        }
        if (!bl) {
            String string = "Are you certain you want to remove your " + iln.aaf(sFSkillExtension$ExtensionType) + " upgrade?";
            this.albd = this.aqve.aaa(string, null, new kuw[]{aqvb, aqvc}, null, aqvb, aqvc, this.aqvp);
            return;
        }
        this.aqvl = (fun)this.aqac.getMessageDelegator().aap(11781, this.aqac.getGUID(), this.aqvk);
        this.aqvl.yzq = 5;
        this.aqvl.SkillType = this.aqvi.Type;
        this.aqvl.afvc = sFSkillExtension$ExtensionType.ordinal();
        this.aqvl.nvw = this.aqve.mfz().aofz.aumq.aoly.aobr;
        this.aqvl.dqd = this.aqve.mfz().aofz.aumn;
        this.aqac.getMessageDelegator().abc(this.aqvl);
    }

    void bcc(boolean bl) {
        if (this.aqvi == null) {
            assert (false);
            return;
        }
        if (this.aqvj == null) {
            assert (false);
            return;
        }
        int n = this.aqvj.aqwa;
        if (!this.aqve.mfz().aofz.bca(Integer.toString(n))) {
            this.bay("You do not have enough gold. Gold required: " + n);
            return;
        }
        if (!bl) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = null;
            int n2 = SFSkillExtension.aag(this.aqvi.Type, this.aqvj.aqvy);
            switch (n2) {
                case 1: {
                    sFSkillExtension$ExtensionType = this.aqvi.aqwb;
                    break;
                }
                case 2: {
                    sFSkillExtension$ExtensionType = this.aqvi.aqwc;
                }
            }
            String string = sFSkillExtension$ExtensionType == null ? "Are you certain you want to buy " + this.aqvj.DisplayName + " for " + n + " gold?" : "Are you certain you want to buy " + this.aqvj.DisplayName + " for " + n + " gold?\nThis will remove your current " + iln.aaf(sFSkillExtension$ExtensionType) + " upgrade.";
            this.albd = this.aqve.aaa(string, null, new kuw[]{aqvb, aqvc}, null, aqvb, aqvc, this.aqvo);
            return;
        }
        this.aqvl = (fun)this.aqac.getMessageDelegator().aap(11781, this.aqac.getGUID(), this.aqvk);
        this.aqvl.yzq = 4;
        this.aqvl.SkillType = this.aqvi.Type;
        this.aqvl.afvc = this.aqvj.aqvy.ordinal();
        this.aqvl.nvw = this.aqve.mfz().aofz.aumq.aoly.aobr;
        this.aqvl.dqd = this.aqve.mfz().aofz.aumn;
        this.aqac.getMessageDelegator().abc(this.aqvl);
    }

    private void aaa(gqv gqv2) {
        int n;
        this.aqvm = (int)this.aqve.axkj.ryj();
        TreeMap treeMap = ner.rzt();
        this.ctny.clear();
        if (gqv2.ajrf != null) {
            SFSkillExtension[] sFSkillExtensionArray = gqv2.ajrf;
            int n2 = sFSkillExtensionArray.length;
            for (n = 0; n < n2; ++n) {
                SFSkillExtension sFSkillExtension = sFSkillExtensionArray[n];
                treeMap.put(sFSkillExtension.xqv, sFSkillExtension.xqw);
                if (sFSkillExtension.xqw == null) continue;
                for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType : sFSkillExtension.xqw) {
                    if (sFSkillExtension$ExtensionType == null) continue;
                    this.ctny.add(sFSkillExtension$ExtensionType);
                }
            }
        }
        for (int i = 0; i < this.aquz.length; ++i) {
            SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = (SFSkillExtension$ExtensionType[])treeMap.get(this.aquz[i].Type);
            this.aquz[i].aqwb = null;
            this.aquz[i].aqwc = null;
            if (sFSkillExtension$ExtensionTypeArray == null || sFSkillExtension$ExtensionTypeArray.length == 0) continue;
            for (n = 0; n < sFSkillExtension$ExtensionTypeArray.length; ++n) {
                int n3 = SFSkillExtension.aag(this.aquz[i].Type, sFSkillExtension$ExtensionTypeArray[n]);
                if (n3 == 1) {
                    this.aquz[i].aqwb = sFSkillExtension$ExtensionTypeArray[n];
                    continue;
                }
                if (n3 != 2) continue;
                this.aquz[i].aqwc = sFSkillExtension$ExtensionTypeArray[n];
            }
        }
        if (this.aqvf != null) {
            this.aqvf.noh();
        }
        this.aaa(this.aqvj);
        this.ncs();
    }

    private void ncs() {
        if (this.aqvj == null) {
            this.aqvh.bga(true);
            return;
        }
        if (this.aqvi.aqwb == null && this.aqvi.aqwc == null) {
            this.aqvh.bga(true);
            return;
        }
        if (this.aqvi.aqwb == this.aqvj.aqvy || this.aqvi.aqwc == this.aqvj.aqvy) {
            this.aqvh.bga(false);
        } else {
            this.aqvh.bga(true);
        }
    }

    private void aab(fuo fuo2) {
        gqu gqu2 = (gqu)this.aqac.getMessageDelegator().aap(4613, this.aqac.getGUID(), ((SFGuiManagerDarkfall)this.aqve.bcbv).aofz.aumn);
        gqu2.ajre = 1;
        this.aqac.getMessageDelegator().abc(gqu2);
    }

    void tick() {
        int n = (int)this.aqve.axkj.ryj();
        if (this.aqvm != 0 && n != this.aqvm) {
            this.aqvm = 0;
            gqu gqu2 = (gqu)this.aqac.getMessageDelegator().aap(4613, this.aqac.getGUID(), ((SFGuiManagerDarkfall)this.aqve.bcbv).aofz.aumn);
            gqu2.ajre = 1;
            this.aqac.getMessageDelegator().abc(gqu2);
        }
    }

    private boolean aaj(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case EXTRA_DAMAGE: {
                return false;
            }
            case FASTER_MISSILE: {
                return false;
            }
            case LONGER_MAX_TRAVEL: {
                return false;
            }
            case ALLOW_FIRING_UNDER_WATER: {
                return false;
            }
            case CONSUME_LESS_STAMINA: {
                return false;
            }
            case DESTROYER: {
                return true;
            }
            case GUARDSMAN: {
                return true;
            }
            case INDESTRUCTIBLE: {
                return true;
            }
            case MAGE_HUNTER: {
                return true;
            }
            case MAGE_KILLER: {
                return true;
            }
            case MANA_SHIELD: {
                return true;
            }
            case MASTER_SCOUT: {
                return true;
            }
            case SIDE_STEP: {
                return true;
            }
            case UNFAZED: {
                return true;
            }
        }
        return false;
    }

    private void mrg() {
        this.aqvd.ddx(this.ovu());
        this.apgk.ddv(this.ovu() - 40);
        this.apgm.ddv(this.ovu() - 44);
        if (this.aqvf != null) {
            this.aqvf.ddv(this.ovu() - this.apgk.ovu() - this.aqvf.ovu() - this.apgm.ovu() - 5);
            this.aqvf.ddx(this.ovu() - 85);
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11782: {
                this.aab((fuo)sFMessageBase);
                return true;
            }
            case 4614: {
                this.aaa((gqv)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }
}

