// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;

public class nbl
extends JPanel {
    public final String bokj = "SpecialEffect";
    mxm bnxs = null;
    Map bokk = ner.rzk();
    private Map bitq = SFGamelogicInfo.scn();
    SFSpecialEffect bokl = null;
    private boolean SubEffect = false;
    private CardLayout bokm;
    private JPanel bokn;
    private TitledBorder boko = null;
    JTextField bokp = null;
    private JButton bokq = null;

    public nbl(mxm mxm2) {
        this.bnxs = mxm2;
        this.ack();
    }

    public SFSpecialEffect rux() {
        if (this.SubEffect) {
            return this.bokl;
        }
        return null;
    }

    public void aab(dyl dyl2) {
        String string = dyl2.kek();
        mxp mxp2 = (mxp)this.bokk.get(string);
        if (mxp2 == null) {
            return;
        }
        mxp2.aaa(dyl2);
        this.repaint();
    }

    public void aab(SFSpecialEffect sFSpecialEffect, boolean bl) {
        this.bokl = sFSpecialEffect;
        this.SubEffect = bl;
        if (this.bokl == null) {
            this.bokp.setText(null);
            return;
        }
        if (this.SubEffect) {
            this.bokp.setText(null);
        } else {
            this.bokp.setText(this.bokl.getSpecialEffectName());
        }
        this.bokp.setEditable(!this.SubEffect);
        this.bokq.setEnabled(!this.SubEffect);
        String string = this.bokl.getEffectClassName();
        mxp mxp2 = (mxp)this.bokk.get(string);
        if (mxp2 == null) {
            dyl dyl2 = (dyl)this.bitq.get(string);
            if (dyl2 == null) {
                nhv.aav(5, "SFXMLSpecialEffectPropertyView", "notifySpecialEffectSelected() EffectClass '" + string + "' has not been reflected.");
                return;
            }
            mxp2 = new mxp(string, this.bokl.getEffectClassType(), dyl2);
            this.bokk.put(string, mxp2);
            this.bokn.add((Component)mxp2, string);
        }
        mxp2.aae(this.bokl);
        this.bokm.show(this.bokn, string);
        this.boko.setTitle(string + " properties");
        this.repaint();
    }

    private void ack() {
        this.bokn = this.rxt();
        this.boko = BorderFactory.createTitledBorder("EffectBorder");
        JScrollPane jScrollPane = new JScrollPane(this.bokn);
        jScrollPane.setBorder(this.boko);
        JLabel jLabel = new JLabel("SpecialEffectName");
        this.bokp = new JTextField("", 25);
        this.bokp.setEditable(true);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 2;
        this.add((Component)this.bokp, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        this.add((Component)this.rxu(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)jScrollPane, gridBagConstraints);
    }

    private JPanel rxt() {
        this.bokm = new CardLayout();
        JPanel jPanel = new JPanel();
        jPanel.setLayout(this.bokm);
        String[] stringArray = SFSpecialEffectConstants.jcu();
        dyl dyl2 = null;
        int n = 0;
        mxp mxp2 = null;
        for (int i = 0; i < stringArray.length; ++i) {
            dyl2 = (dyl)this.bitq.get(stringArray[i]);
            if (dyl2 == null) {
                nhv.aav(0, "SFXMLSpecialEffectPropertyView", "createEffectBackgroundPane() EffectClass '" + stringArray[i] + "' has not been reflected.");
                continue;
            }
            n = SFSpecialEffectConstants.getEffectClassType(stringArray[i]);
            mxp2 = new mxp(stringArray[i], n, dyl2);
            this.bokk.put(stringArray[i], mxp2);
            jPanel.add((Component)mxp2, stringArray[i]);
        }
        jPanel.validate();
        this.bokm.first(jPanel);
        return jPanel;
    }

    private JPanel rxu() {
        JPanel jPanel = new JPanel();
        this.bokq = new JButton("Change SpecialEffectName");
        this.bokq.addActionListener(new nbm(this));
        JButton jButton = new JButton("Change SpecialEffect");
        jButton.addActionListener(new nbn(this));
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 11;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(5, 10, 5, 5);
        jPanel.add((Component)this.bokq, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)jButton, gridBagConstraints);
        return jPanel;
    }
}

