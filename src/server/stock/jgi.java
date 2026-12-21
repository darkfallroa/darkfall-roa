// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.JOptionPane;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class jgi
extends lbc {
    private lja jzq = null;
    private frh jzr = new frh();

    public jgi() {
        this.jzr.setVisible(true);
        this.jzr.a(this);
    }

    public void doTick(SFGameTime sFGameTime) {
        this.yE();
    }

    public void a(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caF() == 4096) {
            int n2 = this.kTE.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                kot kot2 = null;
                kot2 = (kot)this.kTE.get(i2);
                if (kot2.fa() != 301) continue;
                ((ljk)kot2).ac((gky)sFMessageBase);
            }
        } else {
            int n3 = this.kTE.size();
            for (int i3 = 0; i3 < n3; ++i3) {
                kot kot3 = null;
                kot3 = (kot)this.kTE.get(i3);
                if (kot3.fa() != 12) continue;
                ((cod)kot3).ac(sFMessageBase);
            }
        }
    }

    public void actionPerformed(ActionEvent actionEvent) {
        dkh.c(0, "", "Action!");
    }

    @Override
    public void b(kot kot2) {
        super.b(kot2);
        if (kot2.fa() == 14) {
            this.jzq = (lja)kot2;
        }
    }

    public void yE() {
        this.bPR();
        kot kot2 = null;
        int n2 = this.kTD.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            kot2 = (kot)this.kTD.get(i2);
            if (kot2.fa() == 301 && !kot2.isEmpty()) {
                this.d((ljk)kot2);
                continue;
            }
            if (kot2.fa() != 28 || kot2.isEmpty()) continue;
            this.a((iqt)kot2);
        }
    }

    private void bPR() {
        if (this.jzq != null) {
            while (!this.jzq.isEmpty()) {
                this.jzr.a(this.jzq.cmv());
            }
        }
    }

    private void d(ljk ljk2) {
        while (!ljk2.isEmpty()) {
            fqn fqn2;
            gky gky2 = (gky)ljk2.getObject();
            if (gky2 == null) continue;
            if (gky2.caC() == 4126 && (fqn2 = (fqn)gky2).aSX() != null) {
                fqn2.aSX().a(fqn2.aSY(), fqn2.getData());
            }
            if (gky2.caC() == 4098) {
                this.d((bim)gky2);
            }
            if (gky2.bfo() == 19) {
                this.jzr.bp(gky2.getPosition());
                this.jzr.bq(gky2.getRotation());
            }
            if (gky2.caC() == 4125) {
                this.jzr.a((kap)gky2);
            }
            if (gky2.caC() != 4097 || gky2.bfy() == null) continue;
            gky2.bfy().z(gky2);
        }
    }

    private void d(bim bim2) {
        if (bim2.NK()) {
            if (bim2.getMessageType() == 2) {
                JOptionPane.showMessageDialog(this.jzr.getContentPane(), bim2.NI(), bim2.NJ(), 0);
            } else if (bim2.getMessageType() == 1) {
                JOptionPane.showMessageDialog(this.jzr.getContentPane(), bim2.NI(), bim2.NJ(), 2);
            } else if (bim2.getMessageType() == 0) {
                try {
                    JOptionPane.showMessageDialog(this.jzr.getContentPane(), bim2.NI(), bim2.NJ(), 1);
                }
                catch (Exception exception) {
                    System.out.println("What fucking exception!! -->" + exception.getStackTrace());
                }
            } else if (bim2.getMessageType() == 3) {
                this.jzr.b(bim2);
                return;
            }
        }
        this.jzr.jx(bim2.NI());
        this.jzr.a(bim2);
    }

    private void a(iqt iqt2) {
        while (!iqt2.isEmpty()) {
            this.jzr.m((Map)iqt2.getObject());
        }
    }
}

