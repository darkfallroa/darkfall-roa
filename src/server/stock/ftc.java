// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

class ftc
implements ActionListener {
    final /* synthetic */ jah dB;

    ftc(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry object2 : hsj.bvN().entrySet()) {
            object = lut.N((Integer)object2.getKey()).toLowerCase();
            String[] stringArray = new String[]{"se_air_", "se_arc_", "se_em_", "se_fm_", "se_gm_", "se_lm_", "se_nm_", "se_sc_", "se_wat_", "se_wc_"};
            boolean bl2 = false;
            for (String string : stringArray) {
                if (!((String)object).contains(string)) continue;
                bl2 = true;
            }
            if (!bl2) continue;
            arrayList.add(object2.getKey());
        }
        for (Integer n2 : arrayList) {
            object = (SFSpecialEffect)hsj.bvN().get(n2);
            hsj.bvN().remove(n2);
            lut.I(lut.N(n2), n2);
        }
        jah.k(this.dB);
        jah.b(this.dB, "");
        JOptionPane.showMessageDialog(this.dB, "removed  " + arrayList.size() + " special effects!");
    }
}

