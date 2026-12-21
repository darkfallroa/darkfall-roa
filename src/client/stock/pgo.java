// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pgo
implements ActionListener {
    final /* synthetic */ pfv caaq;

    pgo(pfv pfv2) {
        this.caaq = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        switch (this.caaq.bzxx) {
            case 1: {
                this.caaq.bzma.remove(this.caaq.bzyf);
                this.caaq.bzma.add((Component)this.caaq.bzyu, "Center");
                this.caaq.edl(1);
                this.caaq.bzyb.setVisible(false);
                this.caaq.bzma.revalidate();
                break;
            }
            case 2: {
                this.caaq.bzma.remove(this.caaq.bzyu);
                this.caaq.bzma.add((Component)this.caaq.bzyf, "Center");
                this.caaq.edl(2);
                this.caaq.bzyb.setVisible(false);
                this.caaq.bzma.revalidate();
            }
        }
    }
}

