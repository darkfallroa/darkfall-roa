// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Map;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;

class ozn
implements ActionListener {
    final /* synthetic */ ozk bzgl;

    ozn(ozk ozk2) {
        this.bzgl = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry object2 : SFGamelogicInfo.jde().entrySet()) {
            object = SFSpecialEffectConstants.cch((Integer)object2.getKey()).toLowerCase();
            String[] stringArray = new String[]{"se_air_", "se_arc_", "se_em_", "se_fm_", "se_gm_", "se_lm_", "se_nm_", "se_sc_", "se_wat_", "se_wc_"};
            boolean bl = false;
            for (String string : stringArray) {
                if (!((String)object).contains(string)) continue;
                bl = true;
            }
            if (!bl) continue;
            arrayList.add((Integer)object2.getKey());
        }
        for (Integer n : arrayList) {
            object = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
            SFGamelogicInfo.jde().remove(n);
            SFSpecialEffectConstants.aan(SFSpecialEffectConstants.cch(n), n);
        }
        this.bzgl.tux();
        this.bzgl.bwm("");
        JOptionPane.showMessageDialog(this.bzgl, "removed  " + arrayList.size() + " special effects!");
    }
}

