// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class iwn
extends JPanel {
    private String Name = null;
    protected List jkt = kvs.cgy();

    public iwn(String string) {
        assert (string != null);
        this.Name = string;
    }

    @Override
    public final String getName() {
        assert (this.Name != null);
        return this.Name;
    }

    public final void a(bed bed2) {
        this.jkt.add(bed2);
    }

    public final List getProperties() {
        return this.jkt;
    }

    public final boolean bKR() {
        bed bed2 = null;
        boolean bl2 = true;
        for (int i2 = 0; i2 < this.jkt.size(); ++i2) {
            bed2 = (bed)this.jkt.get(i2);
            if (bed2.JX()) continue;
            dkh.c(5, "SFXMLPropertyPane", "validatePane() Value of property '" + bed2.getName() + "' is invalid.");
            bl2 = false;
        }
        return bl2;
    }

    protected final void bKS() {
        assert (this.jkt != null);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        bed bed2 = null;
        for (int i2 = 0; i2 < this.jkt.size(); ++i2) {
            bed2 = (bed)this.jkt.get(i2);
            if (bed2.getName().equals("Duration")) {
                gridBagConstraints.fill = 2;
                gridBagConstraints.gridx = 0;
                gridBagConstraints.gridy = i2;
                gridBagConstraints.weightx = 0.0;
                gridBagConstraints.weighty = 0.0;
                this.add((Component)new JLabel(bed2.getName() + " (Infinite = " + -2.0 + ")"), gridBagConstraints);
            } else {
                gridBagConstraints.fill = 2;
                gridBagConstraints.gridx = 0;
                gridBagConstraints.gridy = i2;
                gridBagConstraints.weightx = 0.0;
                gridBagConstraints.weighty = 0.0;
                this.add((Component)new JLabel(bed2.getName()), gridBagConstraints);
            }
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.gridx = 1;
            bed2.a(gridBagConstraints);
            this.add((Component)bed2.getComponent(), gridBagConstraints);
        }
        this.validate();
    }

    protected final bed oC(String string) {
        assert (string != null);
        bed bed2 = null;
        for (int i2 = 0; i2 < this.jkt.size(); ++i2) {
            bed2 = (bed)this.jkt.get(i2);
            if (!bed2.getName().equals(string)) continue;
            return bed2;
        }
        return null;
    }

    protected final int oD(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getBitmaskValue() Could not find property '" + string + "'");
            assert (false);
            return -1;
        }
        if (bed2.vp() != 1 && bed2.vp() != 4) {
            dkh.c(5, "SFXMLPropertyPane", "getBitmaskValue() Property '" + string + "' is not a bitmask property.");
            assert (false);
            return -1;
        }
        return (Integer)bed2.getValue();
    }

    protected final boolean oE(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getBooleanValue() Could not find property '" + string + "'");
            assert (false);
            return false;
        }
        if (bed2.vp() != 2) {
            dkh.c(5, "SFXMLPropertyPane", "getBooleanValue() Property '" + string + "' is not a boolean property.");
            assert (false);
            return false;
        }
        return (Boolean)bed2.getValue();
    }

    protected final double oF(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getDoubleValue() Could not find property '" + string + "'");
            assert (false);
            return 0.0;
        }
        if (bed2.vp() != 3) {
            dkh.c(5, "SFXMLPropertyPane", "getDoubleValue() Property '" + string + "' is not a double property.");
            assert (false);
            return 0.0;
        }
        return (Double)bed2.getValue();
    }

    protected final float oG(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getFloatValue() Could not find property '" + string + "'");
            assert (false);
            return 0.0f;
        }
        if (bed2.vp() != 5) {
            dkh.c(5, "SFXMLPropertyPane", "getFloatValue() Property '" + string + "' is not a float property.");
            assert (false);
            return 0.0f;
        }
        return ((Float)bed2.getValue()).floatValue();
    }

    protected final int oH(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getIntValue() Could not find property '" + string + "'");
            assert (false);
            return 0;
        }
        if (bed2.vp() != 6) {
            dkh.c(5, "SFXMLPropertyPane", "getIntValue() Property '" + string + "' is not an int property.");
            assert (false);
            return 0;
        }
        return (Integer)bed2.getValue();
    }

    protected final long oI(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getLongValue() Could not find property '" + string + "'");
            assert (false);
            return 0L;
        }
        if (bed2.vp() != 7) {
            dkh.c(5, "SFXMLPropertyPane", "getLongValue() Property '" + string + "' is not a long property.");
            assert (false);
            return 0L;
        }
        return (Long)bed2.getValue();
    }

    protected final SFColorRGBA oJ(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getSFColorRGBAValue() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (bed2.vp() != 8) {
            dkh.c(5, "SFXMLPropertyPane", "getSFColorRGBAValue() Property '" + string + "' is not a SFColorRGBA property.");
            assert (false);
            return null;
        }
        return (SFColorRGBA)bed2.getValue();
    }

    protected final SFVector3 oK(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getSFVector3Value() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (bed2.vp() != 9) {
            dkh.c(5, "SFXMLPropertyPane", "getSFVector3Value() Property '" + string + "' is not a SFVector3 property.");
            assert (false);
            return null;
        }
        return (SFVector3)bed2.getValue();
    }

    protected final SFVector2 oL(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getSFVector2Value() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (bed2.vp() != 11) {
            dkh.c(5, "SFXMLPropertyPane", "getSFVector2Value() Property '" + string + "' is not a SFVector2 property.");
            assert (false);
            return null;
        }
        return (SFVector2)bed2.getValue();
    }

    protected final String oM(String string) {
        assert (string != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "getStringValue() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (bed2.vp() != 10) {
            dkh.c(5, "SFXMLPropertyPane", "getStringValue() Property '" + string + "' is not a string property.");
            assert (false);
            return null;
        }
        return (String)bed2.getValue();
    }

    protected final void a(String string, Object object) {
        assert (string != null);
        assert (object != null);
        bed bed2 = this.oC(string);
        if (bed2 == null) {
            dkh.c(5, "SFXMLPropertyPane", "setPropertyValue() Could not find property '" + string + "'");
            return;
        }
        bed2.setValue(object);
    }
}

