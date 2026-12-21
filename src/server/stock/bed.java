// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.GridBagConstraints;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JTextField;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bed {
    private gor cmc = null;
    private Object JJ = null;
    private JComponent cmd = null;
    private Color ckW = Color.white;

    public bed(gor gor2, Object object) {
        assert (gor2 != null);
        assert (object != null);
        this.cmc = gor2;
        this.JJ = object;
        this.init();
    }

    public bed(gor gor2, Object object, int[] nArray, String[] stringArray) {
        assert (gor2 != null);
        assert (gor2.vp() == 1 || gor2.vp() == 4);
        assert (object != null);
        assert (nArray != null);
        assert (stringArray != null);
        assert (nArray.length == stringArray.length);
        this.cmc = gor2;
        this.JJ = object;
        switch (gor2.vp()) {
            case 1: {
                cbt cbt2 = new cbt(0, nArray, stringArray, true);
                this.cmd = cbt2;
                break;
            }
            case 4: {
                cbt cbt3 = new cbt(0, nArray, stringArray, false);
                this.cmd = cbt3;
                break;
            }
        }
    }

    public String getName() {
        return this.cmc.getName();
    }

    public int vp() {
        return this.cmc.vp();
    }

    public int JV() {
        return this.cmc.JV();
    }

    public Object getValue() {
        return this.JJ;
    }

    public void setValue(Object object) {
        this.JJ = object;
        if (this.JJ == null) {
            // empty if block
        }
        switch (this.cmc.vp()) {
            case 1: 
            case 4: {
                Integer n2 = (Integer)object;
                ((cbt)this.cmd).kN(n2);
                break;
            }
            case 2: {
                ((JCheckBox)this.cmd).setSelected((Boolean)this.JJ);
                break;
            }
            case 3: 
            case 5: 
            case 6: 
            case 7: 
            case 9: 
            case 10: 
            case 11: {
                ((JTextField)this.cmd).setText(this.getStringValue());
                break;
            }
            case 8: {
                assert (this.JJ != null);
                ((ftg)this.cmd).setColor((SFColorRGBA)this.JJ);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public JComponent getComponent() {
        assert (this.cmd != null);
        return this.cmd;
    }

    public String JW() {
        return this.cmd.getClass().getName() + "@" + Integer.toHexString(this.cmd.hashCode());
    }

    public void a(GridBagConstraints gridBagConstraints) {
        switch (this.cmc.vp()) {
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 11: {
                gridBagConstraints.fill = 0;
                break;
            }
            case 10: {
                gridBagConstraints.fill = 2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public String getStringValue() {
        switch (this.cmc.vp()) {
            case 1: 
            case 4: {
                return ((Integer)this.JJ).toString();
            }
            case 2: {
                return ((Boolean)this.JJ).toString();
            }
            case 3: {
                return ((Double)this.JJ).toString();
            }
            case 5: {
                return ((Float)this.JJ).toString();
            }
            case 6: {
                return ((Integer)this.JJ).toString();
            }
            case 7: {
                return ((Long)this.JJ).toString();
            }
            case 8: {
                return ((SFColorRGBA)this.JJ).toString();
            }
            case 9: {
                return ((SFVector3)this.JJ).toString();
            }
            case 11: {
                return ((SFVector2)this.JJ).toString();
            }
            case 10: {
                return (String)this.JJ;
            }
        }
        assert (false);
        return null;
    }

    public boolean JX() {
        assert (this.cmc.vp() > 0);
        assert (this.cmd != null);
        switch (this.cmc.vp()) {
            case 1: 
            case 4: {
                return this.JY();
            }
            case 2: {
                JCheckBox jCheckBox = (JCheckBox)this.cmd;
                this.JJ = jCheckBox.isSelected();
                return true;
            }
            case 3: 
            case 5: 
            case 6: 
            case 7: {
                return this.JZ();
            }
            case 8: {
                return this.Ka();
            }
            case 9: {
                return this.Kb();
            }
            case 11: {
                return this.Kc();
            }
            case 10: {
                return this.Kd();
            }
        }
        assert (false);
        return false;
    }

    private void init() {
        assert (this.cmc.vp() > 0);
        switch (this.cmc.vp()) {
            case 2: {
                JCheckBox jCheckBox = new JCheckBox("", (boolean)((Boolean)this.JJ));
                this.cmd = jCheckBox;
                break;
            }
            case 3: 
            case 5: 
            case 6: 
            case 7: {
                JTextField jTextField = new JTextField(10);
                jTextField.setBackground(this.ckW);
                jTextField.setEditable(true);
                jTextField.setText(this.getStringValue());
                this.cmd = jTextField;
                break;
            }
            case 8: {
                assert (this.JJ != null);
                ftg ftg2 = new ftg((SFColorRGBA)this.JJ);
                this.cmd = ftg2;
                break;
            }
            case 9: {
                JTextField jTextField = new JTextField(15);
                jTextField.setBackground(this.ckW);
                jTextField.setEditable(true);
                jTextField.setText(this.getStringValue());
                this.cmd = jTextField;
                break;
            }
            case 11: {
                JTextField jTextField = new JTextField(15);
                jTextField.setBackground(this.ckW);
                jTextField.setEditable(true);
                jTextField.setText(this.getStringValue());
                this.cmd = jTextField;
                break;
            }
            case 10: {
                JTextField jTextField = new JTextField(25);
                jTextField.setBackground(this.ckW);
                jTextField.setEditable(true);
                jTextField.setText(this.getStringValue());
                this.cmd = jTextField;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private boolean JY() {
        cbt cbt2 = (cbt)this.cmd;
        this.JJ = new Integer(cbt2.abh());
        return true;
    }

    private boolean JZ() {
        assert (this.cmc.JV() == 1 || this.cmc.JV() == 2 || this.cmc.JV() == 3);
        assert (this.cmd instanceof JTextField) : this.cmd;
        JTextField jTextField = (JTextField)this.cmd;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            return false;
        }
        switch (this.cmc.vp()) {
            case 3: {
                return this.dB(string);
            }
            case 5: {
                return this.dC(string);
            }
            case 6: {
                return this.dD(string);
            }
            case 7: {
                return this.dE(string);
            }
        }
        assert (false);
        return false;
    }

    private boolean dB(String string) {
        assert (this.cmc.vp() == 3);
        assert (string != null);
        try {
            double d2 = Double.parseDouble(string);
            switch (this.cmc.JV()) {
                case 1: {
                    this.JJ = new Double(d2);
                    return true;
                }
                case 2: {
                    if (d2 < 0.0) {
                        return false;
                    }
                    this.JJ = new Double(d2);
                    return true;
                }
                case 3: {
                    if (d2 <= 0.0) {
                        return false;
                    }
                    this.JJ = new Double(d2);
                    return true;
                }
            }
            assert (false);
            return false;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean dC(String string) {
        assert (this.cmc.vp() == 5);
        assert (string != null);
        try {
            float f2 = Float.parseFloat(string);
            switch (this.cmc.JV()) {
                case 1: {
                    this.JJ = new Float(f2);
                    return true;
                }
                case 2: {
                    if (f2 < 0.0f) {
                        return false;
                    }
                    this.JJ = new Float(f2);
                    return true;
                }
                case 3: {
                    if (f2 <= 0.0f) {
                        return false;
                    }
                    this.JJ = new Float(f2);
                    return true;
                }
            }
            assert (false);
            return false;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean dD(String string) {
        assert (this.cmc.vp() == 6);
        assert (string != null);
        try {
            int n2 = Integer.parseInt(string);
            switch (this.cmc.JV()) {
                case 1: {
                    this.JJ = new Integer(n2);
                    return true;
                }
                case 2: {
                    if (n2 < 0) {
                        return false;
                    }
                    this.JJ = new Integer(n2);
                    return true;
                }
                case 3: {
                    if (n2 <= 0) {
                        return false;
                    }
                    this.JJ = new Integer(n2);
                    return true;
                }
            }
            assert (false);
            return false;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean dE(String string) {
        assert (this.cmc.vp() == 7);
        assert (string != null);
        try {
            long l2 = Long.parseLong(string);
            switch (this.cmc.JV()) {
                case 1: {
                    this.JJ = new Long(l2);
                    return true;
                }
                case 2: {
                    if (l2 < 0L) {
                        return false;
                    }
                    this.JJ = new Long(l2);
                    return true;
                }
                case 3: {
                    if (l2 <= 0L) {
                        return false;
                    }
                    this.JJ = new Long(l2);
                    return true;
                }
            }
            assert (false);
            return false;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean Ka() {
        ftg ftg2 = (ftg)this.cmd;
        this.JJ = ftg2.getColor();
        return true;
    }

    private boolean Kb() {
        assert (this.cmd instanceof JTextField) : this.cmd;
        JTextField jTextField = (JTextField)this.cmd;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            if (this.cmc.JV() == 1) {
                this.JJ = null;
                return true;
            }
            return false;
        }
        SFVector3 sFVector3 = SFVector3.parseVector3(string);
        if (sFVector3 == null) {
            return false;
        }
        this.JJ = sFVector3;
        return true;
    }

    private boolean Kc() {
        assert (this.cmd instanceof JTextField) : this.cmd;
        JTextField jTextField = (JTextField)this.cmd;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            if (this.cmc.JV() == 1) {
                this.JJ = null;
                return true;
            }
            return false;
        }
        SFVector2 sFVector2 = SFVector2.parseVector2(string);
        if (sFVector2 == null) {
            return false;
        }
        this.JJ = sFVector2;
        return true;
    }

    private boolean Kd() {
        assert (this.cmd instanceof JTextField) : this.cmd;
        JTextField jTextField = (JTextField)this.cmd;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            if (this.cmc.JV() == 1) {
                this.JJ = null;
                return true;
            }
            return false;
        }
        this.JJ = string;
        return true;
    }
}

