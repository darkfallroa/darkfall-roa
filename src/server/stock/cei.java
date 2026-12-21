// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class cei
extends ids {
    private final Map dAD;
    public SFSkillExtension$ExtensionType dAE;
    final /* synthetic */ bzp dah;

    public cei(bzp bzp2, hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        this.dah = bzp2;
        super(hnf2, string, sFPoint, sFSize, bsp2);
        this.dAD = kvs.cgz();
        int n2 = 0;
        int n3 = 0;
        int n4 = 40;
        for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType : sFSkillExtension$ExtensionTypeArray) {
            bsp bsp3 = new bsp(bzp2.cM().kCZ.arQ, SFColorRGBA.COLORSHIFT_NEUTRAL);
            het het2 = new het(bzp2, this.fvt, "lala", new SFPoint(n2, n3), bzp2.cM().kCZ.arQ.ang, bsp3, sFSkillExtension$ExtensionType);
            this.c(het2);
            this.dAD.put(sFSkillExtension$ExtensionType, het2);
            n3 += n4;
        }
    }

    @Override
    public void cK() {
        super.cK();
    }

    @Override
    protected void G() {
        int n2 = 0;
        for (Map.Entry entry : this.dAD.entrySet()) {
            het het2 = (het)entry.getValue();
            if (het2.aGh()) {
                het2.hWi.b(this.dah.cM().kCZ.arR);
                ++n2;
                this.dAE = (SFSkillExtension$ExtensionType)((Object)entry.getKey());
                continue;
            }
            het2.hWi.b(this.dah.cM().kCZ.arQ);
        }
        if (n2 == 0) {
            this.dAE = null;
        }
    }
}

