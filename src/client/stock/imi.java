// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class imi
extends kuh {
    public int ResourceType;
    public final SFSkillExtension$ExtensionType aqxx;
    private final SFPoint aqxy;
    public final kvo aqxz;

    public imi(ilx ilx2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        super(kbr2, string, sFPoint, sFSize, lbb2);
        this.aqxx = sFSkillExtension$ExtensionType;
        this.aqxy = sFPoint;
        int n = 0;
        int n2 = 0;
        nkh nkh2 = ilx2.ncw().awtk.awmk;
        this.aqxz = new kvo(this.axfv, null, new SFPoint(n, n2), null, nkh2);
        this.aal(this.aqxz);
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n + 24, n2 + 8), null, ilx2.aal(this.aqxx));
        this.aal(kvo2);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n + 56, n2 + 8), new SFSize(420, 20), ilx2.ncw().awvu, ilx2.aak(this.aqxx));
        this.aal(sFComponentText);
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void lyq() {
    }

    @Override
    public void lzu() {
        super.lzu();
    }
}

