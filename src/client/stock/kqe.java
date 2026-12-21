// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class kqe
extends kay {
    private final kvo azpy;
    private final SFComponentText azpz;
    jzy azqa;
    final /* synthetic */ kqa azqb;

    public kqe(kqa kqa2, kbr kbr2, String string, jzy jzy2) {
        this.azqb = kqa2;
        super(kbr2, string, SFPoint.ZERO, SFSize.btwg);
        this.azqa = jzy2;
        this.azpy = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, jzy2.fja());
        this.aal(this.azpy);
        this.azpz = new SFComponentText(kbr2, null, SFPoint.ZERO, SFSize.btwg, kqa2.azpn.azqi, "");
        if (kqa2.azpn.azqh) {
            this.aal(this.azpz);
        }
        this.mrg();
    }

    public void aab(jzy jzy2) {
        this.azqa = jzy2;
    }

    private void mrg() {
        nkh nkh2 = this.azqa.fja();
        String string = this.azqa.getName();
        this.azpz.bdx(string);
        int n = nkh2.btxx.W + this.azqb.azpn.azqf.X * 2;
        int n2 = this.axfv.aaa(this.azqb.azpn.azqi.bapz, string, true, n, true);
        this.ahm(nkh2.btxx.W + this.azqb.azpn.azqf.X * 2, nkh2.btxx.H + n2 + this.azqb.azpn.azqf.Y * 2);
        this.azpy.abk(this.azqb.azpn.azqf);
        this.azpy.aak(nkh2.btxx);
        this.azpy.abi(1.0f, 1.0f);
        this.azpz.ahl(0, this.azqb.azpn.azqf.Y + nkh2.btxx.H);
        this.azpz.ahm(n, n2);
    }

    @Override
    public void lzu() {
        LinkedList linkedList = new LinkedList();
        this.azqa.adk(linkedList);
        this.axfv.aaa(this.azqa.fja(), linkedList);
    }
}

