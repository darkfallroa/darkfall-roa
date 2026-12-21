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

public class mzo
extends JPanel {
    private String Name = null;
    protected List boft = ner.rzj();

    public mzo(String string) {
        assert (string != null);
        this.Name = string;
    }

    @Override
    public final String getName() {
        assert (this.Name != null);
        return this.Name;
    }

    public final void aaa(mzn mzn2) {
        this.boft.add(mzn2);
    }

    public final List rxe() {
        return this.boft;
    }

    public final boolean rxf() {
        mzn mzn2 = null;
        boolean bl = true;
        for (int i = 0; i < this.boft.size(); ++i) {
            mzn2 = (mzn)this.boft.get(i);
            if (mzn2.rwx()) continue;
            nhv.aav(5, "SFXMLPropertyPane", "validatePane() Value of property '" + mzn2.getName() + "' is invalid.");
            bl = false;
        }
        return bl;
    }

    protected final void rxg() {
        assert (this.boft != null);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new Insets(5, 5, 5, 5);
        mzn mzn2 = null;
        for (int i = 0; i < this.boft.size(); ++i) {
            mzn2 = (mzn)this.boft.get(i);
            if (mzn2.getName().equals("Duration")) {
                gridBagConstraints.fill = 2;
                gridBagConstraints.gridx = 0;
                gridBagConstraints.gridy = i;
                gridBagConstraints.weightx = 0.0;
                gridBagConstraints.weighty = 0.0;
                this.add((Component)new JLabel(mzn2.getName() + " (Infinite = -2.0)"), gridBagConstraints);
            } else {
                gridBagConstraints.fill = 2;
                gridBagConstraints.gridx = 0;
                gridBagConstraints.gridy = i;
                gridBagConstraints.weightx = 0.0;
                gridBagConstraints.weighty = 0.0;
                this.add((Component)new JLabel(mzn2.getName()), gridBagConstraints);
            }
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.gridx = 1;
            mzn2.aaa(gridBagConstraints);
            this.add((Component)mzn2.rwv(), gridBagConstraints);
        }
        this.validate();
    }

    protected final mzn bpk(String string) {
        assert (string != null);
        mzn mzn2 = null;
        for (int i = 0; i < this.boft.size(); ++i) {
            mzn2 = (mzn)this.boft.get(i);
            if (!mzn2.getName().equals(string)) continue;
            return mzn2;
        }
        return null;
    }

    protected final int bpl(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getBitmaskValue() Could not find property '" + string + "'");
            assert (false);
            return -1;
        }
        if (mzn2.kem() != 1 && mzn2.kem() != 4) {
            nhv.aav(5, "SFXMLPropertyPane", "getBitmaskValue() Property '" + string + "' is not a bitmask property.");
            assert (false);
            return -1;
        }
        return (Integer)mzn2.anl();
    }

    protected final boolean bpm(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getBooleanValue() Could not find property '" + string + "'");
            assert (false);
            return false;
        }
        if (mzn2.kem() != 2) {
            nhv.aav(5, "SFXMLPropertyPane", "getBooleanValue() Property '" + string + "' is not a boolean property.");
            assert (false);
            return false;
        }
        return (Boolean)mzn2.anl();
    }

    protected final double bpn(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getDoubleValue() Could not find property '" + string + "'");
            assert (false);
            return 0.0;
        }
        if (mzn2.kem() != 3) {
            nhv.aav(5, "SFXMLPropertyPane", "getDoubleValue() Property '" + string + "' is not a double property.");
            assert (false);
            return 0.0;
        }
        return (Double)mzn2.anl();
    }

    protected final float bpo(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getFloatValue() Could not find property '" + string + "'");
            assert (false);
            return 0.0f;
        }
        if (mzn2.kem() != 5) {
            nhv.aav(5, "SFXMLPropertyPane", "getFloatValue() Property '" + string + "' is not a float property.");
            assert (false);
            return 0.0f;
        }
        return ((Float)mzn2.anl()).floatValue();
    }

    protected final int bpp(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getIntValue() Could not find property '" + string + "'");
            assert (false);
            return 0;
        }
        if (mzn2.kem() != 6) {
            nhv.aav(5, "SFXMLPropertyPane", "getIntValue() Property '" + string + "' is not an int property.");
            assert (false);
            return 0;
        }
        return (Integer)mzn2.anl();
    }

    protected final long bpq(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getLongValue() Could not find property '" + string + "'");
            assert (false);
            return 0L;
        }
        if (mzn2.kem() != 7) {
            nhv.aav(5, "SFXMLPropertyPane", "getLongValue() Property '" + string + "' is not a long property.");
            assert (false);
            return 0L;
        }
        return (Long)mzn2.anl();
    }

    protected final SFColorRGBA bpr(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getSFColorRGBAValue() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (mzn2.kem() != 8) {
            nhv.aav(5, "SFXMLPropertyPane", "getSFColorRGBAValue() Property '" + string + "' is not a SFColorRGBA property.");
            assert (false);
            return null;
        }
        return (SFColorRGBA)mzn2.anl();
    }

    protected final SFVector3 bps(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getSFVector3Value() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (mzn2.kem() != 9) {
            nhv.aav(5, "SFXMLPropertyPane", "getSFVector3Value() Property '" + string + "' is not a SFVector3 property.");
            assert (false);
            return null;
        }
        return (SFVector3)mzn2.anl();
    }

    protected final SFVector2 bpt(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getSFVector2Value() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (mzn2.kem() != 11) {
            nhv.aav(5, "SFXMLPropertyPane", "getSFVector2Value() Property '" + string + "' is not a SFVector2 property.");
            assert (false);
            return null;
        }
        return (SFVector2)mzn2.anl();
    }

    protected final String bpu(String string) {
        assert (string != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "getStringValue() Could not find property '" + string + "'");
            assert (false);
            return null;
        }
        if (mzn2.kem() != 10) {
            nhv.aav(5, "SFXMLPropertyPane", "getStringValue() Property '" + string + "' is not a string property.");
            assert (false);
            return null;
        }
        return (String)mzn2.anl();
    }

    protected final void aab(String string, Object object) {
        assert (string != null);
        assert (object != null);
        mzn mzn2 = this.bpk(string);
        if (mzn2 == null) {
            nhv.aav(5, "SFXMLPropertyPane", "setPropertyValue() Could not find property '" + string + "'");
            return;
        }
        mzn2.aae(object);
    }
}

