// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

class oan
implements ActionListener {
    final /* synthetic */ oac bwmv;

    oan(oac oac2) {
        this.bwmv = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwmv.bwkn.clear();
        for (Map.Entry entry : SFGamelogicInfo.sdw().entrySet()) {
            if (!((String)entry.getValue()).toLowerCase().contains(this.bwmv.bwkk.getText().toLowerCase())) continue;
            ngk ngk2 = SFDarkfallConfig.bqp((String)entry.getKey());
            this.bwmv.bwkn.add(new Point(ngk2.qdc(), 31 - ngk2.qdd()));
        }
        this.bwmv.tgp();
    }
}

