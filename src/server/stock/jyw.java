// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

class jyw
implements ActionListener {
    final /* synthetic */ jyb ejd;

    jyw(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.ejd.jUq.clear();
        for (Map.Entry entry : hsj.bwC().entrySet()) {
            if (!((String)entry.getValue()).toLowerCase().contains(this.ejd.bmC.getText().toLowerCase())) continue;
            o o2 = hip.lH((String)entry.getKey());
            this.ejd.jUq.add(new Point(o2.getX(), 31 - o2.getY()));
        }
        jyb.a(this.ejd);
    }
}

