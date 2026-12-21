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
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFListItemTree;

public class myt
extends JFrame
implements KeyListener {
    private nbu bodr = null;
    private ngx bods = null;
    private SFListItemTree bodt = null;
    private List bodu = ner.rzj();
    private List bodv = ner.rzj();

    public myt(nbu nbu2, Point point) {
        this.bodr = nbu2;
        JPanel jPanel = new JPanel();
        this.setContentPane(jPanel);
        this.setSize(300, 200);
        this.setLocation((int)point.getX() + 100, (int)point.getY() + 100);
        this.setVisible(true);
        this.addKeyListener(this);
    }

    public void aaa(mys mys2, ngx ngx2, SFListItemTree sFListItemTree) {
        if (mys2 == null) {
            nhv.aav(5, "SFXMLNodeContentDialog", "showNodeContent() XMLNode is null.");
            return;
        }
        if (ngx2 == null) {
            nhv.aav(5, "SFXMLNodeContentDialog", "showNodeContent() ListItem is null.");
            return;
        }
        if (sFListItemTree == null) {
            nhv.aav(5, "SFXMLNodeContentDialog", "showNodeContent() ListItemTree is null.");
            return;
        }
        this.bods = ngx2;
        this.bodt = sFListItemTree;
        JPanel jPanel = null;
        if (ngx2.getType() != 2) {
            jPanel = this.aad(ngx2);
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

    private void aaa(ngx ngx2, JPanel jPanel, GridBagConstraints gridBagConstraints) {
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

    private JPanel aad(ngx ngx2) {
        int n;
        this.bodu.clear();
        this.bodv.clear();
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        JPanel jPanel = new JPanel();
        jPanel.setLayout(gridBagLayout);
        Class<?> clazz = ngx2.getClass();
        Field[] fieldArray = clazz.getSuperclass().getDeclaredFields();
        int n2 = 0;
        for (n = 0; n < fieldArray.length; ++n) {
            fieldArray[n].setAccessible(true);
            if ((fieldArray[n].getModifiers() & 1) != 0 || (fieldArray[n].getModifiers() & 8) != 0 || (fieldArray[n].getModifiers() & 0x10) != 0 || fieldArray[n].getName().equals("Out")) continue;
            this.aaa(gridBagConstraints, n2, jPanel, ngx2, fieldArray[n]);
            ++n2;
            this.bodu.add(fieldArray[n]);
        }
        fieldArray = clazz.getDeclaredFields();
        for (n = 0; n < fieldArray.length; ++n) {
            fieldArray[n].setAccessible(true);
            if ((fieldArray[n].getModifiers() & 1) != 0 || (fieldArray[n].getModifiers() & 8) != 0 || (fieldArray[n].getModifiers() & 0x10) != 0 || fieldArray[n].getName().equals("Out")) continue;
            this.aaa(gridBagConstraints, n2, jPanel, ngx2, fieldArray[n]);
            ++n2;
            this.bodu.add(fieldArray[n]);
        }
        JButton jButton = new JButton("Update node");
        jButton.addActionListener(new myu(this));
        gridBagConstraints.anchor = 12;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = n2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(15, 5, 5, 5);
        jPanel.add((Component)jButton, gridBagConstraints);
        return jPanel;
    }

    private void aaa(GridBagConstraints gridBagConstraints, int n, JPanel jPanel, ngx ngx2, Field field) {
        Object object = null;
        try {
            object = field.get(ngx2);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFXMLNodeContentDialog", "addComponentsForField() Exception: " + String.valueOf(exception));
            object = null;
        }
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = n;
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
            String string2 = this.aaa(string, object);
            JTextField jTextField = new JTextField();
            jTextField.setColumns(20);
            jTextField.setText(string2);
            jPanel.add((Component)jTextField, gridBagConstraints);
            this.bodv.add(jTextField);
        } else {
            Class<?> clazz = field.getType();
            if (clazz.getName().equals("java.lang.String")) {
                JTextField jTextField = new JTextField();
                jTextField.setColumns(20);
                jTextField.setText(null);
                jPanel.add((Component)jTextField, gridBagConstraints);
                this.bodv.add(jTextField);
            } else {
                jPanel.add((Component)new JLabel("null"), gridBagConstraints);
                this.bodv.add(null);
            }
        }
    }

    private String aaa(String string, Object object) {
        assert (string != null);
        assert (object != null);
        if (string.equals("ResistanceInfos")) {
            dmy[] dmyArray = (dmy[])object;
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < dmyArray.length; ++i) {
                stringBuilder.append(dmyArray[i].izr());
                if (i >= dmyArray.length - 1) continue;
                stringBuilder.append(", ");
            }
            return stringBuilder.toString();
        }
        if (string.equals("ProtectionType")) {
            int n = (Integer)object;
            return SFAttributeTypes.adx(n);
        }
        if (string.equals("Type") || string.equals("Name") || string.equals("ChildOrder")) {
            return object.toString();
        }
        nhv.aav(2, "SFXMLNodeContentDialog", "getFieldValue() Missing check for property: '" + string + "'");
        return object.toString();
    }

    private void rwl() {
        nhv.aav(0, "SFXMLNodeContentDialog", "showParentNodeContent() ...");
    }

    private void rwm() {
        nhv.aav(0, "SFXMLNodeContentDialog", "showPreviousSiblingNodeContent() ...");
    }

    private void rwn() {
        nhv.aav(0, "SFXMLNodeContentDialog", "showNextSiblingNodeContent() ...");
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 38) {
            this.rwl();
        } else if (keyEvent.getKeyCode() == 37) {
            this.rwm();
        } else if (keyEvent.getKeyCode() == 39) {
            this.rwn();
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
    }
}

