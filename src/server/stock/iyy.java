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
import spenefett.gamelogic.framework.object.ai.ai_tools.SFSpawnpointDistributionWorker$SFAIDistributionServers;

public class iyy
extends JFrame
implements PropertyChangeListener {
    private JButton jpo;
    private File jpp;
    private JTextField jpq;
    private JProgressBar jpr;
    private JLabel dv;
    private JLabel Nx;
    private JComboBox jps;

    public static void main(String[] stringArray) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (ClassNotFoundException classNotFoundException) {
            Logger.getLogger(iyy.class.getName()).log(Level.SEVERE, null, classNotFoundException);
        }
        catch (InstantiationException instantiationException) {
            Logger.getLogger(iyy.class.getName()).log(Level.SEVERE, null, instantiationException);
        }
        catch (IllegalAccessException illegalAccessException) {
            Logger.getLogger(iyy.class.getName()).log(Level.SEVERE, null, illegalAccessException);
        }
        catch (UnsupportedLookAndFeelException unsupportedLookAndFeelException) {
            Logger.getLogger(iyy.class.getName()).log(Level.SEVERE, null, unsupportedLookAndFeelException);
        }
        EventQueue.invokeLater(new ggi());
    }

    public iyy() {
        this.hf();
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if ("progress" == propertyChangeEvent.getPropertyName()) {
            int n2 = (Integer)propertyChangeEvent.getNewValue();
            this.jpr.setValue(n2);
            this.jpr.setString(n2 + "%");
            if (n2 >= 100) {
                this.jpo.setEnabled(true);
                this.setCursor(new Cursor(0));
            }
        }
    }

    private void bLO() {
        this.jpo.setEnabled(false);
        this.setCursor(new Cursor(3));
        gja gja2 = new gja(this.jpp, (SFSpawnpointDistributionWorker$SFAIDistributionServers)((Object)this.jps.getSelectedItem()));
        gja2.addPropertyChangeListener(this);
        gja2.execute();
    }

    private void o(MouseEvent mouseEvent) {
        if (mouseEvent.getClickCount() == 2) {
            JFileChooser jFileChooser = new JFileChooser();
            jFileChooser.setCurrentDirectory(new File("./DarkFall/Run/Tools/SFHeightMapper/"));
            int n2 = jFileChooser.showOpenDialog(this);
            if (n2 == 0) {
                this.jpp = jFileChooser.getSelectedFile();
                this.jpq.setText(this.jpp.getName());
            }
        }
    }

    private void hf() {
        this.dv = new JLabel();
        this.jpq = new JTextField();
        this.jpo = new JButton();
        this.Nx = new JLabel();
        this.jps = new JComboBox();
        this.jpr = new JProgressBar();
        jaf jaf2 = new jaf(this);
        this.setDefaultCloseOperation(3);
        this.setTitle("SFSpawnpointDistributor");
        this.setAlwaysOnTop(true);
        this.setLocationByPlatform(true);
        this.dv.setText("Distribution File:");
        this.jpq.setToolTipText("Double click to select file (can be null)");
        this.jpq.addMouseListener(jaf2);
        this.jpo.setText("Distribute");
        this.jpo.addActionListener(jaf2);
        this.Nx.setText("Server:");
        this.jps.setModel(new DefaultComboBoxModel<SFSpawnpointDistributionWorker$SFAIDistributionServers>(SFSpawnpointDistributionWorker$SFAIDistributionServers.values()));
        this.jpr.setStringPainted(true);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.jpr, -1, 256, Short.MAX_VALUE).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jps, -2, 87, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.jpo)).addGroup(groupLayout.createSequentialGroup().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jpq, -1, 175, Short.MAX_VALUE))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.jpq, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.jpo).addComponent(this.jps, -2, -1, -2).addComponent(this.Nx)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jpr, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    static /* synthetic */ JButton a(iyy iyy2) {
        return iyy2.jpo;
    }

    static /* synthetic */ void b(iyy iyy2) {
        iyy2.bLO();
    }

    static /* synthetic */ JTextField c(iyy iyy2) {
        return iyy2.jpq;
    }

    static /* synthetic */ void a(iyy iyy2, MouseEvent mouseEvent) {
        iyy2.o(mouseEvent);
    }
}

