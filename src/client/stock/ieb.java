// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ieb
extends kuh {
    private boolean apue = false;
    private SFGuiDarkfall pxr = null;
    private jms apug = null;
    private kvo aoyk = null;
    private SFComponentText apun = null;
    private kyv apuo = null;
    private SFComponentText apup = null;
    private kyv apuq = null;
    private SFComponentText apur = null;
    private kyv apus = null;
    private SFComponentText aput = null;
    private kvp[] apuu = null;

    public ieb(SFGuiDarkfall sFGuiDarkfall, jms jms2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.annr.anaa.btxx, sFGuiDarkfall.anqp);
        this.pxr = sFGuiDarkfall;
        this.apug = jms2;
        this.apun = new SFComponentText(this.pxr, null, this.pxr.annr.anax.getLocation(), this.pxr.annr.anax.getSize(), this.pxr.awxk, nfb.bqua.fjh());
        this.apuo = new kyv(this.pxr, null, this.pxr.annr.anay.getLocation(), this.pxr.annr.anay.getSize(), this.pxr.awxl, "", "The name of the defender clan", this.pxr.axbv);
        this.apup = new SFComponentText(this.pxr, null, this.pxr.annr.anaz.getLocation(), this.pxr.annr.anaz.getSize(), this.pxr.awxk, nfb.bqub.fjh());
        this.apuq = new kyv(this.pxr, null, this.pxr.annr.anba.getLocation(), this.pxr.annr.anba.getSize(), this.pxr.awxl, "", "The number of walls protecting the defender's holding", this.pxr.axbv);
        this.apur = new SFComponentText(this.pxr, null, this.pxr.annr.anbd.getLocation(), this.pxr.annr.anbd.getSize(), this.pxr.awxk, nfb.bquc.fjh());
        this.apus = new kyv(this.pxr, null, this.pxr.annr.anbe.getLocation(), this.pxr.annr.anbe.getSize(), this.pxr.awxl, "", new String[]{"The number of clans challenging the holding", "(Including your clan)"}, this.pxr.axbv);
        this.aput = new SFComponentText(this.pxr, null, this.pxr.annr.anbf.getLocation(), this.pxr.annr.anbf.getSize(), this.pxr.awxk, nfb.bqud.fjh());
        this.apuu = new kvp[5];
    }

    private void mxo() {
        if (this.oxp().contains(this.aoyk)) {
            this.aoyk.ous();
        }
        if (this.oxp().contains(this.apun)) {
            this.apun.ous();
        }
        if (this.oxp().contains(this.apuo)) {
            this.apuo.ous();
        }
        if (this.oxp().contains(this.apup)) {
            this.apup.ous();
        }
        if (this.oxp().contains(this.apuq)) {
            this.apuq.ous();
        }
        if (this.oxp().contains(this.apur)) {
            this.apur.ous();
        }
        if (this.oxp().contains(this.apus)) {
            this.apus.ous();
        }
        if (this.oxp().contains(this.aput)) {
            this.aput.ous();
        }
        for (int i = 0; i < this.apuu.length; ++i) {
            if (this.apuu[i] == null || !this.oxp().contains(this.apuu[i])) continue;
            this.apuu[i].ous();
        }
    }

    private void mxp() {
        int n;
        this.mxo();
        this.aoyk = new kvo((kbr)this.pxr, null, SFPoint.ZERO, this.ovl(), this.pxr.annr.anaa);
        this.aal(this.aoyk);
        int n2 = this.apug.ogm() - this.apug.ogn();
        if (n2 < 0) {
            n2 = 0;
        }
        this.apuo.bdx(this.apug.elm());
        this.apuq.bdx(Integer.toString(n2));
        this.apus.bdx(Integer.toString(this.apug.eoh()));
        String[] stringArray = new String[this.apug.ogk() == SFManagerForConquest$ChallengePhase.PhaseTwo ? 2 : 1];
        stringArray[0] = "The number of walls protecting the challenged holding";
        if (this.apug.ogk() == SFManagerForConquest$ChallengePhase.PhaseTwo) {
            stringArray[1] = "The defender's bind-stone is " + (n2 > 0 ? "invulnerable" : "vulnerable") + " to attack!";
        }
        String[] stringArray2 = new String[this.apug.ogk() == SFManagerForConquest$ChallengePhase.SiegeStonePlacement ? 3 : (this.apug.ogp() ? 2 : 1)];
        stringArray2[0] = "The number of siege-stones your clan has placed around the challenged holding";
        if (this.apug.ogk() == SFManagerForConquest$ChallengePhase.SiegeStonePlacement) {
            stringArray2[1] = "Minimum required: " + Integer.toString(this.apug.ogq());
            stringArray2[2] = "Maximum allowed: " + Integer.toString(this.apug.ogr());
        } else if (this.apug.ogp()) {
            stringArray2[1] = "Your siege-stones are vulnerable to attack!";
        }
        this.apuq.abq(stringArray);
        for (n = 0; n < (this.apug.ogk() == SFManagerForConquest$ChallengePhase.SiegeStonePlacement ? this.apug.ogr() : this.apug.ogs()); ++n) {
            nkh nkh2 = null;
            String[] stringArray3 = null;
            if (n < this.apug.ekh()) {
                nkh2 = this.apug.ogp() ? this.pxr.annr.anal : this.pxr.annr.anak;
                stringArray3 = new String[]{"A siege-stone that your clan has placed in the challenge", "Your siege-stones are " + (this.apug.ogp() ? "vulnerable" : "invulnerable") + " to attack!"};
            } else if (n < this.apug.ogs()) {
                nkh2 = this.pxr.annr.anaj;
                stringArray3 = new String[]{"A siege-stone that your clan had placed in the challenge", "This siege-stone has been destroyed!"};
            } else {
                nkh2 = this.pxr.annr.anai;
                stringArray3 = new String[]{"A potential siege-stone that your clan can place in the challenge", this.apug.ekh() >= this.apug.ogq() ? "You have placed enough siege-stones to remain in the challenge!" : "You must place at least " + this.apug.ogq() + " siege-stone" + (this.apug.ogq() == 1 ? " " : "s ") + "to remain in the challenge!"};
            }
            int n3 = this.pxr.annr.anbn;
            Objects.requireNonNull(this.pxr.annr);
            int n4 = n3 - 20 * (n + 1);
            SFPoint sFPoint = new SFPoint(n4, this.pxr.annr.anbl);
            Objects.requireNonNull(this.pxr.annr);
            Objects.requireNonNull(this.pxr.annr);
            this.apuu[n] = new kvp(this.pxr, null, sFPoint, new SFSize(20, 20), nkh2, stringArray3, this.pxr.axbv);
        }
        this.aal(this.apun);
        this.aal(this.apuo);
        this.aal(this.apup);
        this.aal(this.apuq);
        this.aal(this.apur);
        this.aal(this.apus);
        this.aal(this.aput);
        for (n = 0; n < this.apuu.length; ++n) {
            if (this.apuu[n] == null) continue;
            this.aal(this.apuu[n]);
        }
        this.apuq.aab(n2 > 0 ? this.pxr.awxn : this.pxr.awxo);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.mxp();
    }

    @Override
    public void cne() {
        this.mxo();
        super.cne();
    }
}

