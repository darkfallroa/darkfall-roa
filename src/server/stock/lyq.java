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
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class lyq
extends JPanel {
    public final String lBQ = "SpecialEffect";
    private fwq Wu = null;
    private Map lBR = kvs.cgz();
    private Map WD = hsj.bvZ();
    private SFSpecialEffect lBS = null;
    private boolean SubEffect = false;
    private CardLayout lBT;
    private JPanel lBU;
    private TitledBorder lBV = null;
    private JTextField lBW = null;
    private JButton lBX = null;

    public lyq(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    public SFSpecialEffect aXj() {
        if (this.SubEffect) {
            return this.lBS;
        }
        return null;
    }

    public void b(bqk bqk2) {
        String string = bqk2.Vg();
        hcr hcr2 = (hcr)this.lBR.get(string);
        if (hcr2 == null) {
            return;
        }
        hcr2.a(bqk2);
        this.repaint();
    }

    public void c(SFSpecialEffect sFSpecialEffect, boolean bl2) {
        this.lBS = sFSpecialEffect;
        this.SubEffect = bl2;
        if (this.lBS == null) {
            this.lBW.setText(null);
            return;
        }
        if (this.SubEffect) {
            this.lBW.setText(null);
        } else {
            this.lBW.setText(this.lBS.getSpecialEffectName());
        }
        this.lBW.setEditable(!this.SubEffect);
        this.lBX.setEnabled(!this.SubEffect);
        String string = this.lBS.getEffectClassName();
        hcr hcr2 = (hcr)this.lBR.get(string);
        if (hcr2 == null) {
            bqk bqk2 = (bqk)this.WD.get(string);
            if (bqk2 == null) {
                dkh.c(5, "SFXMLSpecialEffectPropertyView", "notifySpecialEffectSelected() EffectClass '" + string + "' has not been reflected.");
                return;
            }
            hcr2 = new hcr(string, this.lBS.getEffectClassType(), bqk2);
            this.lBR.put(string, hcr2);
            this.lBU.add((Component)hcr2, string);
        }
        hcr2.a(this.lBS);
        this.lBT.show(this.lBU, string);
        this.lBV.setTitle(string + " properties");
        this.repaint();
    }

    private void init() {
        this.lBU = this.csd();
        this.lBV = BorderFactory.createTitledBorder("EffectBorder");
        JScrollPane jScrollPane = new JScrollPane(this.lBU);
        jScrollPane.setBorder(this.lBV);
        JLabel jLabel = new JLabel("SpecialEffectName");
        this.lBW = new JTextField("", 25);
        this.lBW.setEditable(true);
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
        this.add((Component)this.lBW, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        this.add((Component)this.cse(), gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)jScrollPane, gridBagConstraints);
    }

    private JPanel csd() {
        this.lBT = new CardLayout();
        JPanel jPanel = new JPanel();
        jPanel.setLayout(this.lBT);
        String[] stringArray = lut.cra();
        bqk bqk2 = null;
        int n2 = 0;
        hcr hcr2 = null;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            bqk2 = (bqk)this.WD.get(stringArray[i2]);
            if (bqk2 == null) {
                dkh.c(0, "SFXMLSpecialEffectPropertyView", "createEffectBackgroundPane() EffectClass '" + stringArray[i2] + "' has not been reflected.");
                continue;
            }
            n2 = lut.getEffectClassType(stringArray[i2]);
            hcr2 = new hcr(stringArray[i2], n2, bqk2);
            this.lBR.put(stringArray[i2], hcr2);
            jPanel.add((Component)hcr2, stringArray[i2]);
        }
        jPanel.validate();
        this.lBT.first(jPanel);
        return jPanel;
    }

    private JPanel cse() {
        JPanel jPanel = new JPanel();
        this.lBX = new JButton("Change SpecialEffectName");
        this.lBX.addActionListener(new izy(this));
        JButton jButton = new JButton("Change SpecialEffect");
        jButton.addActionListener(new izw(this));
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
        jPanel.add((Component)this.lBX, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)jButton, gridBagConstraints);
        return jPanel;
    }

    static /* synthetic */ JTextField a(lyq lyq2) {
        return lyq2.lBW;
    }

    static /* synthetic */ SFSpecialEffect b(lyq lyq2) {
        return lyq2.lBS;
    }

    static /* synthetic */ fwq c(lyq lyq2) {
        return lyq2.Wu;
    }

    static /* synthetic */ Map d(lyq lyq2) {
        return lyq2.lBR;
    }
}

