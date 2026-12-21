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
import spenefett.gamelogic.framework.object.specialeffect.components.SFSpecialEffectComponent;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFactory;

public class xg
extends JFrame
implements ActionListener {
    public static final String Wj = "spenefett";
    public static final String Wk = "spenefett.gamelogic.framework.object.specialeffect.atoms";
    public static final String Wl = "spenefett.gamelogic.framework.object.specialeffect.effects";
    public static final String Wm = "spenefett.request";
    public static final String Wn = "spenefett.gamelogic.framework.object.specialeffect.components";
    public static final String Wo = "atoms.SFSpecialEffectParticleAtom";
    public static final String Wp = "SFSpecialEffectSingleSphericalLight";
    public static final String Wq = "relationrequest.SFTracerToObjectPositionalRelationRequest";
    public static final String Wr = "relationrequest.SFTracerToObjectPositionalRelationRequest";
    public static final String Ws = "spenefett.gamelogic.framework.object.logicobject.SFLogicObject";
    public static final String Wt = "spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect";
    private fwq Wu = null;
    private boolean Wv = true;
    private JComboBox Ww = null;
    private JComboBox Wx = null;
    private JTextField Wy = null;
    private JPanel Wz = null;
    private String[] WA = null;
    private String[] WB = null;
    private List WC = kvs.cgy();
    private Map WD = hsj.bvZ();
    private bqk WE = null;
    private agi WF = null;
    private boolean WG = false;

    public xg(fwq fwq2, boolean bl2) {
        this.Wu = fwq2;
        this.Wv = bl2;
        JPanel jPanel = (JPanel)this.getContentPane();
        this.Wz = new JPanel();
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
        jPanel.add((Component)this.pa(), gridBagConstraints);
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        jPanel.add((Component)new JScrollPane(this.Wz), gridBagConstraints);
        this.setSize(600, 600);
        this.setLocation(100, 100);
        this.setVisible(true);
        this.WA = new String[]{lsq.LL(1), lsq.LL(4)};
        this.WB = lsq.cqH();
        this.Wx = new JComboBox<String>(this.WA);
        this.Wx.addActionListener(this);
    }

    public void ag(boolean bl2) {
        this.Wv = bl2;
        if (this.Wv) {
            this.setTitle("Class Reflector");
            this.Ww.setSelectedItem(Wl);
            this.Wy.setText(Wp);
            this.WE = null;
        } else {
            this.setTitle("Enumeration Reflector");
            this.Ww.setSelectedItem(Wm);
            this.Wy.setText("relationrequest.SFTracerToObjectPositionalRelationRequest");
            this.WF = null;
        }
        this.Wz.removeAll();
        this.validate();
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        assert (!this.Wv);
        if (this.WF == null) {
            return;
        }
        String string = (String)((JComboBox)actionEvent.getSource()).getSelectedItem();
        int n2 = lsq.se(string);
        this.WF.dG(n2);
        dkh.c(0, "SFXMLClassReflector", "actionPerformed() ValueType='" + this.WF.vr() + "'");
    }

    private JPanel pa() {
        JPanel jPanel = new JPanel();
        String[] stringArray = new String[]{Wj, Wk, Wl, Wm, Wn};
        JLabel jLabel = new JLabel("PackageName");
        this.Ww = new JComboBox<String>(stringArray);
        JLabel jLabel2 = new JLabel("ClassName");
        this.Wy = new JTextField(null, 25);
        this.Wy.setEditable(true);
        JButton jButton = new JButton("Reflect Class");
        jButton.addActionListener(new azj(this));
        JButton jButton2 = new JButton("Reflect All Classes");
        jButton2.addActionListener(new azi(this));
        JButton jButton3 = new JButton("Change");
        jButton3.addActionListener(new azh(this));
        JButton jButton4 = new JButton("Save Files");
        jButton4.addActionListener(new azg(this));
        JButton jButton5 = new JButton("Cancel");
        jButton5.addActionListener(new azf(this));
        JButton jButton6 = new JButton("Select All");
        jButton6.addActionListener(new aze(this));
        JButton jButton7 = new JButton("Unselect All");
        jButton7.addActionListener(new azd(this));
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
        jPanel.add((Component)this.Ww, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        jPanel.add((Component)this.Wy, gridBagConstraints);
        gridBagConstraints.anchor = 13;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jPanel4, gridBagConstraints);
        return jPanel;
    }

    private void pb() {
        assert (this.Wv);
        if (this.WE == null) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        int n2 = this.WC.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            iar iar2 = (iar)this.WC.get(i2);
            if (iar2.iZU) continue;
            arrayList.add(iar2.cmc);
        }
        this.WE.a(arrayList.toArray(new gor[arrayList.size()]));
        if (this.WD.containsKey(this.WE.getName())) {
            dkh.c(0, "SFXMLClassReflector", "changeReflectedClass() Updated class '" + this.WE.getName() + "'");
        } else {
            dkh.c(0, "SFXMLClassReflector", "changeReflectedClass() Added class '" + this.WE.getName() + "'");
        }
        this.WD.put(this.WE.getName(), this.WE);
        if (this.WE.Vg() != null) {
            this.WD.put(this.WE.Vg(), this.WE);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void bk(String string) {
        try {
            Class[] classArray;
            this.WG = true;
            for (Class clazz : classArray = xg.bo(string)) {
                if (clazz.getSimpleName().equals("SFSpecialEffectFactory") || clazz.getSimpleName().equals("SFSpecialEffectFlags")) continue;
                this.bl(clazz.getSimpleName());
                this.pb();
            }
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "reflectClassAll() : failed to find classes in package " + string + " because" + exception);
        }
        finally {
            this.WG = false;
        }
    }

    private void bl(String string) {
        assert (this.Wz != null);
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFXMLClassReflector", "reflectClass() ClassName is null.");
            return;
        }
        String string2 = (String)this.Ww.getSelectedItem() + "." + string;
        try {
            Object object;
            Class<?> clazz = Class.forName(string2);
            ArrayList arrayList = kvs.cgy();
            this.a(clazz, arrayList, false);
            this.WC.clear();
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                object = (Field)arrayList.get(i2);
                iar iar2 = new iar();
                iar2.cmc = this.a((Field)object);
                iar2.mm(false);
                this.WC.add(iar2);
            }
            bqk bqk2 = (bqk)this.WD.get(string = string.substring(string.lastIndexOf(46) + 1, string.length()));
            if (bqk2 != null) {
                dkh.c(0, "SFXMLClassReflector", "reflectClass() Class '" + string + "' already exists.");
                gor[] gorArray = bqk2.Vh();
                object = null;
                for (int i3 = 0; i3 < this.WC.size(); ++i3) {
                    iar iar3 = (iar)this.WC.get(i3);
                    object = this.a(iar3.cmc, gorArray);
                    if (object == null) continue;
                    iar3.cmc.wR(((gor)object).JV());
                    iar3.iZU = false;
                }
            }
            if (!this.WG) {
                JPanel jPanel = new JPanel();
                jPanel.setBorder(BorderFactory.createTitledBorder(string));
                this.a(jPanel, this.WC);
                this.Wz.add(jPanel);
                this.validate();
            }
            this.WE = new bqk();
            this.WE.setName(string);
            this.WE.setPackageName(string2.substring(0, string2.length() - string.length() - 1));
            this.WE.el(this.bm(string2));
            dkh.c(0, "SFXMLClassReflector", "reflectClass() Reflected class '" + string2 + "'");
        }
        catch (ClassNotFoundException classNotFoundException) {
            dkh.c(5, "SFXMLClassReflector", "reflectClass() ClassName '" + string2 + "' is invalid.");
        }
        catch (Exception exception) {
            dkh.c(5, "SFXMLClassReflector", "reflectClass() Reflecting class '" + string2 + "' failed.");
            dkh.log("SFXMLClassReflector", exception);
        }
    }

    private void a(JPanel jPanel, List list) {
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
        int n2 = 0;
        int n3 = list.size();
        while (n2 < n3) {
            iar iar2 = (iar)list.get(n2);
            JCheckBox jCheckBox = new JCheckBox("", true);
            jCheckBox.addItemListener(iar2);
            jCheckBox.setSelected(!iar2.iZU);
            iar2.iZT = jCheckBox;
            JComboBox<String> jComboBox = new JComboBox<String>(this.WB);
            jComboBox.setSelectedItem(iar2.cmc.bhu());
            jComboBox.addActionListener(iar2);
            gridBagConstraints.fill = 2;
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = n2++;
            gridBagConstraints.weightx = 0.0;
            gridBagConstraints.weighty = 0.0;
            jPanel.add((Component)new JLabel(iar2.cmc.getName()), gridBagConstraints);
            gridBagConstraints.gridx = 1;
            gridBagConstraints.fill = 0;
            jPanel.add((Component)jCheckBox, gridBagConstraints);
            gridBagConstraints.gridx = 2;
            jPanel.add(jComboBox, gridBagConstraints);
        }
    }

    private gor a(gor gor2, gor[] gorArray) {
        assert (gor2 != null);
        assert (gorArray != null);
        int n2 = gorArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!gor2.getName().equals(gorArray[i2].getName())) continue;
            return gorArray[i2];
        }
        return null;
    }

    private String bm(String string) {
        assert (string != null);
        if (string.startsWith(Wl)) {
            int n2 = SFSpecialEffectFactory.getEffectClassType(string);
            return lut.LO(n2);
        }
        if (string.startsWith(Wn)) {
            Class<?> clazz = Class.forName(string);
            SFSpecialEffectComponent sFSpecialEffectComponent = (SFSpecialEffectComponent)clazz.newInstance();
            return lut.a(sFSpecialEffectComponent.getComponentType());
        }
        return null;
    }

    private void pc() {
        assert (!this.Wv);
        if (this.WF == null) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < this.WC.size(); ++i2) {
            jja jja2 = (jja)this.WC.get(i2);
            if (jja2.iZU) continue;
            arrayList.add(jja2.jCM);
        }
        this.WF.a(arrayList.toArray(new lgh[arrayList.size()]));
        if (this.WD.containsKey(this.WF.getName())) {
            dkh.c(0, "SFXMLClassReflector", "changeReflectedEnumeration() Updated enumeration '" + this.WF.getName() + "'");
        } else {
            dkh.c(0, "SFXMLClassReflector", "changeReflectedEnumeration() Added enumeration '" + this.WF.getName() + "'");
        }
        this.WD.put(this.WF.getName(), this.WF);
    }

    private void bn(String string) {
        assert (this.Wz != null);
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFXMLClassReflector", "reflectEnumeration() ClassName is null.");
            return;
        }
        String string2 = (String)this.Ww.getSelectedItem() + "." + string;
        try {
            lgh[] lghArray;
            Class<?> clazz = Class.forName(string2);
            ArrayList arrayList = kvs.cgy();
            this.a(clazz, arrayList, true);
            this.WC.clear();
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                lghArray = (Field)arrayList.get(i2);
                jja jja2 = new jja();
                jja2.jCM = this.b((Field)lghArray);
                jja2.iZU = false;
                this.WC.add(jja2);
            }
            string = string.substring(string.lastIndexOf(46) + 1, string.length());
            agi agi2 = (agi)this.WD.get(string);
            n2 = 4;
            if (agi2 != null) {
                dkh.c(0, "SFXMLClassReflector", "reflectEnumeration() Enumeration '" + agi2.getName() + "' already exists.");
                this.Wx.setSelectedItem(agi2.vr());
                n2 = agi2.vp();
                lghArray = agi2.vq();
                for (int i3 = 0; i3 < this.WC.size(); ++i3) {
                    jja jja3 = (jja)this.WC.get(i3);
                    jja3.iZU = this.a(jja3.jCM, lghArray);
                }
            }
            lghArray = new JPanel();
            lghArray.setBorder(BorderFactory.createTitledBorder(string));
            this.b((JPanel)lghArray, this.WC);
            this.Wz.add((Component)lghArray);
            this.validate();
            this.WF = new agi();
            this.WF.setName(string);
            this.WF.setClassName(string2);
            this.WF.dG(n2);
            dkh.c(0, "SFXMLClassReflector", "reflectEnumeration() Reflected enumeration '" + string2 + "'");
        }
        catch (ClassNotFoundException classNotFoundException) {
            dkh.c(5, "SFXMLClassReflector", "reflectEnumeration() ClassName '" + string2 + "' is invalid.");
        }
        catch (Exception exception) {
            exception.printStackTrace();
            dkh.c(5, "SFXMLClassReflector", "reflectEnumeration() Reflecting class '" + string2 + "' failed.");
            dkh.log("SFXMLClassReflector", exception);
        }
    }

    private void b(JPanel jPanel, List list) {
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
        jPanel.add((Component)this.Wx, gridBagConstraints);
        jja jja2 = null;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            jja2 = (jja)list.get(i2);
            gridBagConstraints.fill = 2;
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = i2 + 1;
            gridBagConstraints.weightx = 0.0;
            gridBagConstraints.weighty = 0.0;
            jPanel.add((Component)new JLabel(jja2.jCM.getName()), gridBagConstraints);
            gridBagConstraints.gridx = 1;
            jPanel.add((Component)new JLabel("" + jja2.jCM.getValue()), gridBagConstraints);
            JCheckBox jCheckBox = new JCheckBox("", true);
            jCheckBox.setSelected(!jja2.iZU);
            jCheckBox.addItemListener(jja2);
            jja2.iZT = jCheckBox;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.gridx = 2;
            gridBagConstraints.fill = 0;
            jPanel.add((Component)jCheckBox, gridBagConstraints);
        }
    }

    private boolean a(lgh lgh2, lgh[] lghArray) {
        assert (lgh2 != null);
        assert (lghArray != null);
        for (int i2 = 0; i2 < lghArray.length; ++i2) {
            if (!lgh2.getName().equals(lghArray[i2].getName())) continue;
            return false;
        }
        return true;
    }

    private void a(Class clazz, List list, boolean bl2) {
        Class clazz2;
        Field[] fieldArray = clazz.getDeclaredFields();
        if (fieldArray != null) {
            for (int i2 = 0; i2 < fieldArray.length; ++i2) {
                int n2 = fieldArray[i2].getModifiers();
                if (bl2) {
                    if (!Modifier.isStatic(n2) || !Modifier.isFinal(n2) || !fieldArray[i2].getType().getName().equals("int")) continue;
                    list.add(fieldArray[i2]);
                    continue;
                }
                if (Modifier.isStatic(n2) && Modifier.isFinal(n2) || this.a(clazz.getName(), fieldArray[i2].getName(), fieldArray[i2].getType().getName())) continue;
                if (!this.a(clazz, fieldArray[i2])) {
                    dkh.c(4, "SFXMLClassReflector", "getFields() Field '" + fieldArray[i2].getName() + " does not contain get/set methods.");
                    continue;
                }
                list.add(fieldArray[i2]);
            }
        }
        if ((clazz2 = clazz.getSuperclass()) == null || clazz2.getName().equals(Ws)) {
            return;
        }
        this.a(clazz2, list, bl2);
    }

    private boolean a(String string, String string2, String string3) {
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
        if (string.equals(Wt)) {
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

    private boolean a(Class clazz, Field field) {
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
            dkh.c(4, "SFXMLClassReflector", "containsGetSetMethods() Class '" + string + "' does not contain method '" + string2 + "'");
            return false;
        }
        try {
            string2 = "set" + field.getName();
            int n2 = this.d(field.getName(), field.getType().getName(), false);
            clazz.getMethod(string2, gor.wS(n2));
        }
        catch (Exception exception) {
            dkh.c(4, "SFXMLClassReflector", "containsGetSetMethods() Class '" + string + "' does not contain method '" + string2 + "'");
            return false;
        }
        return true;
    }

    private gor a(Field field) {
        Object object;
        int n2 = this.d(field.getName(), field.getType().getName(), false);
        int n3 = 1;
        switch (n2) {
            case 1: 
            case 4: {
                object = (agi)this.WD.get(field.getName());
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
                throw new Exception("ValueType '" + lsq.LL(n2) + "' is invalid.");
            }
        }
        object = new gor();
        ((gor)object).setName(field.getName());
        ((gor)object).dG(n2);
        ((gor)object).wR(n3);
        return object;
    }

    private lgh b(Field field) {
        int n2 = this.d(field.getName(), field.getType().getName(), true);
        int n3 = 0;
        switch (n2) {
            case 6: {
                n3 = field.getInt(null);
                break;
            }
            default: {
                throw new Exception("ValueType '" + lsq.LL(n2) + "' is invalid.");
            }
        }
        lgh lgh2 = new lgh();
        lgh2.setName(field.getName());
        lgh2.setValue(n3);
        return lgh2;
    }

    private int d(String string, String string2, boolean bl2) {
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
            if (bl2) {
                return 6;
            }
            if (this.WG) {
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

    private static Class[] bo(String string) {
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
            ((ArrayList)serializable).addAll(xg.a(file, string));
        }
        return ((ArrayList)serializable).toArray(new Class[((ArrayList)serializable).size()]);
    }

    private static List a(File file, String string) {
        File[] fileArray;
        ArrayList arrayList = new ArrayList();
        if (!file.exists()) {
            return arrayList;
        }
        for (File file2 : fileArray = file.listFiles()) {
            if (file2.isDirectory()) {
                if (file2.getName().contains(".")) continue;
                arrayList.addAll(xg.a(file2, string + "." + file2.getName()));
                continue;
            }
            if (!file2.getName().endsWith(".class")) continue;
            arrayList.add(Class.forName(string + '.' + file2.getName().substring(0, file2.getName().length() - 6)));
        }
        return arrayList;
    }

    static /* synthetic */ JPanel a(xg xg2) {
        return xg2.Wz;
    }

    static /* synthetic */ boolean b(xg xg2) {
        return xg2.Wv;
    }

    static /* synthetic */ JTextField c(xg xg2) {
        return xg2.Wy;
    }

    static /* synthetic */ void a(xg xg2, String string) {
        xg2.bl(string);
    }

    static /* synthetic */ void b(xg xg2, String string) {
        xg2.bn(string);
    }

    static /* synthetic */ JComboBox d(xg xg2) {
        return xg2.Ww;
    }

    static /* synthetic */ void c(xg xg2, String string) {
        xg2.bk(string);
    }

    static /* synthetic */ void e(xg xg2) {
        xg2.pb();
    }

    static /* synthetic */ void f(xg xg2) {
        xg2.pc();
    }

    static /* synthetic */ fwq g(xg xg2) {
        return xg2.Wu;
    }

    static /* synthetic */ List h(xg xg2) {
        return xg2.WC;
    }
}

