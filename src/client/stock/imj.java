// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class imj
extends kuh {
    private final Map aqya;
    public SFSkillExtension$ExtensionType aqyb;
    final /* synthetic */ ilx aqyc;

    public imj(ilx ilx2, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        this.aqyc = ilx2;
        super(kbr2, string, sFPoint, sFSize, lbb2);
        this.aqya = ner.rzk();
        int n = 0;
        int n2 = 0;
        int n3 = 40;
        for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType : sFSkillExtension$ExtensionTypeArray) {
            lbb lbb3 = new lbb(ilx2.ncw().awtk.awmk, SFColorRGBA.COLORSHIFT_NEUTRAL);
            imi imi2 = new imi(ilx2, this.axfv, "lala", new SFPoint(n, n2), ilx2.ncw().awtk.awmk.btxx, lbb3, sFSkillExtension$ExtensionType);
            this.aal(imi2);
            this.aqya.put(sFSkillExtension$ExtensionType, imi2);
            n2 += n3;
        }
    }

    @Override
    public void lzu() {
        super.lzu();
    }

    @Override
    public void lyq() {
        int n = 0;
        for (Map.Entry entry : this.aqya.entrySet()) {
            imi imi2 = (imi)entry.getValue();
            if (imi2.ovz()) {
                imi2.aqxz.abw(sjj.cwcn);
                ++n;
                this.aqyb = (SFSkillExtension$ExtensionType)((Object)entry.getKey());
                continue;
            }
            imi2.aqxz.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
        if (n == 0) {
            this.aqyb = null;
        }
        this.aqyc.ydt();
    }
}

