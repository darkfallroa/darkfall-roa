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

public class mzn {
    private dyp bnwh = null;
    private Object bodp = null;
    private JComponent bofr = null;
    private Color bobn = Color.white;

    public mzn(dyp dyp2, Object object) {
        assert (dyp2 != null);
        assert (object != null);
        this.bnwh = dyp2;
        this.bodp = object;
        this.ack();
    }

    public mzn(dyp dyp2, Object object, int[] nArray, String[] stringArray) {
        assert (dyp2 != null);
        assert (dyp2.kem() == 1 || dyp2.kem() == 4);
        assert (object != null);
        assert (nArray != null);
        assert (stringArray != null);
        assert (nArray.length == stringArray.length);
        this.bnwh = dyp2;
        this.bodp = object;
        switch (dyp2.kem()) {
            case 1: {
                mwg mwg2 = new mwg(0, nArray, stringArray, true);
                this.bofr = mwg2;
                break;
            }
            case 4: {
                mwg mwg3 = new mwg(0, nArray, stringArray, false);
                this.bofr = mwg3;
                break;
            }
        }
    }

    public String getName() {
        return this.bnwh.getName();
    }

    public int kem() {
        return this.bnwh.kem();
    }

    public int keq() {
        return this.bnwh.keq();
    }

    public Object anl() {
        return this.bodp;
    }

    public void aae(Object object) {
        this.bodp = object;
        if (this.bodp == null) {
            // empty if block
        }
        switch (this.bnwh.kem()) {
            case 1: 
            case 4: {
                Integer n = (Integer)object;
                ((mwg)this.bofr).dvk(n);
                break;
            }
            case 2: {
                ((JCheckBox)this.bofr).setSelected((Boolean)this.bodp);
                break;
            }
            case 3: 
            case 5: 
            case 6: 
            case 7: 
            case 9: 
            case 10: 
            case 11: {
                ((JTextField)this.bofr).setText(this.aqc());
                break;
            }
            case 8: {
                assert (this.bodp != null);
                ((mwk)this.bofr).setColor((SFColorRGBA)this.bodp);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public JComponent rwv() {
        assert (this.bofr != null);
        return this.bofr;
    }

    public String rww() {
        return this.bofr.getClass().getName() + "@" + Integer.toHexString(this.bofr.hashCode());
    }

    public void aaa(GridBagConstraints gridBagConstraints) {
        switch (this.bnwh.kem()) {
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

    public String aqc() {
        switch (this.bnwh.kem()) {
            case 1: 
            case 4: {
                return ((Integer)this.bodp).toString();
            }
            case 2: {
                return ((Boolean)this.bodp).toString();
            }
            case 3: {
                return ((Double)this.bodp).toString();
            }
            case 5: {
                return ((Float)this.bodp).toString();
            }
            case 6: {
                return ((Integer)this.bodp).toString();
            }
            case 7: {
                return ((Long)this.bodp).toString();
            }
            case 8: {
                return ((SFColorRGBA)this.bodp).toString();
            }
            case 9: {
                return ((SFVector3)this.bodp).toString();
            }
            case 11: {
                return ((SFVector2)this.bodp).toString();
            }
            case 10: {
                return (String)this.bodp;
            }
        }
        assert (false);
        return null;
    }

    public boolean rwx() {
        assert (this.bnwh.kem() > 0);
        assert (this.bofr != null);
        switch (this.bnwh.kem()) {
            case 1: 
            case 4: {
                return this.rwy();
            }
            case 2: {
                JCheckBox jCheckBox = (JCheckBox)this.bofr;
                this.bodp = jCheckBox.isSelected();
                return true;
            }
            case 3: 
            case 5: 
            case 6: 
            case 7: {
                return this.rwz();
            }
            case 8: {
                return this.rxa();
            }
            case 9: {
                return this.rxb();
            }
            case 11: {
                return this.rxc();
            }
            case 10: {
                return this.rxd();
            }
        }
        assert (false);
        return false;
    }

    private void ack() {
        assert (this.bnwh.kem() > 0);
        switch (this.bnwh.kem()) {
            case 2: {
                JCheckBox jCheckBox = new JCheckBox("", (boolean)((Boolean)this.bodp));
                this.bofr = jCheckBox;
                break;
            }
            case 3: 
            case 5: 
            case 6: 
            case 7: {
                JTextField jTextField = new JTextField(10);
                jTextField.setBackground(this.bobn);
                jTextField.setEditable(true);
                jTextField.setText(this.aqc());
                this.bofr = jTextField;
                break;
            }
            case 8: {
                assert (this.bodp != null);
                mwk mwk2 = new mwk((SFColorRGBA)this.bodp);
                this.bofr = mwk2;
                break;
            }
            case 9: {
                JTextField jTextField = new JTextField(15);
                jTextField.setBackground(this.bobn);
                jTextField.setEditable(true);
                jTextField.setText(this.aqc());
                this.bofr = jTextField;
                break;
            }
            case 11: {
                JTextField jTextField = new JTextField(15);
                jTextField.setBackground(this.bobn);
                jTextField.setEditable(true);
                jTextField.setText(this.aqc());
                this.bofr = jTextField;
                break;
            }
            case 10: {
                JTextField jTextField = new JTextField(25);
                jTextField.setBackground(this.bobn);
                jTextField.setEditable(true);
                jTextField.setText(this.aqc());
                this.bofr = jTextField;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private boolean rwy() {
        mwg mwg2 = (mwg)this.bofr;
        this.bodp = new Integer(mwg2.rue());
        return true;
    }

    private boolean rwz() {
        assert (this.bnwh.keq() == 1 || this.bnwh.keq() == 2 || this.bnwh.keq() == 3);
        assert (this.bofr instanceof JTextField) : this.bofr;
        JTextField jTextField = (JTextField)this.bofr;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            return false;
        }
        switch (this.bnwh.kem()) {
            case 3: {
                return this.bpg(string);
            }
            case 5: {
                return this.bph(string);
            }
            case 6: {
                return this.bpi(string);
            }
            case 7: {
                return this.bpj(string);
            }
        }
        assert (false);
        return false;
    }

    private boolean bpg(String string) {
        assert (this.bnwh.kem() == 3);
        assert (string != null);
        try {
            double d = Double.parseDouble(string);
            switch (this.bnwh.keq()) {
                case 1: {
                    this.bodp = new Double(d);
                    return true;
                }
                case 2: {
                    if (d < 0.0) {
                        return false;
                    }
                    this.bodp = new Double(d);
                    return true;
                }
                case 3: {
                    if (d <= 0.0) {
                        return false;
                    }
                    this.bodp = new Double(d);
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

    private boolean bph(String string) {
        assert (this.bnwh.kem() == 5);
        assert (string != null);
        try {
            float f = Float.parseFloat(string);
            switch (this.bnwh.keq()) {
                case 1: {
                    this.bodp = new Float(f);
                    return true;
                }
                case 2: {
                    if (f < 0.0f) {
                        return false;
                    }
                    this.bodp = new Float(f);
                    return true;
                }
                case 3: {
                    if (f <= 0.0f) {
                        return false;
                    }
                    this.bodp = new Float(f);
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

    private boolean bpi(String string) {
        assert (this.bnwh.kem() == 6);
        assert (string != null);
        try {
            int n = Integer.parseInt(string);
            switch (this.bnwh.keq()) {
                case 1: {
                    this.bodp = new Integer(n);
                    return true;
                }
                case 2: {
                    if (n < 0) {
                        return false;
                    }
                    this.bodp = new Integer(n);
                    return true;
                }
                case 3: {
                    if (n <= 0) {
                        return false;
                    }
                    this.bodp = new Integer(n);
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

    private boolean bpj(String string) {
        assert (this.bnwh.kem() == 7);
        assert (string != null);
        try {
            long l = Long.parseLong(string);
            switch (this.bnwh.keq()) {
                case 1: {
                    this.bodp = new Long(l);
                    return true;
                }
                case 2: {
                    if (l < 0L) {
                        return false;
                    }
                    this.bodp = new Long(l);
                    return true;
                }
                case 3: {
                    if (l <= 0L) {
                        return false;
                    }
                    this.bodp = new Long(l);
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

    private boolean rxa() {
        mwk mwk2 = (mwk)this.bofr;
        this.bodp = mwk2.getColor();
        return true;
    }

    private boolean rxb() {
        assert (this.bofr instanceof JTextField) : this.bofr;
        JTextField jTextField = (JTextField)this.bofr;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            if (this.bnwh.keq() == 1) {
                this.bodp = null;
                return true;
            }
            return false;
        }
        SFVector3 sFVector3 = SFVector3.parseVector3(string);
        if (sFVector3 == null) {
            return false;
        }
        this.bodp = sFVector3;
        return true;
    }

    private boolean rxc() {
        assert (this.bofr instanceof JTextField) : this.bofr;
        JTextField jTextField = (JTextField)this.bofr;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            if (this.bnwh.keq() == 1) {
                this.bodp = null;
                return true;
            }
            return false;
        }
        SFVector2 sFVector2 = SFVector2.parseVector2(string);
        if (sFVector2 == null) {
            return false;
        }
        this.bodp = sFVector2;
        return true;
    }

    private boolean rxd() {
        assert (this.bofr instanceof JTextField) : this.bofr;
        JTextField jTextField = (JTextField)this.bofr;
        String string = jTextField.getText();
        if (string == null || string.trim().equals("")) {
            if (this.bnwh.keq() == 1) {
                this.bodp = null;
                return true;
            }
            return false;
        }
        this.bodp = string;
        return true;
    }
}

