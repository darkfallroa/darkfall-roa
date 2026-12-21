// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGamelogicInfo;

public class cpo {
    private int ResourceType = -1;
    private SFMeshItem[] qqe = null;
    private cpp qqf = null;

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public SFMeshItem[] gsg() {
        return this.qqe;
    }

    public void aaa(SFMeshItem[] sFMeshItemArray) {
        this.qqe = sFMeshItemArray;
    }

    public void aab(SFMeshItem sFMeshItem) {
        assert (this.qqe != null);
        SFMeshItem[] sFMeshItemArray = new SFMeshItem[this.qqe.length + 1];
        for (SFMeshItem sFMeshItemArray[var3_3] : this.qqe) {
        }
        sFMeshItemArray[this.qqe.length] = sFMeshItem;
        this.qqe = sFMeshItemArray;
    }

    public cpo gsh() {
        cpo cpo2;
        block3: {
            assert (this.qqe != null);
            cpo2 = null;
            try {
                Class<?> clazz = this.getClass();
                cpo2 = (cpo)clazz.newInstance();
                this.aaa(cpo2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFPaperdollItem", "createCopy() Unable to create copy of paperdollitem.");
                nhv.aav(5, "SFPaperdollItem", "createCopy() Exception: " + String.valueOf(exception));
                if (qqg) break block3;
                throw new AssertionError();
            }
        }
        return cpo2;
    }

    public String gsi() {
        String string = this.gsl();
        return string.substring(2, string.length());
    }

    public final SFPaperdollConstants$LayerTypes gsj() {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.ResourceType);
        if (njb2 == null) {
            return null;
        }
        return njb2.fnn();
    }

    public SFMeshItem aaa(SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes, int n) {
        int n2 = this.qqe.length;
        for (int i = 0; i < n2; ++i) {
            if (this.qqe[i].grk() != sFMeshItem$MeshItemTypes || this.qqe[i].grl() != n) continue;
            return this.qqe[i];
        }
        return null;
    }

    public final cpp gsk() {
        if (this.qqf == null) {
            this.qqf = this.gsm();
        }
        return this.qqf;
    }

    public final String gsl() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public void aac(SFMeshItem sFMeshItem) {
        assert (this.qqe != null);
        int n = -1;
        int n2 = this.qqe.length;
        for (int i = 0; i < n2; ++i) {
            if (!this.qqe[i].equals(sFMeshItem)) continue;
            n = i;
        }
        if (n < 0) {
            return;
        }
        SFMeshItem[] sFMeshItemArray = new SFMeshItem[this.qqe.length - 1];
        n2 = 0;
        int n3 = this.qqe.length;
        for (int i = 0; i < n3; ++i) {
            if (i == n) continue;
            sFMeshItemArray[n2] = this.qqe[i];
            ++n2;
        }
        this.qqe = sFMeshItemArray;
    }

    public void aab(cov cov2) {
        assert (this.qqe != null);
        if (cov2 == null) {
            return;
        }
        if (this.qqe != null) {
            int n = this.qqe.length;
            for (int i = 0; i < n; ++i) {
                if (this.qqe[i] instanceof cox) {
                    ((cox)this.qqe[i]).aab(cov2);
                    continue;
                }
                if (!(this.qqe[i] instanceof cqb)) continue;
                ((cqb)this.qqe[i]).aaf(cov2);
            }
        }
    }

    public String toString() {
        return "SFPaperdollItem: Resource='" + SFGamelogicInfo.sby().dww(this.ResourceType) + "'";
    }

    protected void aaa(cpo cpo2) {
        cpo2.aai(this.ResourceType);
        if (this.qqe != null) {
            SFMeshItem[] sFMeshItemArray = new SFMeshItem[this.qqe.length];
            int n = this.qqe.length;
            for (int i = 0; i < n; ++i) {
                sFMeshItemArray[i] = this.qqe[i].grn();
            }
            cpo2.aaa(sFMeshItemArray);
        }
    }

    protected cpp gsm() {
        return new cpp(this.ResourceType);
    }
}

