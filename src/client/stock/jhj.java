// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderLength;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhj
extends jhb {
    private ipi atxb;

    public jhj(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, 0, ndk2);
    }

    @Override
    protected final SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    protected void aaa(ipi ipi2, int n) {
        this.atxb = ipi2;
        if (!this.Initialized) {
            this.bal(true);
            this.Initialized = true;
        }
        this.atul.pvh().ahi(n);
        this.atul.pvh().ahg(n);
        super.aaa(ipi2, n);
    }

    @Override
    protected void nwg() {
        if (this.atxb == null) {
            return;
        }
        super.nwg();
    }

    @Override
    protected void nwe() {
        if (this.atwe != null && this.atxb != null) {
            Object object2;
            if (this.atwc.size() > 0) {
                for (Object object2 : this.atwc) {
                    if (object2 == null) continue;
                    ((SFComponent)object2).ous();
                }
                this.atwc.clear();
            }
            hsc hsc2 = this.atxb.ngb();
            object2 = this.lyt();
            ArrayList arrayList = ner.rzj();
            if (this.atxb == null) {
                return;
            }
            this.lyt().aaa(hsc2, hsc2.mjw(), (List)arrayList);
            int n = 0;
            int n2 = 0;
            if (arrayList.size() > 0) {
                for (kdu kdu2 : arrayList) {
                    Object object3 = kdu2.axtg;
                    if (n > 1) {
                        if (kdu2.axtg.contains(nfb.brpe.fjh()) || n < 3 && kdu2.axtg.length() < 2) continue;
                        if (kdu2.axtg.contains("Weight:")) {
                            float f = hsc2.mka() / (float)hsc2.mjz();
                            if (!(f > 0.0f)) continue;
                            object3 = "Weight Each: " + f;
                        }
                        SFComponentText sFComponentText = new SFComponentText((kbr)object2, null, new SFPoint(5, n2), new SFSize(200, 20), this.lyt().awts, (String)object3);
                        this.atwe.aal(sFComponentText);
                        this.atwc.add(sFComponentText);
                        n2 += 15;
                    }
                    ++n;
                }
            }
            if (n2 > 100) {
                this.atwe.ddx(n2);
            }
        }
    }

    @Override
    public void nwh() {
        boolean bl = this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT);
        this.atsq = this.lyt().aaa(bl ? nfb.brox.fjh() : nfb.broy.fjh(), this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT) ? this.nwn() : this.nwo(), new kuw[]{atvl, atvm}, null, atvl, atvm, this.atvn);
    }

    private String nwn() {
        return nfb.brpa.aad(new nls((int)this.atul.pvh().oub()), this.atxb.ngb().mia(), new nly(String.valueOf(this.atwg.pvh().oub()))).fjh();
    }

    private String nwo() {
        return nfb.broz.aad(new nls((int)this.atul.pvh().oub()), this.atxb.ngb().mia(), new nly(String.valueOf(this.atwg.pvh().oub()))).fjh();
    }

    @Override
    public boolean nwi() {
        if (this.atxb == null || this.atwl == null) {
            return false;
        }
        if (this.atwl.equals((Object)SFMarketConstants$OrderLength.INSTANT)) {
            if (this.atvo == null) {
                axfu.bro("InstantItem is null");
                return false;
            }
            if (this.atvo.fto() == null) {
                axfu.bro("InstantItem ItemGUID is null");
                return false;
            }
            htz htz2 = this.lyt().mfz().aofz.aumq;
            if (!htz2.aad((hrv)this.atxb.ngb())) {
                this.lyt().mfz().aaa(new nlg[]{new nly("You cannot sell an item that is not in your backpack!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
                return false;
            }
            this.lyt().mfz().aoft.aad(this.atvo.nux(), this.atvo.fto(), this.atvo.nwm());
            return true;
        }
        htz htz3 = this.lyt().mfz().aofz.aumq;
        if (!htz3.aad((hrv)this.atxb.ngb())) {
            return false;
        }
        this.lyt().mfz().aoft.aaa(this.atxb.ngb(), this.atwl.getHours(), String.valueOf(this.atwg.pvh().oub()), new String[]{this.atxb.arip.mip()}, (int)this.atul.pvh().oub());
        return true;
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        if (sFComponent instanceof ipi) {
            if (!SFResourceConstants.bun(((ipi)sFComponent).nga().Type)) {
                return false;
            }
            ipi ipi2 = (ipi)sFComponent;
            if (!SFResourceConstants.aaa(ipi2.ngb())) {
                return false;
            }
            if (sFComponent instanceof ipi) {
                float f;
                float f2;
                return ((ipi)sFComponent).ngb().adb(1232) == null || !((double)(f2 = ((ipi)sFComponent).ngb().adb(1232).aom()) < (double)(f = ((ipi)sFComponent).ngb().adb(1234).aom()) * 0.25);
            }
        }
        return false;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }
}

