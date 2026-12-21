// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class isw
implements ActionListener {
    final /* synthetic */ dsl jfL;

    isw(dsl dsl2) {
        this.jfL = dsl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.jfL.setVisible(false);
    }
}

