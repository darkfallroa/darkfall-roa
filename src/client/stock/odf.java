// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class odf
implements ActionListener {
    final /* synthetic */ ocs bwuz;

    odf(ocs ocs2) {
        this.bwuz = ocs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.bwuz.bwuj != null) {
            return;
        }
        float f = Float.valueOf(this.bwuz.bwum.getText()).floatValue();
        if ((double)f == 0.0) {
            return;
        }
        int n = this.bwuz.bwsw.gba();
        this.bwuz.bwuh = this.bwuz.bwsw.gav().createCopy();
        this.bwuz.bwui = new nir();
        this.bwuz.bwui.acm(this.bwuz.bwsw.gax());
        mov mov2 = (mov)this.bwuz.bwdk.atj(2308);
        mov2.blu(this.bwuz.bwsw.getGUID());
        mov2.ayg(true);
        mov2.bjk(true);
        mov2.bnq(true);
        mov2.setPosition(this.bwuz.bwuh);
        mov2.setRotation(this.bwuz.bwui);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        mov2.setStartDirection(sFVector3);
        mov2.abt(1000.0f);
        mov2.aik(60.0f);
        mov2.axl(-f);
        mov2.anw((float)this.bwuz.bwdk.fcs().TotalTime);
        mov2.bnm(false);
        mov2.bno(false);
        mov2.aad(new SFGUID[0]);
        mov2.bnn(true);
        mov2.ahm(this.bwuz.bwsw.getGUID());
        mov2.bbw(this.bwuz.bwsw.getGUID());
        this.bwuz.bwuj = null;
        odg odg2 = new odg(this);
        this.bwuz.bwdk.aaa(mov2, odg2, null);
    }
}

