// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;

class itn
implements ActionListener {
    final /* synthetic */ dsl jfL;

    itn(dsl dsl2) {
        this.jfL = dsl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = dsl.a(this.jfL).getText();
        if (string != null && string.trim() == "") {
            string = null;
        }
        int n2 = -1;
        String string2 = dsl.b(this.jfL).getText();
        if (string2 != null && string2.trim() != "") {
            try {
                n2 = Integer.parseInt(string2);
            }
            catch (NumberFormatException numberFormatException) {
                n2 = -1;
            }
        }
        dsl.a(this.jfL, dsl.c(this.jfL).j(string, n2));
        DefaultListModel defaultListModel = new DefaultListModel();
        for (int i2 = 0; i2 < dsl.d(this.jfL).size(); ++i2) {
            defaultListModel.addElement(dsl.d(this.jfL).get(i2));
        }
        dsl.e(this.jfL).setModel(defaultListModel);
        if (dsl.d(this.jfL).size() <= 10) {
            dsl.e(this.jfL).setVisibleRowCount(dsl.d(this.jfL).size());
        } else {
            dsl.e(this.jfL).setVisibleRowCount(10);
        }
    }
}

