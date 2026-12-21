// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;
import spenefett.util.SFGamelogicInfo;

public class mxe
extends JFrame
implements ActionListener {
    public static final String bnxh = "spenefett";
    public static final String bnxi = "spenefett.gamelogic.framework.object.specialeffect.atoms";
    public static final String bnxj = "spenefett.gamelogic.framework.object.specialeffect.effects";
    public static final String bnxk = "spenefett.request";
    public static final String bnxl = "spenefett.gamelogic.framework.object.specialeffect.components";
    public static final String bnxm = "atoms.SFSpecialEffectParticleAtom";
    public static final String bnxn = "SFSpecialEffectSingleSphericalLight";
    public static final String bnxo = "relationrequest.SFTracerToObjectPositionalRelationRequest";
    public static final String bnxp = "relationrequest.SFTracerToObjectPositionalRelationRequest";
    public static final String bnxq = "spenefett.gamelogic.framework.object.logicobject.SFLogicObject";
    public static final String bnxr = "spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect";
    mxm bnxs = null;
    boolean bnxt = true;
    JComboBox bnxu = null;
    private JComboBox bnxv = null;
    JTextField bnxw = null;
    JPanel bnxx = null;
    private String[] aaos = null;
    private String[] aaox = null;
    List bnxy = ner.rzj();
    private Map bitq = SFGamelogicInfo.scn();
    private dyl bnxz = null;
    private dym bnya = null;
    private boolean bnyb = false;

    public mxe(mxm mxm2, boolean bl) {
        this.bnxs = mxm2;
        this.bnxt = bl;
        JPanel jPanel = (JPanel)this.getContentPane();
        this.bnxx = new JPanel();
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        jPanel.add((Component)this.rup(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        jPanel.add((Component)new JScrollPane(this.bnxx), gridBagConstraints);
        this.setSize(600, 600);
        this.setLocation(100, 100);
        this.setVisible(true);
        this.aaos = new String[]{dyq.cgn(1), dyq.cgn(4)};
        this.aaox = dyq.ket();
        this.bnxv = new JComboBox<String>(this.aaos);
        this.bnxv.addActionListener(this);
    }

    public void bop(boolean bl) {
        this.bnxt = bl;
        if (this.bnxt) {
            this.setTitle("Class Reflector");
            this.bnxu.setSelectedItem(bnxj);
            this.bnxw.setText(bnxn);
            this.bnxz = null;
        } else {
            this.setTitle("Enumeration Reflector");
            this.bnxu.setSelectedItem(bnxk);
            this.bnxw.setText("relationrequest.SFTracerToObjectPositionalRelationRequest");
            this.bnya = null;
        }
        this.bnxx.removeAll();
        this.validate();
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        assert (!this.bnxt);
        if (this.bnya == null) {
            return;
        }
        String string = (String)((JComboBox)actionEvent.getSource()).getSelectedItem();
        int n = dyq.asy(string);
        this.bnya.cgk(n);
        nhv.aav(0, "SFXMLClassReflector", "actionPerformed() ValueType='" + this.bnya.keo() + "'");
    }

    private JPanel rup() {
        JPanel jPanel = new JPanel();
        String[] stringArray = new String[]{bnxh, bnxi, bnxj, bnxk, bnxl};
        JLabel jLabel = new JLabel("PackageName");
        this.bnxu = new JComboBox<String>(stringArray);
        JLabel jLabel2 = new JLabel("ClassName");
        this.bnxw = new JTextField(null, 25);
        this.bnxw.setEditable(true);
        JButton jButton = new JButton("Reflect Class");
        jButton.addActionListener(new mxf(this));
        JButton jButton2 = new JButton("Reflect All Classes");
        jButton2.addActionListener(new mxg(this));
        JButton jButton3 = new JButton("Change");
        jButton3.addActionListener(new mxh(this));
        JButton jButton4 = new JButton("Save Files");
        jButton4.addActionListener(new mxi(this));
        JButton jButton5 = new JButton("Cancel");
        jButton5.addActionListener(new mxj(this));
        JButton jButton6 = new JButton("Select All");
        jButton6.addActionListener(new mxk(this));
        JButton jButton7 = new JButton("Unselect All");
        jButton7.addActionListener(new mxl(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.add(jButton);
        jPanel2.add(jButton3);
        jPanel2.add(jButton2);
        jPanel2.add(jButton4);
        jPanel2.add(jButton5);
        JPanel jPanel3 = new JPanel();
        jPanel3.add(jButton6);
        jPanel3.add(jButton7);
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.add((Component)jPanel2, "North");
        jPanel4.add((Component)jPanel3, "South");
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.bnxu, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.bnxw, gridBagConstraints);
        gridBagConstraints.anchor = 13;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jPanel4, gridBagConstraints);
        return jPanel;
    }

    void ruq() {
        assert (this.bnxt);
        if (this.bnxz == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        int n = this.bnxy.size();
        for (int i = 0; i < n; ++i) {
            mwq mwq2 = (mwq)this.bnxy.get(i);
            if (mwq2.bnwj) continue;
            arrayList.add(mwq2.bnwh);
        }
        this.bnxz.aaa(arrayList.toArray(new dyp[arrayList.size()]));
        if (this.bitq.containsKey(this.bnxz.getName())) {
            nhv.aav(0, "SFXMLClassReflector", "changeReflectedClass() Updated class '" + this.bnxz.getName() + "'");
        } else {
            nhv.aav(0, "SFXMLClassReflector", "changeReflectedClass() Added class '" + this.bnxz.getName() + "'");
        }
        this.bitq.put(this.bnxz.getName(), this.bnxz);
        if (this.bnxz.kek() != null) {
            this.bitq.put(this.bnxz.kek(), this.bnxz);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void bof(String string) {
        try {
            Class[] classArray;
            this.bnyb = true;
            for (Class clazz : classArray = mxe.boj(string)) {
                if (clazz.getSimpleName().equals("SFSpecialEffectFactory") || clazz.getSimpleName().equals("SFSpecialEffectFlags")) continue;
                this.bog(clazz.getSimpleName());
                this.ruq();
            }
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "reflectClassAll() : failed to find classes in package " + string + " because" + String.valueOf(exception));
        }
        finally {
            this.bnyb = false;
        }
    }

    void bog(String string) {
        assert (this.bnxx != null);
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFXMLClassReflector", "reflectClass() ClassName is null.");
            return;
        }
        String string2 = (String)this.bnxu.getSelectedItem() + "." + string;
        try {
            Object object;
            Class<?> clazz = Class.forName(string2);
            ArrayList arrayList = ner.rzj();
            this.aaa(clazz, arrayList, false);
            this.bnxy.clear();
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                object = (Field)arrayList.get(i);
                mwq mwq2 = new mwq();
                mwq2.bnwh = this.aaa((Field)object);
                mwq2.boo(false);
                this.bnxy.add(mwq2);
            }
            dyl dyl2 = (dyl)this.bitq.get(string = string.substring(string.lastIndexOf(46) + 1, string.length()));
            if (dyl2 != null) {
                nhv.aav(0, "SFXMLClassReflector", "reflectClass() Class '" + string + "' already exists.");
                dyp[] dypArray = dyl2.kel();
                object = null;
                for (int i = 0; i < this.bnxy.size(); ++i) {
                    mwq mwq3 = (mwq)this.bnxy.get(i);
                    object = this.aaa(mwq3.bnwh, dypArray);
                    if (object == null) continue;
                    mwq3.bnwh.cgl(((dyp)object).keq());
                    mwq3.bnwj = false;
                }
            }
            if (!this.bnyb) {
                JPanel jPanel = new JPanel();
                jPanel.setBorder(BorderFactory.createTitledBorder(string));
                this.aaa(jPanel, this.bnxy);
                this.bnxx.add(jPanel);
                this.validate();
            }
            this.bnxz = new dyl();
            this.bnxz.setName(string);
            this.bnxz.asu(string2.substring(0, string2.length() - string.length() - 1));
            this.bnxz.asv(this.boh(string2));
            nhv.aav(0, "SFXMLClassReflector", "reflectClass() Reflected class '" + string2 + "'");
        }
        catch (ClassNotFoundException classNotFoundException) {
            nhv.aav(5, "SFXMLClassReflector", "reflectClass() ClassName '" + string2 + "' is invalid.");
        }
        catch (Exception exception) {
            nhv.aav(5, "SFXMLClassReflector", "reflectClass() Reflecting class '" + string2 + "' failed.");
            nhv.aad("SFXMLClassReflector", exception);
        }
    }

    private void aaa(JPanel jPanel, List list) {
        assert (jPanel != null);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        int n = 0;
        int n2 = list.size();
        while (n < n2) {
            mwq mwq2 = (mwq)list.get(n);
            JCheckBox jCheckBox = new JCheckBox("", true);
            jCheckBox.addItemListener(mwq2);
            jCheckBox.setSelected(!mwq2.bnwj);
            mwq2.bnwi = jCheckBox;
            JComboBox<String> jComboBox = new JComboBox<String>(this.aaox);
            jComboBox.setSelectedItem(mwq2.bnwh.kes());
            jComboBox.addActionListener(mwq2);
            gridBagConstraints.fill = 2;
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = n++;
            gridBagConstraints.weightx = 0.0;
            gridBagConstraints.weighty = 0.0;
            jPanel.add((Component)new JLabel(mwq2.bnwh.getName()), gridBagConstraints);
            gridBagConstraints.gridx = 1;
            gridBagConstraints.fill = 0;
            jPanel.add((Component)jCheckBox, gridBagConstraints);
            gridBagConstraints.gridx = 2;
            jPanel.add(jComboBox, gridBagConstraints);
        }
    }

    private dyp aaa(dyp dyp2, dyp[] dypArray) {
        assert (dyp2 != null);
        assert (dypArray != null);
        int n = dypArray.length;
        for (int i = 0; i < n; ++i) {
            if (!dyp2.getName().equals(dypArray[i].getName())) continue;
            return dypArray[i];
        }
        return null;
    }

    private String boh(String string) {
        assert (string != null);
        if (string.startsWith(bnxj)) {
            int n = SFSpecialEffectFactory.getEffectClassType(string);
            return SFSpecialEffectConstants.cca(n);
        }
        if (string.startsWith(bnxl)) {
            Class<?> clazz = Class.forName(string);
            SFSpecialEffectComponent sFSpecialEffectComponent = (SFSpecialEffectComponent)clazz.newInstance();
            return SFSpecialEffectConstants.aaa(sFSpecialEffectComponent.getComponentType());
        }
        return null;
    }

    void rur() {
        assert (!this.bnxt);
        if (this.bnya == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.bnxy.size(); ++i) {
            mwp mwp2 = (mwp)this.bnxy.get(i);
            if (mwp2.bnwj) continue;
            arrayList.add(mwp2.bnwg);
        }
        this.bnya.aaa(arrayList.toArray(new dyo[arrayList.size()]));
        if (this.bitq.containsKey(this.bnya.getName())) {
            nhv.aav(0, "SFXMLClassReflector", "changeReflectedEnumeration() Updated enumeration '" + this.bnya.getName() + "'");
        } else {
            nhv.aav(0, "SFXMLClassReflector", "changeReflectedEnumeration() Added enumeration '" + this.bnya.getName() + "'");
        }
        this.bitq.put(this.bnya.getName(), this.bnya);
    }

    void boi(String string) {
        assert (this.bnxx != null);
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFXMLClassReflector", "reflectEnumeration() ClassName is null.");
            return;
        }
        String string2 = (String)this.bnxu.getSelectedItem() + "." + string;
        try {
            dyo[] dyoArray;
            Class<?> clazz = Class.forName(string2);
            ArrayList arrayList = ner.rzj();
            this.aaa(clazz, arrayList, true);
            this.bnxy.clear();
            int n = arrayList.size();
            for (int i = 0; i < n; ++i) {
                dyoArray = (Field)arrayList.get(i);
                mwp mwp2 = new mwp();
                mwp2.bnwg = this.aab((Field)dyoArray);
                mwp2.bnwj = false;
                this.bnxy.add(mwp2);
            }
            string = string.substring(string.lastIndexOf(46) + 1, string.length());
            dym dym2 = (dym)this.bitq.get(string);
            n = 4;
            if (dym2 != null) {
                nhv.aav(0, "SFXMLClassReflector", "reflectEnumeration() Enumeration '" + dym2.getName() + "' already exists.");
                this.bnxv.setSelectedItem(dym2.keo());
                n = dym2.kem();
                dyoArray = dym2.ken();
                for (int i = 0; i < this.bnxy.size(); ++i) {
                    mwp mwp3 = (mwp)this.bnxy.get(i);
                    mwp3.bnwj = this.aaa(mwp3.bnwg, dyoArray);
                }
            }
            dyoArray = new JPanel();
            dyoArray.setBorder(BorderFactory.createTitledBorder(string));
            this.aab((JPanel)dyoArray, this.bnxy);
            this.bnxx.add((Component)dyoArray);
            this.validate();
            this.bnya = new dym();
            this.bnya.setName(string);
            this.bnya.asw(string2);
            this.bnya.cgk(n);
            nhv.aav(0, "SFXMLClassReflector", "reflectEnumeration() Reflected enumeration '" + string2 + "'");
        }
        catch (ClassNotFoundException classNotFoundException) {
            nhv.aav(5, "SFXMLClassReflector", "reflectEnumeration() ClassName '" + string2 + "' is invalid.");
        }
        catch (Exception exception) {
            exception.printStackTrace();
            nhv.aav(5, "SFXMLClassReflector", "reflectEnumeration() Reflecting class '" + string2 + "' failed.");
            nhv.aad("SFXMLClassReflector", exception);
        }
    }

    private void aab(JPanel jPanel, List list) {
        assert (jPanel != null);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        gridBagConstraints.fill = 2;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        jPanel.add((Component)new JLabel("Enumeration ValueType"), gridBagConstraints);
        gridBagConstraints.fill = 0;
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        jPanel.add((Component)this.bnxv, gridBagConstraints);
        mwp mwp2 = null;
        for (int i = 0; i < list.size(); ++i) {
            mwp2 = (mwp)list.get(i);
            gridBagConstraints.fill = 2;
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = i + 1;
            gridBagConstraints.weightx = 0.0;
            gridBagConstraints.weighty = 0.0;
            jPanel.add((Component)new JLabel(mwp2.bnwg.getName()), gridBagConstraints);
            gridBagConstraints.gridx = 1;
            jPanel.add((Component)new JLabel("" + mwp2.bnwg.getValue()), gridBagConstraints);
            JCheckBox jCheckBox = new JCheckBox("", true);
            jCheckBox.setSelected(!mwp2.bnwj);
            jCheckBox.addItemListener(mwp2);
            mwp2.bnwi = jCheckBox;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.gridx = 2;
            gridBagConstraints.fill = 0;
            jPanel.add((Component)jCheckBox, gridBagConstraints);
        }
    }

    private boolean aaa(dyo dyo2, dyo[] dyoArray) {
        assert (dyo2 != null);
        assert (dyoArray != null);
        for (int i = 0; i < dyoArray.length; ++i) {
            if (!dyo2.getName().equals(dyoArray[i].getName())) continue;
            return false;
        }
        return true;
    }

    private void aaa(Class clazz, List list, boolean bl) {
        Class clazz2;
        Field[] fieldArray = clazz.getDeclaredFields();
        if (fieldArray != null) {
            for (int i = 0; i < fieldArray.length; ++i) {
                int n = fieldArray[i].getModifiers();
                if (bl) {
                    if (!Modifier.isStatic(n) || !Modifier.isFinal(n) || !fieldArray[i].getType().getName().equals("int")) continue;
                    list.add(fieldArray[i]);
                    continue;
                }
                if (Modifier.isStatic(n) && Modifier.isFinal(n) || this.aae(clazz.getName(), fieldArray[i].getName(), fieldArray[i].getType().getName())) continue;
                if (!this.aaa(clazz, fieldArray[i])) {
                    nhv.aav(4, "SFXMLClassReflector", "getFields() Field '" + fieldArray[i].getName() + " does not contain get/set methods.");
                    continue;
                }
                list.add(fieldArray[i]);
            }
        }
        if ((clazz2 = clazz.getSuperclass()) == null || clazz2.getName().equals(bnxq)) {
            return;
        }
        this.aaa(clazz2, list, bl);
    }

    private boolean aae(String string, String string2, String string3) {
        if (string3.equals("java.lang.Class")) {
            return true;
        }
        if (string3.equals("java.util.Set")) {
            return true;
        }
        if (string3.startsWith("spenefett.gamelogic.framework.object")) {
            return true;
        }
        if (string3.equals("spenefett.util.SFGUID")) {
            return true;
        }
        if (string3.equals("spenefett.util.SFTime")) {
            return true;
        }
        if (string.equals(bnxr)) {
            if (string2.equals("MainEffect")) {
                return false;
            }
            if (string2.equals("RelationEffect")) {
                return false;
            }
            if (string2.equals("InheritDuration")) {
                return false;
            }
            if (string2.equals("AffectCamera")) {
                return false;
            }
            if (string2.equals("MaxAffectCameraDistance")) {
                return false;
            }
            if (string2.equals("AffectCameraPower")) {
                return false;
            }
            if (string2.equals("Duration")) {
                return false;
            }
            if (string2.equals("OverWriteStartTimeWithCurrentTime")) {
                return false;
            }
            return !string2.equals("EffectDelayTime");
        }
        return false;
    }

    private boolean aaa(Class clazz, Field field) {
        String string = clazz.getName().substring(clazz.getName().lastIndexOf(46) + 1, clazz.getName().length());
        String string2 = null;
        try {
            string2 = "get" + field.getName();
            if (field.getType().getName().equals("boolean")) {
                string2 = "is" + field.getName();
            }
            clazz.getMethod(string2, new Class[0]);
        }
        catch (Exception exception) {
            nhv.aav(4, "SFXMLClassReflector", "containsGetSetMethods() Class '" + string + "' does not contain method '" + string2 + "'");
            return false;
        }
        try {
            string2 = "set" + field.getName();
            int n = this.aai(field.getName(), field.getType().getName(), false);
            clazz.getMethod(string2, dyp.cgm(n));
        }
        catch (Exception exception) {
            nhv.aav(4, "SFXMLClassReflector", "containsGetSetMethods() Class '" + string + "' does not contain method '" + string2 + "'");
            return false;
        }
        return true;
    }

    private dyp aaa(Field field) {
        Object object;
        int n = this.aai(field.getName(), field.getType().getName(), false);
        int n2 = 1;
        switch (n) {
            case 1: 
            case 4: {
                object = (dym)this.bitq.get(field.getName());
                if (object == null) break;
                throw new Exception("Enumeration '" + field.getName() + "' was not found.");
            }
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                break;
            }
            default: {
                throw new Exception("ValueType '" + dyq.cgn(n) + "' is invalid.");
            }
        }
        object = new dyp();
        ((dyp)object).setName(field.getName());
        ((dyp)object).cgk(n);
        ((dyp)object).cgl(n2);
        return object;
    }

    private dyo aab(Field field) {
        int n = this.aai(field.getName(), field.getType().getName(), true);
        int n2 = 0;
        switch (n) {
            case 6: {
                n2 = field.getInt(null);
                break;
            }
            default: {
                throw new Exception("ValueType '" + dyq.cgn(n) + "' is invalid.");
            }
        }
        dyo dyo2 = new dyo();
        dyo2.setName(field.getName());
        dyo2.setValue(n2);
        return dyo2;
    }

    private int aai(String string, String string2, boolean bl) {
        assert (string != null);
        assert (string2 != null);
        if (string2.equals("boolean")) {
            return 2;
        }
        if (string2.equals("double")) {
            return 3;
        }
        if (string2.equals("float")) {
            return 5;
        }
        if (string2.equals("int")) {
            if (bl) {
                return 6;
            }
            if (this.bnyb) {
                return 6;
            }
            Object[] objectArray = new String[]{"Bitmask Multiselection", "Enumeration", "int"};
            Object var5_5 = null;
            String string3 = (String)JOptionPane.showInputDialog(this, "What is the int field '" + string + "'", "Specify property type", 3, null, objectArray, "int");
            if (string3 == null) {
                throw new Exception("ValueType of field '" + string + "' could not be determined.");
            }
            if (string3.equals("Bitmask Multiselection")) {
                return 1;
            }
            if (string3.equals("Enumeration")) {
                return 4;
            }
            return 6;
        }
        if (string2.equals("long")) {
            return 7;
        }
        if (string2.equals("java.lang.String")) {
            return 10;
        }
        if (string2.equals("spenefett.util.SFVector3")) {
            return 9;
        }
        if (string2.equals("spenefett.util.SFVector2")) {
            return 11;
        }
        if (string2.equals("spenefett.util.SFColorRGBA")) {
            return 8;
        }
        throw new Exception("TypeName '" + string2 + "' is invalid.");
    }

    private static Class[] boj(String string) {
        Serializable serializable;
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        assert (classLoader != null);
        String string2 = string.replace('.', '/');
        Enumeration<URL> enumeration = classLoader.getResources(string2);
        ArrayList<File> arrayList = new ArrayList<File>();
        while (enumeration.hasMoreElements()) {
            serializable = enumeration.nextElement();
            arrayList.add(new File(((URL)serializable).getFile()));
        }
        serializable = new ArrayList();
        for (File file : arrayList) {
            ((ArrayList)serializable).addAll(mxe.aaa(file, string));
        }
        return ((ArrayList)serializable).toArray(new Class[((ArrayList)serializable).size()]);
    }

    private static List aaa(File file, String string) {
        File[] fileArray;
        ArrayList arrayList = new ArrayList();
        if (!file.exists()) {
            return arrayList;
        }
        for (File file2 : fileArray = file.listFiles()) {
            if (file2.isDirectory()) {
                if (file2.getName().contains(".")) continue;
                arrayList.addAll(mxe.aaa(file2, string + "." + file2.getName()));
                continue;
            }
            if (!file2.getName().endsWith(".class")) continue;
            arrayList.add(Class.forName(string + "." + file2.getName().substring(0, file2.getName().length() - 6)));
        }
        return arrayList;
    }
}

