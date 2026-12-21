// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.JOptionPane;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class nvk
extends mav {
    private mea bvzn = null;
    private nvt bvzo = new nvt();

    public nvk() {
        this.bvzo.setVisible(true);
        this.bvzo.aaa(this);
    }

    public void doTick(SFGameTime sFGameTime) {
        this.abk();
    }

    public void aaa(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kov() == 4096) {
            int n = this.biyv.size();
            for (int i = 0; i < n; ++i) {
                mcz mcz2 = null;
                mcz2 = (mcz)this.biyv.get(i);
                if (mcz2.qtc() != 301) continue;
                ((men)mcz2).abn((hge)sFMessageBase);
            }
        } else {
            int n = this.biyv.size();
            for (int i = 0; i < n; ++i) {
                mcz mcz3 = null;
                mcz3 = (mcz)this.biyv.get(i);
                if (mcz3.qtc() != 12) continue;
                ((meg)mcz3).abn(sFMessageBase);
            }
        }
    }

    public void actionPerformed(ActionEvent actionEvent) {
        nhv.aav(0, "", "Action!");
    }

    @Override
    public void aaa(mcz mcz2) {
        super.aaa(mcz2);
        if (mcz2.qtc() == 14) {
            this.bvzn = (mea)mcz2;
        }
    }

    public void abk() {
        this.sys();
        mcz mcz2 = null;
        int n = this.biyu.size();
        for (int i = 0; i < n; ++i) {
            mcz2 = (mcz)this.biyu.get(i);
            if (mcz2.qtc() == 301 && !mcz2.isEmpty()) {
                this.aaa((men)mcz2);
                continue;
            }
            if (mcz2.qtc() != 28 || mcz2.isEmpty()) continue;
            this.aaa((mej)mcz2);
        }
    }

    private void sys() {
        if (this.bvzn != null) {
            while (!this.bvzn.isEmpty()) {
                this.bvzo.aab(this.bvzn.qtu());
            }
        }
    }

    private void aaa(men men2) {
        while (!men2.isEmpty()) {
            hgc hgc2;
            hge hge2 = (hge)men2.qtt();
            if (hge2 == null) continue;
            if (hge2.kor() == 4126 && (hgc2 = (hgc)hge2).lrt() != null) {
                hgc2.lrt().aaa(hgc2.lru(), hgc2.lrv());
            }
            if (hge2.kor() == 4098) {
                this.aaa((hhc)hge2);
            }
            if (hge2.lrz() == 19) {
                this.bvzo.adn(hge2.getPosition());
                this.bvzo.akx(hge2.getRotation());
            }
            if (hge2.kor() == 4125) {
                this.bvzo.aaa((hga)hge2);
            }
            if (hge2.kor() != 4097 || hge2.lsk() == null) continue;
            hge2.lsk().aad(hge2);
        }
    }

    private void aaa(hhc hhc2) {
        if (hhc2.lwb()) {
            if (hhc2.log() == 2) {
                JOptionPane.showMessageDialog(this.bvzo.getContentPane(), hhc2.lvz(), hhc2.lwa(), 0);
            } else if (hhc2.log() == 1) {
                JOptionPane.showMessageDialog(this.bvzo.getContentPane(), hhc2.lvz(), hhc2.lwa(), 2);
            } else if (hhc2.log() == 0) {
                try {
                    JOptionPane.showMessageDialog(this.bvzo.getContentPane(), hhc2.lvz(), hhc2.lwa(), 1);
                }
                catch (Exception exception) {
                    System.out.println("What fucking exception!! -->" + String.valueOf(exception.getStackTrace()));
                }
            } else if (hhc2.log() == 3) {
                this.bvzo.aac(hhc2);
                return;
            }
        }
        this.bvzo.buv(hhc2.lvz());
        this.bvzo.aab(hhc2);
    }

    private void aaa(mej mej2) {
        while (!mej2.isEmpty()) {
            this.bvzo.abo((Map)mej2.qtt());
        }
    }
}

