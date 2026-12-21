// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class prm
extends olb {
    private ArrayList cbds = null;
    private final String[] cbdt = new String[]{"GUID", "Filename", "Type", "Tile", "Category"};
    private final int[] cbdu = new int[]{50, 280, 80, 50, 70};
    private final int cbdv = this.cbdt.length;

    public prm() {
    }

    public prm(Collection collection) {
        this.cbds = new ArrayList(collection);
    }

    public void abc(Collection collection) {
        this.cbds = new ArrayList(collection);
    }

    public Class getColumnClass(int n) {
        switch (n) {
            case 0: {
                return Integer.class;
            }
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        switch (n2) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.cbds != null) {
            return this.cbds.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.cbdv;
    }

    public void aae(duw duw2) {
        System.out.println("SFObjectTableModel: Adding Object!");
    }

    public SFObject edq(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length && n >= 0) {
            n2 = this.bxms[n];
        }
        SFObject sFObject = null;
        if (n2 >= 0 && n2 < this.cbds.size()) {
            sFObject = (SFObject)this.cbds.get(n2);
        }
        return sFObject;
    }

    public boolean ecd(int n) {
        SFObject sFObject = this.edq(n);
        if (sFObject != null) {
            this.cbds.remove(sFObject);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        SFObject sFObject = this.edq(n);
        if (sFObject == null) {
            return "[null]";
        }
        switch (n2) {
            case 0: {
                return new Integer(sFObject.getGUID().getObjectGUID());
            }
            case 1: {
                if (sFObject instanceof bps) {
                    return ((bps)sFObject).esl();
                }
                if (sFObject instanceof dwx) {
                    return ((dwx)sFObject).fjx();
                }
                if (sFObject.getObjectType() == 28) {
                    return sFObject.getClass().getSimpleName() + " (" + sFObject.getObjectDescriptionFilename() + ")";
                }
                return sFObject.getObjectDescriptionFilename();
            }
            case 2: {
                if (sFObject.getObjectType() > bbi.hxo.length) {
                    nhv.aav(4, this.getClass().getSimpleName(), "getValueAt() WrongObjectType [" + sFObject.getObjectType() + "] for Object [" + String.valueOf(sFObject) + "]");
                    return "INVALID TYPE = " + sFObject.getObjectType();
                }
                return bbi.hxo[sFObject.getObjectType()];
            }
            case 3: {
                if (sFObject instanceof bbj) {
                    bbj bbj2 = (bbj)((Object)sFObject);
                    SFVector3 sFVector3 = bbj2.getPosition();
                    return SFDarkfallConfig.ajj(sFVector3) + "(" + SFDarkfallConfig.ajk(sFVector3) + ")";
                }
                return "--";
            }
            case 4: {
                String string = (String)SFWorldbuilderGlobals.bvyy.get(sFObject.getGUID());
                if (string == null) {
                    return "--";
                }
                return string;
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.cbdt[n];
    }

    public int[] uch() {
        return this.cbdu;
    }
}

