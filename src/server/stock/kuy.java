// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView$OperationTypes;

class kuy
extends AbstractAction {
    final /* synthetic */ jsg bjX;

    kuy(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = jsg.b(this.bjX).getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        String string2 = (String)jsg.c(this.bjX).getSelectedItem();
        SFXMLVerifierPropertyView$OperationTypes sFXMLVerifierPropertyView$OperationTypes = SFXMLVerifierPropertyView$OperationTypes.getOperationType(string2);
        if (sFXMLVerifierPropertyView$OperationTypes == null) {
            return;
        }
        switch (sFXMLVerifierPropertyView$OperationTypes) {
            case VERIFY_RESOURCE_FILES: {
                if (jsg.d(this.bjX).isSelected()) {
                    String string3 = jsg.e(this.bjX).aXh();
                    if (string3 == null) {
                        dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is null.");
                        return;
                    }
                    int n2 = hsj.bvJ().getType(string3);
                    if (n2 <= 0) {
                        dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is invalid.");
                        return;
                    }
                    jsg.f(this.bjX).z(string, n2);
                    break;
                }
                jsg.f(this.bjX).z(string, 0);
                break;
            }
            case VERIFY_SKILL_FILES: 
            case VERIFY_SKILL_TEST_FILES: {
                if (jsg.d(this.bjX).isSelected()) {
                    String string4 = jsg.e(this.bjX).aXi();
                    if (string4 == null) {
                        dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedSkill is null.");
                        return;
                    }
                    int n3 = hsj.bvK().getType(string4);
                    if (n3 <= 0) {
                        dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedSkill is invalid.");
                        return;
                    }
                    jsg.f(this.bjX).A(string, n3);
                    break;
                }
                jsg.f(this.bjX).A(string, 0);
                break;
            }
            case VERIFY_MONSTER_INVENTORY_FILES: {
                jsg.f(this.bjX).lp(string);
                break;
            }
            case VERIFY_VENDOR_SHOP_INVENTORY_FILES: {
                jsg.f(this.bjX).ls(string);
                break;
            }
            case VERIFY_OBJECTSTATEMANAGER_FILES: {
                jsg.f(this.bjX).bop();
                break;
            }
            case VERIFY_PAPERDOLLITEM_FILES: {
                jsg.f(this.bjX).boq();
                break;
            }
            case FIND_SUPERFLUOUS_FILES: {
                jsg.f(this.bjX).boo();
                break;
            }
            case CHANGE_RESOURCE_CONTENT: {
                String string5 = jsg.e(this.bjX).aXh();
                if (string5 == null) {
                    dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is null.");
                    return;
                }
                int n4 = hsj.bvJ().getType(string5);
                if (n4 <= 0) {
                    dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() SelectedResource is invalid.");
                    return;
                }
                jsg.f(this.bjX).y(jsg.g(this.bjX), n4);
                break;
            }
            default: {
                dkh.c(5, "SFXMLVerifierPropertyView", "VerifyButton.actionPerformed() Invalid operationtype found: " + (Object)((Object)sFXMLVerifierPropertyView$OperationTypes));
                return;
            }
        }
    }
}

