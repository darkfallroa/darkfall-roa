// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iwd
extends kay {
    public static final nkh asjc = new nkh(407, 78, "gui/melee_extension_box_01.dds");
    public static final nkh asjd = new nkh(407, 78, "gui/melee_extension_box_highlighted_01.dds");
    public final ilv asje;
    public final SFGuiDarkfall asjf;
    private final kvo asjg;
    private final kvo asjh;
    private final SFComponentText asji;
    private final SFComponentText asjj;
    private final SFComponentText asjk;
    private final iwe asjl;
    private boolean ass;
    private boolean Active;
    private SFSkillExtension$ExtensionType cuqy;

    public iwd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, iwe iwe2, ilv ilv2) {
        super(kbr2, string, sFPoint, sFSize);
        this.asjf = (SFGuiDarkfall)kbr2;
        this.asje = ilv2;
        this.asjl = iwe2;
        this.asjg = new kvo(kbr2, "Background", SFPoint.ZERO, iwd.asjc.btxx, asjc);
        this.aal(this.asjg);
        this.asjh = new kvo(kbr2, "Icon", new SFPoint(15, 12), this.asje.Texture.btxx, this.asje.Texture);
        this.aal(this.asjh);
        int n = 48;
        int n2 = iwd.asjc.btxx.W - 10;
        int n3 = 6;
        this.asji = new SFComponentText(kbr2, "Name", new SFPoint(n, n3), new SFSize(n2 - n, 12), this.asjf.awvu, this.asje.DisplayName);
        this.aal(this.asji);
        this.asjk = new SFComponentText(kbr2, "Price", new SFPoint(n2 - 90, n3), new SFSize(90, 12), this.asjf.awwc, this.asje.aqwa + " Gold");
        this.aal(this.asjk);
        n3 += 14;
        String string2 = "Effects: " + this.asje.Effect;
        if (this.asje.aqvz != null && this.asje.aqvz.trim().length() > 0) {
            string2 = string2 + " Limitations: " + this.asje.aqvz;
        }
        this.asjj = new SFComponentText(kbr2, "Effect", new SFPoint(n, n3), new SFSize(n2 - n, this.ovu() - n3 - 5), this.asjf.awts, string2);
        this.aal(this.asjj);
    }

    @Override
    public void lyq() {
        super.lyq();
        this.asjl.aaa(this);
    }

    public void aap(boolean bl) {
        if (bl == this.ass) {
            return;
        }
        this.ass = bl;
        this.asjg.aag(this.ass ? asjd : asjc);
    }

    public void setActive(boolean bl) {
        if (bl == this.Active) {
            return;
        }
        this.Active = bl;
        this.yil();
    }

    public void aar(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (sFSkillExtension$ExtensionType == this.cuqy) {
            return;
        }
        this.cuqy = sFSkillExtension$ExtensionType;
        this.yil();
    }

    private void yil() {
        Object object;
        Object object2 = object = this.Active ? this.asje.DisplayName + " (current)" : this.asje.DisplayName;
        if (this.cuqy != null) {
            object = nfb.cxjh.aad(new nly((String)object)).fjh();
        }
        this.asji.bdx((String)object);
    }

    @Override
    public void lzu() {
        List list = this.asjl.aac(this.asje);
        if (list.isEmpty()) {
            super.lzu();
            return;
        }
        this.asjf.aaa(null, list, new kdu(this.asjf.axbn, this.asje.DisplayName));
    }
}

