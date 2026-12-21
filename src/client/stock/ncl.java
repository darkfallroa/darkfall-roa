// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView$OperationTypes;
import spenefett.util.SFGamelogicInfo;

public class ncl
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bonk;

    public ncl(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonk = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bonk.bomp.getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        String string2 = (String)this.bonk.bomo.getSelectedItem();
        SFXMLVerifierPropertyView$OperationTypes sFXMLVerifierPropertyView$OperationTypes = SFXMLVerifierPropertyView$OperationTypes.getOperationType(string2);
        if (sFXMLVerifierPropertyView$OperationTypes == null) {
            return;
        }
        switch (sFXMLVerifierPropertyView$OperationTypes.ordinal()) {
            case 0: {
                if (this.bonk.bomq.isSelected()) {
                    String string3 = this.bonk.bnxs.ruv();
                    if (string3 == null) {
                        nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is null.");
                        return;
                    }
                    int n = SFGamelogicInfo.sby().arm(string3);
                    if (n <= 0) {
                        nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is invalid.");
                        return;
                    }
                    this.bonk.bomn.abk(string, n);
                    break;
                }
                this.bonk.bomn.abk(string, 0);
                break;
            }
            case 1: 
            case 2: {
                if (this.bonk.bomq.isSelected()) {
                    String string4 = this.bonk.bnxs.ruw();
                    if (string4 == null) {
                        nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedSkill is null.");
                        return;
                    }
                    int n = SFGamelogicInfo.sbz().arm(string4);
                    if (n <= 0) {
                        nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedSkill is invalid.");
                        return;
                    }
                    this.bonk.bomn.abl(string, n);
                    break;
                }
                this.bonk.bomn.abl(string, 0);
                break;
            }
            case 3: {
                this.bonk.bomn.bpz(string);
                break;
            }
            case 4: {
                this.bonk.bomn.bqc(string);
                break;
            }
            case 5: {
                this.bonk.bomn.ryd();
                break;
            }
            case 6: {
                this.bonk.bomn.rye();
                break;
            }
            case 7: {
                this.bonk.bomn.ryc();
                break;
            }
            case 8: {
                String string5 = this.bonk.bnxs.ruv();
                if (string5 == null) {
                    nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is null.");
                    return;
                }
                int n = SFGamelogicInfo.sby().arm(string5);
                if (n <= 0) {
                    nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is invalid.");
                    return;
                }
                this.bonk.bomn.abj(this.bonk.bonb, n);
                break;
            }
            default: {
                nhv.aav(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() Invalid operationtype found: " + String.valueOf((Object)sFXMLVerifierPropertyView$OperationTypes));
                return;
            }
        }
    }
}

