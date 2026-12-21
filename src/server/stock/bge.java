// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class bge
extends AbstractAction {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bdl cpN;

    bge(bdl bdl2) {
        this.cpN = bdl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)bdl.s(this.cpN).getSelectedItem();
        if (string == null || string.trim().equals("")) {
            return;
        }
        int n2 = huz.mK(string);
        if (n2 <= 0) {
            return;
        }
        String string2 = (String)bdl.w(this.cpN).getSelectedItem();
        if (string2 == null || string2.trim().equals("")) {
            return;
        }
        int n3 = huz.mL(string2);
        if (n3 <= 0) {
            return;
        }
        switch (n2) {
            case 1: {
                int n4 = bdl.x(this.cpN).getType(bdl.t(this.cpN).getText());
                if (n4 <= 0) {
                    return;
                }
                int n5 = bdl.n(this.cpN).getType(bdl.v(this.cpN).getText());
                if (n5 <= 0) {
                    return;
                }
                float f2 = bdl.b(this.cpN, bdl.y(this.cpN).getText());
                bdl.z(this.cpN).reset();
                bdl.z(this.cpN).fS(n2);
                bdl.z(this.cpN).fT(n3);
                bdl.z(this.cpN).ab(n4);
                bdl.z(this.cpN).au(n5);
                bdl.z(this.cpN).bC(f2);
                break;
            }
            case 2: {
                int n6 = bdl.n(this.cpN).getType(bdl.v(this.cpN).getText());
                if (n6 <= 0) {
                    return;
                }
                float f3 = bdl.b(this.cpN, bdl.y(this.cpN).getText());
                bdl.z(this.cpN).reset();
                bdl.z(this.cpN).fS(n2);
                bdl.z(this.cpN).fT(n3);
                bdl.z(this.cpN).au(n6);
                bdl.z(this.cpN).bC(f3);
                break;
            }
            case 3: {
                int n7 = bdl.c(this.cpN).getType(bdl.u(this.cpN).getText());
                if (n7 <= 0) {
                    return;
                }
                float f4 = bdl.b(this.cpN, bdl.y(this.cpN).getText());
                bdl.z(this.cpN).reset();
                bdl.z(this.cpN).fS(n2);
                bdl.z(this.cpN).fT(n3);
                bdl.z(this.cpN).S(n7);
                bdl.z(this.cpN).bC(f4);
                break;
            }
            case 4: {
                String string3 = (String)bdl.A(this.cpN).getSelectedItem();
                int n8 = nc.ai(string3);
                if (n8 <= 0) {
                    return;
                }
                String string4 = (String)bdl.B(this.cpN).getSelectedItem();
                int n9 = nc.ak(string4);
                if (n9 < 0) {
                    return;
                }
                if ((n8 = nc.k(n8, n9)) <= 0) {
                    return;
                }
                float f5 = bdl.b(this.cpN, bdl.y(this.cpN).getText());
                bdl.z(this.cpN).reset();
                bdl.z(this.cpN).fS(n2);
                bdl.z(this.cpN).fT(n3);
                bdl.z(this.cpN).fU(n8);
                bdl.z(this.cpN).bC(f5);
                break;
            }
            case 5: {
                String string5 = (String)bdl.A(this.cpN).getSelectedItem();
                int n10 = nc.ai(string5);
                if (n10 <= 0) {
                    return;
                }
                String string6 = (String)bdl.B(this.cpN).getSelectedItem();
                int n11 = nc.ak(string6);
                if (n11 < 0) {
                    return;
                }
                if (n11 != 0 && !nc.bl(n10)) {
                    return;
                }
                if ((n10 = nc.k(n10, n11)) <= 0) {
                    return;
                }
                float f6 = bdl.b(this.cpN, bdl.y(this.cpN).getText());
                bdl.z(this.cpN).reset();
                bdl.z(this.cpN).fS(n2);
                bdl.z(this.cpN).fT(n3);
                bdl.z(this.cpN).fU(n10);
                bdl.z(this.cpN).bC(f6);
                break;
            }
            case 6: {
                int n12 = bdl.n(this.cpN).getType(bdl.v(this.cpN).getText());
                if (n12 <= 0) {
                    return;
                }
                bdl.z(this.cpN).reset();
                bdl.z(this.cpN).fS(n2);
                bdl.z(this.cpN).fT(n3);
                bdl.z(this.cpN).au(n12);
                break;
            }
            default: {
                if (!s) {
                    throw new AssertionError();
                }
                return;
            }
        }
        bdl.a(this.cpN).aXn();
    }

    static {
        s = !bdl.class.desiredAssertionStatus();
    }
}

