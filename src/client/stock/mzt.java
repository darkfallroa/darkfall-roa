// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

class mzt
extends AbstractAction {
    static final /* synthetic */ boolean bohk;
    final /* synthetic */ mzp bohl;

    mzt(mzp mzp2) {
        this.bohl = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)this.bohl.bogt.getSelectedItem();
        if (string == null || string.trim().equals("")) {
            return;
        }
        int n = azs.afg(string);
        if (n <= 0) {
            return;
        }
        String string2 = (String)this.bohl.bogu.getSelectedItem();
        if (string2 == null || string2.trim().equals("")) {
            return;
        }
        int n2 = azs.afh(string2);
        if (n2 <= 0) {
            return;
        }
        switch (n) {
            case 1: {
                int n3 = this.bohl.caw.arm(this.bohl.bogo.getText());
                if (n3 <= 0) {
                    return;
                }
                int n4 = this.bohl.kps.arm(this.bohl.bogq.getText());
                if (n4 <= 0) {
                    return;
                }
                float f = this.bohl.bpv(this.bohl.bogr.getText());
                this.bohl.bohf.reset();
                this.bohl.bohf.aom(n);
                this.bohl.bohf.aon(n2);
                this.bohl.bohf.ans(n3);
                this.bohl.bohf.aep(n4);
                this.bohl.bohf.acj(f);
                break;
            }
            case 2: {
                int n5 = this.bohl.kps.arm(this.bohl.bogq.getText());
                if (n5 <= 0) {
                    return;
                }
                float f = this.bohl.bpv(this.bohl.bogr.getText());
                this.bohl.bohf.reset();
                this.bohl.bohf.aom(n);
                this.bohl.bohf.aon(n2);
                this.bohl.bohf.aep(n5);
                this.bohl.bohf.acj(f);
                break;
            }
            case 3: {
                int n6 = this.bohl.ResourceTree.arm(this.bohl.bogp.getText());
                if (n6 <= 0) {
                    return;
                }
                float f = this.bohl.bpv(this.bohl.bogr.getText());
                this.bohl.bohf.reset();
                this.bohl.bohf.aom(n);
                this.bohl.bohf.aon(n2);
                this.bohl.bohf.aai(n6);
                this.bohl.bohf.acj(f);
                break;
            }
            case 4: {
                String string3 = (String)this.bohl.bogv.getSelectedItem();
                int n7 = SFAttributeTypes.ace(string3);
                if (n7 <= 0) {
                    return;
                }
                String string4 = (String)this.bohl.bogw.getSelectedItem();
                int n8 = SFAttributeTypes.acg(string4);
                if (n8 < 0) {
                    return;
                }
                if ((n7 = SFAttributeTypes.aan(n7, n8)) <= 0) {
                    return;
                }
                float f = this.bohl.bpv(this.bohl.bogr.getText());
                this.bohl.bohf.reset();
                this.bohl.bohf.aom(n);
                this.bohl.bohf.aon(n2);
                this.bohl.bohf.ani(n7);
                this.bohl.bohf.acj(f);
                break;
            }
            case 5: {
                String string5 = (String)this.bohl.bogv.getSelectedItem();
                int n9 = SFAttributeTypes.ace(string5);
                if (n9 <= 0) {
                    return;
                }
                String string6 = (String)this.bohl.bogw.getSelectedItem();
                int n10 = SFAttributeTypes.acg(string6);
                if (n10 < 0) {
                    return;
                }
                if (n10 != 0 && !SFAttributeTypes.aec(n9)) {
                    return;
                }
                if ((n9 = SFAttributeTypes.aan(n9, n10)) <= 0) {
                    return;
                }
                float f = this.bohl.bpv(this.bohl.bogr.getText());
                this.bohl.bohf.reset();
                this.bohl.bohf.aom(n);
                this.bohl.bohf.aon(n2);
                this.bohl.bohf.ani(n9);
                this.bohl.bohf.acj(f);
                break;
            }
            case 6: {
                int n11 = this.bohl.kps.arm(this.bohl.bogq.getText());
                if (n11 <= 0) {
                    return;
                }
                this.bohl.bohf.reset();
                this.bohl.bohf.aom(n);
                this.bohl.bohf.aon(n2);
                this.bohl.bohf.aep(n11);
                break;
            }
            default: {
                if (!bohk) {
                    throw new AssertionError();
                }
                return;
            }
        }
        this.bohl.bnxs.rvb();
    }

    static {
        bohk = !mzp.class.desiredAssertionStatus();
    }
}

