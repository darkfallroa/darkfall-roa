// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingle2DAudio;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class rao
extends kay {
    private static final int ckro = 100;
    private static final int ckrp = 20;
    private static final int ckrq = 10;
    private static final String ckrr = "gm_sound_";
    final SFGuiDarkfall ckrs;
    final kxb ckrt;
    private final kxb atoh;
    final ldc ckru;
    private final List ckrv = ner.rzj();
    final Map ckrw = ner.rzk();
    private final Map ckrx = ner.rzk();

    public rao(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(340, 160));
        this.ckrs = sFGuiDarkfall;
        this.wbp();
        int n = 10;
        int n2 = 110;
        int n3 = this.ovt() - n2 - 10;
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n), new SFSize(100, 20), sFGuiDarkfall.awwn, new nmc("Player name:").fjh()));
        this.ckrt = new kxb(sFGuiDarkfall, null, new SFPoint(n2, n), new SFSize(n3, 20), sFGuiDarkfall.awzs, 40, 100);
        this.aal(this.ckrt);
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n += 30), new SFSize(100, 20), sFGuiDarkfall.awwn, new nmc("Filter:").fjh()));
        this.atoh = new kxb(sFGuiDarkfall, null, new SFPoint(n2, n), new SFSize(n3, 20), sFGuiDarkfall.awzs, 40, 100);
        this.aal(this.atoh);
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n += 30), new SFSize(100, 20), sFGuiDarkfall.awwn, new nmc("Sound effect:").fjh()));
        this.ckru = new ldc(sFGuiDarkfall, null, new SFPoint(n2, n), new SFSize(n3, 20), sFGuiDarkfall.axcm, sFGuiDarkfall.axci, n3, null);
        this.aal(this.ckru);
        this.wbq();
        this.atoh.barz.mvk().aaa(true, new rap(this));
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() / 2 - 110, n += 40), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, new nmc("Play").fjh());
        lfp2.pti().aaa(true, new raq(this));
        this.aal(lfp2);
        lfp lfp3 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() / 2 + 10, n), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, new nmc("Stop").fjh());
        lfp3.pti().aaa(true, new rar(this));
        this.aal(lfp3);
    }

    private void wbp() {
        Map map2 = dox.jde();
        for (Map.Entry entry : map2.entrySet()) {
            String string;
            if (!(entry.getValue() instanceof SFSpecialEffectSingle2DAudio) || (string = SFSpecialEffectConstants.cch((Integer)entry.getKey())) == null || string.length() <= 0) continue;
            String string2 = ckrr + string;
            String string3 = new nmc(string2).fjh();
            if (string3 == null || string3.equals(string2) || this.ckrw.containsKey(string3)) {
                string3 = string;
            }
            this.ckrw.put(string3, string);
            this.ckrv.add(string3);
            String string4 = ((SFSpecialEffectSingle2DAudio)entry.getValue()).getXMLFileName();
            if (string4 == null) continue;
            this.ckrx.put(string3, string4.toLowerCase());
        }
        Collections.sort(this.ckrv);
    }

    void wbq() {
        String string = this.atoh != null ? this.atoh.barz.mvl() : null;
        string = string != null ? string.trim().toLowerCase() : "";
        this.ckru.bbll.pwi();
        int n = 0;
        int n2 = this.ckrv.size();
        for (int i = 0; i < n2; ++i) {
            String string2 = (String)this.ckrv.get(i);
            String string3 = (String)this.ckrw.get(string2);
            String string4 = (String)this.ckrx.get(string2);
            if (string.length() != 0 && string2.toLowerCase().indexOf(string) < 0 && (string3 == null || string3.toLowerCase().indexOf(string) < 0) && (string4 == null || string4.indexOf(string) < 0)) continue;
            this.ckru.bbll.bef(string2);
            ++n;
        }
        this.ckru.bbks.dem(n > 0 ? 0 : -1);
    }
}

