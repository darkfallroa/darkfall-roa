// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.lang.reflect.Field;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class kwe
extends JFrame
implements KeyListener {
    private hjq iSP = null;
    private fcv dIb = null;
    private dux kMR = null;
    private List kMS = kvs.cgy();
    private List kMT = kvs.cgy();

    public kwe(hjq hjq2, Point point) {
        this.iSP = hjq2;
        JPanel jPanel = new JPanel();
        this.setContentPane(jPanel);
        this.setSize(300, 200);
        this.setLocation((int)point.getX() + 100, (int)point.getY() + 100);
        this.setVisible(true);
        this.addKeyListener(this);
    }

    public void a(og og2, fcv fcv2, dux dux2) {
        if (og2 == null) {
            dkh.c(5, "SFXMLNodeContentDialog", "showNodeContent() XMLNode is null.");
            return;
        }
        if (fcv2 == null) {
            dkh.c(5, "SFXMLNodeContentDialog", "showNodeContent() ListItem is null.");
            return;
        }
        if (dux2 == null) {
            dkh.c(5, "SFXMLNodeContentDialog", "showNodeContent() ListItemTree is null.");
            return;
        }
        this.dIb = fcv2;
        this.kMR = dux2;
        JPanel jPanel = null;
        if (fcv2.getType() != 2) {
            jPanel = this.j(fcv2);
        }
        if (jPanel != null) {
            this.setContentPane(new JScrollPane(jPanel));
            this.setSize(700, 400);
            this.pack();
            this.validate();
        } else {
            this.setContentPane(new JPanel());
        }
    }

    private void a(fcv fcv2, JPanel jPanel, GridBagConstraints gridBagConstraints) {
        JLabel jLabel = new JLabel("Type");
        JTextField jTextField = new JTextField(10);
        JLabel jLabel2 = new JLabel("Name");
        JTextField jTextField2 = new JTextField(25);
        JLabel jLabel3 = new JLabel("Description");
        JTextField jTextField3 = new JTextField(25);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
    }

    private JPanel j(fcv fcv2) {
        int n2;
        this.kMS.clear();
        this.kMT.clear();
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        JPanel jPanel = new JPanel();
        jPanel.setLayout(gridBagLayout);
        Class<?> clazz = fcv2.getClass();
        Field[] fieldArray = clazz.getSuperclass().getDeclaredFields();
        int n3 = 0;
        for (n2 = 0; n2 < fieldArray.length; ++n2) {
            fieldArray[n2].setAccessible(true);
            if ((fieldArray[n2].getModifiers() & 1) != 0 || (fieldArray[n2].getModifiers() & 8) != 0 || (fieldArray[n2].getModifiers() & 0x10) != 0 || fieldArray[n2].getName().equals("Out")) continue;
            this.a(gridBagConstraints, n3, jPanel, fcv2, fieldArray[n2]);
            ++n3;
            this.kMS.add(fieldArray[n2]);
        }
        fieldArray = clazz.getDeclaredFields();
        for (n2 = 0; n2 < fieldArray.length; ++n2) {
            fieldArray[n2].setAccessible(true);
            if ((fieldArray[n2].getModifiers() & 1) != 0 || (fieldArray[n2].getModifiers() & 8) != 0 || (fieldArray[n2].getModifiers() & 0x10) != 0 || fieldArray[n2].getName().equals("Out")) continue;
            this.a(gridBagConstraints, n3, jPanel, fcv2, fieldArray[n2]);
            ++n3;
            this.kMS.add(fieldArray[n2]);
        }
        JButton jButton = new JButton("Update node");
        jButton.addActionListener(new sz(this));
        gridBagConstraints.anchor = 12;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = n3;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(15, 5, 5, 5);
        jPanel.add((Component)jButton, gridBagConstraints);
        return jPanel;
    }

    private void a(GridBagConstraints gridBagConstraints, int n2, JPanel jPanel, fcv fcv2, Field field) {
        Object object = null;
        try {
            object = field.get(fcv2);
        }
        catch (Exception exception) {
            dkh.c(5, "SFXMLNodeContentDialog", "addComponentsForField() Exception: " + exception);
            object = null;
        }
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = n2;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)new JLabel(field.getName()), gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        if (object != null) {
            String string = field.getName();
            String string2 = this.b(string, object);
            JTextField jTextField = new JTextField();
            jTextField.setColumns(20);
            jTextField.setText(string2);
            jPanel.add((Component)jTextField, gridBagConstraints);
            this.kMT.add(jTextField);
        } else {
            Class<?> clazz = field.getType();
            if (clazz.getName().equals("java.lang.String")) {
                JTextField jTextField = new JTextField();
                jTextField.setColumns(20);
                jTextField.setText(null);
                jPanel.add((Component)jTextField, gridBagConstraints);
                this.kMT.add(jTextField);
            } else {
                jPanel.add((Component)new JLabel("null"), gridBagConstraints);
                this.kMT.add(null);
            }
        }
    }

    private String b(String string, Object object) {
        assert (string != null);
        assert (object != null);
        if (string.equals("ResistanceInfos")) {
            lig[] ligArray = (lig[])object;
            StringBuilder stringBuilder = new StringBuilder();
            for (int i2 = 0; i2 < ligArray.length; ++i2) {
                stringBuilder.append(ligArray[i2].clZ());
                if (i2 >= ligArray.length - 1) continue;
                stringBuilder.append(", ");
            }
            return stringBuilder.toString();
        }
        if (string.equals("ProtectionType")) {
            int n2 = (Integer)object;
            return nc.bg(n2);
        }
        if (string.equals("Type") || string.equals("Name") || string.equals("ChildOrder")) {
            return object.toString();
        }
        dkh.c(2, "SFXMLNodeContentDialog", "getFieldValue() Missing check for property: '" + string + "'");
        return object.toString();
    }

    private void chq() {
        dkh.c(0, "SFXMLNodeContentDialog", "showParentNodeContent() ...");
    }

    private void chr() {
        dkh.c(0, "SFXMLNodeContentDialog", "showPreviousSiblingNodeContent() ...");
    }

    private void chs() {
        dkh.c(0, "SFXMLNodeContentDialog", "showNextSiblingNodeContent() ...");
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 38) {
            this.chq();
        } else if (keyEvent.getKeyCode() == 37) {
            this.chr();
        } else if (keyEvent.getKeyCode() == 39) {
            this.chs();
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }
}

