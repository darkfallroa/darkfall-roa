// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.event.MouseEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFSpawnpointDistributionWorker;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFSpawnpointDistributionWorker$SFAIDistributionServers;

public class bcb
extends JFrame
implements PropertyChangeListener {
    JButton icf;
    private File icg;
    JTextField ich;
    private JProgressBar ici;
    private JLabel icj;
    private JLabel ick;
    private JComboBox icl;

    public static void main(String[] stringArray) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (ClassNotFoundException classNotFoundException) {
            Logger.getLogger(bcb.class.getName()).log(Level.SEVERE, null, classNotFoundException);
        }
        catch (InstantiationException instantiationException) {
            Logger.getLogger(bcb.class.getName()).log(Level.SEVERE, null, instantiationException);
        }
        catch (IllegalAccessException illegalAccessException) {
            Logger.getLogger(bcb.class.getName()).log(Level.SEVERE, null, illegalAccessException);
        }
        catch (UnsupportedLookAndFeelException unsupportedLookAndFeelException) {
            Logger.getLogger(bcb.class.getName()).log(Level.SEVERE, null, unsupportedLookAndFeelException);
        }
        EventQueue.invokeLater(new bcc());
    }

    public bcb() {
        this.cpz();
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if ("progress" == propertyChangeEvent.getPropertyName()) {
            int n = (Integer)propertyChangeEvent.getNewValue();
            this.ici.setValue(n);
            this.ici.setString(n + "%");
            if (n >= 100) {
                this.icf.setEnabled(true);
                this.setCursor(new Cursor(0));
            }
        }
    }

    void cqh() {
        this.icf.setEnabled(false);
        this.setCursor(new Cursor(3));
        SFSpawnpointDistributionWorker sFSpawnpointDistributionWorker = new SFSpawnpointDistributionWorker(this.icg, (SFSpawnpointDistributionWorker$SFAIDistributionServers)((Object)this.icl.getSelectedItem()));
        sFSpawnpointDistributionWorker.addPropertyChangeListener(this);
        sFSpawnpointDistributionWorker.execute();
    }

    void aal(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setCurrentDirectory(new File("./DarkFall/Run/Tools/SFHeightMapper/"));
            int n = jFileChooser.showOpenDialog(this);
            if (n == 0) {
                this.icg = jFileChooser.getSelectedFile();
                this.ich.setText(this.icg.getName());
            }
        }
    }

    private void cpz() {
        this.icj = new JLabel();
        this.ich = new JTextField();
        this.icf = new JButton();
        this.ick = new JLabel();
        this.icl = new JComboBox();
        this.ici = new JProgressBar();
        bcd bcd2 = new bcd(this);
        this.setDefaultCloseOperation(3);
        this.setTitle("SFSpawnpointDistributor");
        this.setAlwaysOnTop(true);
        this.setLocationByPlatform(true);
        this.icj.setText("Distribution File:");
        this.ich.setToolTipText("Double click to select file (can be null)");
        this.ich.addMouseListener(bcd2);
        this.icf.setText("Distribute");
        this.icf.addActionListener(bcd2);
        this.ick.setText("Server:");
        this.icl.setModel(new DefaultComboBoxModel<SFSpawnpointDistributionWorker$SFAIDistributionServers>(SFSpawnpointDistributionWorker$SFAIDistributionServers.values()));
        this.ici.setStringPainted(true);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.ici, -1, 256, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.ick).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.icl, -2, 87, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.icf)).addGroup(groupLayout.createSequentialGroup().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ich, -1, 175, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.ich, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icf).addComponent(this.icl, -2, -1, -2).addComponent(this.ick)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ici, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }
}

