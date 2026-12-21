// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$CharacterEffectTypes;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lbf
extends kay {
    lbh bbea = new lbg(this);
    SFGuiDarkfall amkp;

    public lbf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmg);
        this.aal(kvo2);
        int n = 5;
        int n2 = 0;
        Map map2 = this.amkp.mfz().aofz.obn();
        Map map3 = this.amkp.mfz().aofz.obo();
        Integer n3 = (Integer)map3.get((Object)SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect);
        if (n3 == null) {
            n3 = 0;
        }
        kvl kvl2 = new kvl(sFGuiDarkfall, null, new SFPoint(2, n2), new SFSize(281, 54), "Death Sound Effects", new nkh(64, 64, "gui/icons/sound_icon.dds", true, true), SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect, (List)map2.get((Object)SFSpecialEffectConstants$CharacterEffectTypes.DeathEffect), n3, this.bbea);
        this.aal(kvl2);
        n2 += kvl2.ovu() + n;
    }
}

