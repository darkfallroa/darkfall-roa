// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kbc
extends kuh {
    private final kbe axhu;
    private boolean Initialized;

    public static SFSize aaa(kbr kbr2, kbe kbe2, nkh nkh2, kdu[] kduArray) {
        int n;
        int n2 = nkh2 == null ? 0 : nkh2.btxx.W;
        for (n = 0; n < kduArray.length; ++n) {
            if (kduArray[n].axtf.axth instanceof kwz) {
                if (n2 >= kbe2.axhy) continue;
                n2 = kbe2.axhy;
                continue;
            }
            SFSize sFSize = kbr2.aaa(kduArray[n].axtf.axth.bapz, kduArray[n].axtg);
            kduArray[n].toh = sFSize.H;
            if (n2 >= sFSize.W) continue;
            n2 = sFSize.W;
        }
        n = nkh2 == null ? 0 : nkh2.btxx.H;
        for (int i = 0; i < kduArray.length; ++i) {
            kduArray[i].toh = kduArray[i].axtf.axth instanceof kwz ? kbr2.aaa(kduArray[i].axtf.axth.bapz, kduArray[i].axtg, true, n2, true) : kbr2.aaa((kbp)kduArray[i].axtf.axth.bapz, (String)kduArray[i].axtg).H;
            n += kduArray[i].toh;
        }
        return new SFSize(kbe2.axia.W + n2 + kbe2.axia.W, kbe2.axia.H + n + kbe2.axia.H);
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
    }

    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    public kbc(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kbe kbe2, nkh nkh2, hsa hsa2) {
        super(kbr2, string, sFPoint, sFSize, kbe2.axhx);
        Object object;
        SFSkillExtension.ExtensionType[] extensionTypeArray;
        nlg nlg22;
        nlg nlg3;
        Object object2;
        this.axhu = kbe2;
        int n = this.axhu.axia.H;
        int n2 = this.axhu.axia.W;
        if (nkh2 != null) {
            object2 = new kvo(this.axfv, null, new SFPoint(n2, n), null, nkh2);
            this.aal((SFComponent)object2);
            n += nkh2.btxx.H;
        }
        object2 = (SFGuiDarkfall)((Object)kbr2);
        hsf hsf2 = ((SFGuiDarkfall)((Object)object2)).mfz().aofz.aag(hsa2);
        kdv kdv2 = ((SFGuiDarkfall)((Object)object2)).axbn;
        this.aaa((SFGuiDarkfall)((Object)object2), 54, 22, hsa2.miq().fjh(), kdv2);
        kdv2 = ((SFGuiDarkfall)((Object)object2)).axbq;
        this.aaa((SFGuiDarkfall)((Object)object2), n2, 55, hsa2.mir().fjh(), kdv2);
        if (hsf2 == null) {
            return;
        }
        dhf dhf2 = hsf2.mkl();
        if (hsf2 != null) {
            if (dhf2 != null) {
                float f = dhk.aad(dhf2, SFSkillFunctionConstants.aqz((String)"sf_Spell Mana Cost"));
                nlg3 = nfb.bqzh.aad(new nlg[]{new nme(f)});
                kdv2 = ((SFGuiDarkfall)((Object)object2)).axbc;
                this.aaa((SFGuiDarkfall)((Object)object2), n2 + 130, 108, 78, nlg3.fjh(), kdv2);
                float f2 = dhk.aad(dhf2, SFSkillFunctionConstants.aqz((String)"sf_Spell Stamina Cost"));
                kdv2 = ((SFGuiDarkfall)((Object)object2)).axbe;
                nlg3 = nfb.bqzi.aad(new nlg[]{new nme(f2)});
                this.aaa((SFGuiDarkfall)((Object)object2), n2 + 130, 120, 78, nlg3.fjh(), kdv2);
            }
            kdv2 = ((SFGuiDarkfall)((Object)object2)).axba;
            int n3 = (int)hsf2.mkp();
            this.aaa((SFGuiDarkfall)((Object)object2), n2, 120, "" + n3, kdv2);
        }
        if (dhf2 == null) {
            return;
        }
        if (!(dhf2 instanceof SFActiveSkill)) {
            return;
        }
        nlg3 = ((SFActiveSkill)dhf2).ilz();
        if (nlg3 == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (nlg nlg22 : nlg3) {
            if (!(nlg22 instanceof aym)) continue;
            extensionTypeArray = (SFSkillExtension.ExtensionType[])nlg22;
            arrayList.add(extensionTypeArray);
        }
        int n4 = 26;
        int n5 = 224;
        n = this.axhu.axia.H - 3;
        for (nlg nlg22 : arrayList) {
            extensionTypeArray = new SFPoint(n5, n);
            object = (njb)SFGamelogicInfo.sby().brf(nlg22.cgl());
            nkh nkh3 = object.fja();
            kvo kvo2 = new kvo(kbr2, nlg22.cgl(), (SFPoint)extensionTypeArray, new SFSize(24, 24), nkh3);
            kvo2.abi(0.375f, 0.375f);
            this.aal(kvo2);
            this.aaa((SFGuiDarkfall)((Object)object2), n5 + 18, n + 11, Integer.toString(nlg22.cgh()), ((SFGuiDarkfall)((Object)object2)).axay);
            n += n4;
        }
        Map map = ((SFGuiDarkfall)((Object)object2)).mfz().aofz.oet();
        nlg22 = null;
        if (map == null) {
            ((SFGuiDarkfall)((Object)object2)).mfz().aofz.ocq();
            return;
        }
        nlg22 = (SFSkillExtension)map.get(hsf2.aobs.Type);
        if (nlg22 == null) {
            return;
        }
        extensionTypeArray = nlg22.xqw;
        if (extensionTypeArray.length == 1) {
            object = new kvo(kbr2, "Tooltip extension sprite", new SFPoint(190, 12), new SFSize(24, 24), this.aal(extensionTypeArray[0]));
            this.aal((SFComponent)object);
        } else {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("onRenderColumn() : Nr of skillextensions [" + extensionTypeArray.length + "] is invalid:  " + String.valueOf(nlg22)));
            assert (false);
        }
    }

    private nkh aal(SFSkillExtension.ExtensionType extensionType) {
        switch (kbd.axhw[extensionType.ordinal()]) {
            case 1: {
                return this.nbj().annr.awmn;
            }
            case 2: {
                return this.nbj().annr.awmo;
            }
            case 3: {
                return this.nbj().annr.awmp;
            }
            case 4: {
                return this.nbj().annr.awmq;
            }
        }
        assert (false);
        return nkh.btxu;
    }

    private SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, String string, kdv kdv2) {
        this.aaa(sFGuiDarkfall, n, n2, 210, string, kdv2);
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, String string, kdv kdv2) {
        int n4 = kdv2.axth instanceof kwz ? sFGuiDarkfall.aaa(kdv2.axth.bapz, string, true, n3, true) : sFGuiDarkfall.aaa((kbp)kdv2.axth.bapz, (String)string).H;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), kdv2.axth, string);
        this.aal(sFComponentText);
    }
}

