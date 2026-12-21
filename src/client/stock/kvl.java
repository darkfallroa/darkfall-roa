// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvl
extends kay {
    private ndk aori = new kvm(this);
    private SFGuiDarkfall amkp;
    int bajy = 0;
    private Map bajz = ner.rzk();
    List baka = ner.rzj();
    lbh bakb;
    SFSpecialEffectConstants.CharacterEffectTypes bakc;
    ldc bakd;
    kvo bake;

    public kvl(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String string2, nkh nkh2, SFSpecialEffectConstants.CharacterEffectTypes characterEffectTypes, List list, int n, lbh lbh2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.bajy = n;
        if (list != null) {
            this.baka = list;
        }
        this.bakb = lbh2;
        this.bakc = characterEffectTypes;
        int n2 = 0;
        int n3 = sFSize.W;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n2, 1), new SFSize(n3, sFSize.H - 4), new nkh(256, 256, "gui/background/edit_background.dds", true, true));
        this.aal(kvo2);
        kvo kvo3 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n2, 0), null, new nkh(4, 4, "gui/border/gold_top.dds", true, false));
        kvo3.ddw(n3);
        this.aal(kvo3);
        kvo kvo4 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n2, sFSize.H - 4), null, new nkh(4, 4, "gui/border/gold_bottom.dds", true, false));
        kvo4.ddw(n3);
        this.aal(kvo4);
        this.bake = new kvo((kbr)this.amkp, null, SFPoint.ZERO, new SFSize(32, 31), nkh2);
        this.aal(this.bake);
        this.bake.ahl(8, sFSize.H / 2 - this.bake.ovu() / 2);
        SFComponentText sFComponentText = new SFComponentText(this.amkp, null, new SFPoint(50, 2), new SFSize(150, 14), sFGuiDarkfall.awwn, string2);
        this.aal(sFComponentText);
        this.baka.add(0, new lcl("Default", 0));
        this.bakd = new ldc(this.amkp, null, new SFPoint(50, 25), new SFSize(180, 24), this.amkp.axcm, this.amkp.axci, 180, new kvn(this));
        int n4 = 0;
        for (lcl lcl2 : this.baka) {
            this.bakd.bbll.bef(lcl2.getName());
            this.bajz.put(lcl2.getType(), n4);
            ++n4;
        }
        this.bakd.bbks.dem((Integer)this.bajz.get(n));
        this.aal(this.bakd);
    }
}

