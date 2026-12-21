// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cue
extends cgf {
    private static final String rlh = "SFEffectModifierManager";
    private cux dsa = null;
    private Map rli = ner.rzk();
    private boolean rlj = false;

    public cue(cux cux2) {
        this.dsa = cux2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 34306) {
            this.hed();
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.dsa == null) {
            return;
        }
        afq afq2 = this.dsa.gvz();
        if (afq2 == null) {
            return;
        }
        aiq aiq2 = this.dsa.bes();
        if (aiq2 == null) {
            return;
        }
        String string = "initialize() " + aiq2.awb() + " - ";
        nhv.acw(rlh, string + "Initializing");
        this.rlj = true;
        Set set2 = SFGamelogicInfo.sdl().ckf().keySet();
        for (Integer n : set2) {
            nhv.acw(rlh, string + "Checking attribute: " + SFAttributeTypes.adx(n));
            afu afu2 = afq2.adb(n);
            if (afu2 == null) continue;
            this.aat(n, afu2.aom());
        }
        this.rlj = false;
        this.hed();
        nhv.acw(rlh, string + "Finished");
    }

    public void aat(int n, float f) {
        List list = SFGamelogicInfo.sdl().apq(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        nhv.acw(rlh, "notifyFloatAttributeChanged() " + SFAttributeTypes.adx(n) + " = " + f);
        for (SFEffectModifierInfo sFEffectModifierInfo : list) {
            this.aau(sFEffectModifierInfo.cjv(), f);
        }
        this.hed();
    }

    public void aaa(SFTerritoryResourceType sFTerritoryResourceType, float f) {
        List list = SFGamelogicInfo.sdl().aac(sFTerritoryResourceType);
        if (list == null || list.isEmpty()) {
            return;
        }
        nhv.acw(rlh, "notifyClanTerritorySystemBonusChanged() " + String.valueOf((Object)sFTerritoryResourceType) + " = " + f);
        for (SFEffectModifierInfo sFEffectModifierInfo : list) {
            this.aau(sFEffectModifierInfo.cjv(), f);
        }
        this.hed();
    }

    private void aau(int n, float f) {
        if (f == 0.0f) {
            this.bjl(n);
        } else {
            this.aav(n, f);
        }
    }

    public nhz bjj(int n) {
        List list = this.bjk(n);
        int[] nArray = new int[list.size()];
        float[] fArray = new float[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            SFEffectModifierInfo sFEffectModifierInfo = (SFEffectModifierInfo)list.get(i);
            nArray[i] = sFEffectModifierInfo.cjv();
            fArray[i] = ((Float)this.rli.get(sFEffectModifierInfo.cjv())).floatValue();
        }
        return new nhz(nArray, fArray);
    }

    private List bjk(int n) {
        ArrayList<SFEffectModifierInfo> arrayList = new ArrayList<SFEffectModifierInfo>();
        for (Integer n2 : this.rli.keySet()) {
            SFEffectModifierInfo sFEffectModifierInfo = SFGamelogicInfo.sdl().app(n2);
            if (!sFEffectModifierInfo.apl(n)) continue;
            arrayList.add(sFEffectModifierInfo);
        }
        return arrayList;
    }

    private void bjl(int n) {
        this.rli.remove(n);
    }

    private void aav(int n, float f) {
        this.rli.put(n, Float.valueOf(f));
    }

    private void hed() {
        if (this.rlj) {
            return;
        }
        if (this.dsa == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        aiq aiq2 = this.dsa.bes();
        if (aiq2 == null) {
            return;
        }
        if (!aiq2.awu()) {
            return;
        }
        int[] nArray = new int[this.rli.size()];
        float[] fArray = new float[this.rli.size()];
        int n = 0;
        for (Map.Entry object2 : this.rli.entrySet()) {
            nArray[n] = (Integer)object2.getKey();
            fArray[n] = ((Float)object2.getValue()).floatValue();
            ++n;
        }
        SFGUID sFGUID = new SFGUID(aiq2.axt(), net.bpct.getObjectSpaceGUID(), net.bpct.getObjectGUID());
        fla fla2 = (fla)this.MessageDelegator.aap(34305, this.getGUID(), sFGUID);
        fla2.ahou = nArray;
        fla2.ahov = fArray;
        this.MessageDelegator.abd(fla2);
    }
}

