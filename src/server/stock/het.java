// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class het
extends ids {
    public int ResourceType;
    public final SFSkillExtension$ExtensionType hWh;
    private final SFPoint anf;
    public final att hWi;
    final /* synthetic */ bzp dah;

    public het(bzp bzp2, hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        this.dah = bzp2;
        super(hnf2, string, sFPoint, sFSize, bsp2);
        this.hWh = sFSkillExtension$ExtensionType;
        this.anf = sFPoint;
        int n2 = 0;
        int n3 = 0;
        lzk lzk2 = bzp2.cM().kCZ.arQ;
        this.hWi = new att(this.fvt, (String)null, new SFPoint(n2, n3), null, lzk2);
        this.c(this.hWi);
        att att2 = new att(this.fvt, (String)null, new SFPoint(n2 + 24, n3 + 8), null, bzp.a(bzp2, this.hWh));
        this.c(att2);
        dck dck2 = new dck(this.fvt, null, new SFPoint(n2 + 56, n3 + 8), new SFSize(420, 20), bzp2.cM().kDF, bzp.b(bzp2, this.hWh));
        this.c(dck2);
    }

    @Override
    public void A() {
        super.A();
    }

    @Override
    protected void G() {
    }

    @Override
    public void cK() {
        super.cK();
    }
}

