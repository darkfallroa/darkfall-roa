// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class iwy
extends kay {
    private boolean wxl;
    private double inp;
    private final SFComponentText asmw;
    private final SFComponentText asmx;
    private final SFComponentText asmy;
    private final SFComponentText asmz;
    final /* synthetic */ iwr asna;

    public iwy(iwr iwr2, SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, dhn dhn2) {
        this.asna = iwr2;
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.wxl = false;
        this.inp = 0.0;
        int n = 90;
        int n2 = 5;
        int n3 = 125;
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, 24), sFGuiDarkfall.awub, nfb.brtp.fjh());
        this.aal(sFComponentText);
        String string = SFSkillConstants.bwo(dhn2.aod());
        this.asmw = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n += sFComponentText.ovt(), n2), new SFSize(500, 24), sFGuiDarkfall.awub, nfb.brtq.aad(new nly(string), new nls(dhn2.iqk())).fjh());
        this.aal(this.asmw);
        n = 90;
        sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2 += 18), new SFSize(n3, 24), sFGuiDarkfall.awub, nfb.brto.fjh());
        this.aal(sFComponentText);
        this.inp = Math.max(0.0, Math.ceil(dhn2.fns())) * 60.0;
        this.asmx = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n += sFComponentText.ovt(), n2), new SFSize(500, 24), sFGuiDarkfall.awub, SFGameTime.getFormatedTimeRemaining(this.inp));
        this.aal(this.asmx);
        n = 90;
        sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2 += 18), new SFSize(n3, 24), sFGuiDarkfall.awub, nfb.brtn.fjh());
        this.aal(sFComponentText);
        this.asmy = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n += sFComponentText.ovt(), n2), new SFSize(500, 24), sFGuiDarkfall.awub, "" + SFSkillConstants.aad(dhn2.wxo, string.toLowerCase().contains("mastery")));
        this.aal(this.asmy);
        n = 90;
        sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2 += 18), new SFSize(n3, 24), sFGuiDarkfall.awub, nfb.brti.fjh());
        this.aal(sFComponentText);
        this.asmz = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n += sFComponentText.ovt(), n2), new SFSize(500, 24), sFGuiDarkfall.awub, iwr2.aslp.format(dhn2.wxo));
        this.aal(this.asmz);
        n2 += 20;
        if (dhn2.isActive()) {
            this.nom();
            this.bgf();
        }
        this.ddx(n2);
        this.abo(sjj.cwcw);
    }

    @Override
    public void cne() {
        super.cne();
    }

    public void nom() {
        this.wxl = true;
    }

    public void aac(dhn dhn2) {
        if (dhn2 == null) {
            return;
        }
        String string = SFSkillConstants.bwo(dhn2.aod());
        boolean bl = string.toLowerCase().contains("mastery");
        this.asmy.bdx("" + SFSkillConstants.aad(dhn2.wxo, bl));
        this.asmz.bdx(this.asna.aslp.format(dhn2.wxo));
        this.inp = Math.max(0.0, Math.ceil(dhn2.fns())) * 60.0;
        this.asmx.bdx(SFGameTime.getFormatedTimeRemaining(this.inp));
    }

    public void reset() {
        this.wxl = false;
    }

    void bgf() {
        this.asna.wab();
        if (!this.wxl) {
            return;
        }
        dhn dhn2 = this.asna.anzq.mfz().aofu.onb();
        if (dhn2 == null) {
            return;
        }
        this.inp = Math.max(0.0, Math.ceil(dhn2.fns())) * 60.0;
        this.asmx.bdx(SFGameTime.getFormatedTimeRemaining(this.inp));
        String string = SFSkillConstants.bwo(dhn2.aod());
        boolean bl = string.toLowerCase().contains("mastery");
        this.asmy.bdx("" + SFSkillConstants.aad(dhn2.wxo, bl));
        this.asmz.bdx(this.asna.aslp.format(dhn2.wxo));
    }
}

