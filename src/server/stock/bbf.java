// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bbf
extends esw {
    private List buI = null;
    private List buJ = null;
    private static final SFVector3 buK = new SFVector3(0.0f, 0.0f, -1.0f);

    @Override
    public void initialize() {
        super.initialize();
        this.HP();
    }

    public dqc a(SFVector3 sFVector3, jei jei2, SFVector3 sFVector32, SFGUID sFGUID) {
        dqc dqc2;
        if (sFGUID == null) {
            return null;
        }
        bdf bdf2 = (bdf)this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (bdf2 == null) {
            return null;
        }
        Map map2 = ezk.iG(bdf2.getFileName());
        if (map2 == null) {
            return null;
        }
        String string = this.a(sFVector3, jei2, sFVector32);
        if (string == null) {
            // empty if block
        }
        if ((dqc2 = (dqc)map2.get(string)) == null) {
            return null;
        }
        return dqc2;
    }

    private String a(SFVector3 sFVector3, jei jei2, SFVector3 sFVector32) {
        SFVector3 sFVector33 = jei2.cx(buK);
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector32);
        sFVector34.y = 0.0f;
        sFVector34.normalize();
        float f2 = SFVector3.dot(sFVector33, sFVector34);
        if (f2 >= 0.0f) {
            int n2 = (int)(Math.random() * (double)this.buI.size());
            if (n2 >= this.buI.size()) {
                n2 = this.buI.size() - 1;
            }
            return (String)this.buI.get(n2);
        }
        int n3 = (int)(Math.random() * (double)this.buJ.size());
        if (n3 >= this.buJ.size()) {
            n3 = this.buJ.size() - 1;
        }
        return (String)this.buJ.get(n3);
    }

    private void HP() {
        int n2;
        this.buI = kvs.cgy();
        this.buJ = kvs.cgy();
        String[] stringArray = new String[]{"AttachPoint_Target Front 01", "AttachPoint_Target Front 02", "AttachPoint_Target Front 03", "AttachPoint_Target Front 04", "AttachPoint_Target Front 05", "AttachPoint_Target Front 06", "AttachPoint_Target Front 07", "AttachPoint_Target Front 08", "AttachPoint_Target Front 09", "AttachPoint_Target Front 10"};
        String[] stringArray2 = new String[]{"AttachPoint_Target Back 01", "AttachPoint_Target Back 02", "AttachPoint_Target Back 03", "AttachPoint_Target Back 04", "AttachPoint_Target Back 05", "AttachPoint_Target Back 06", "AttachPoint_Target Back 07", "AttachPoint_Target Back 08", "AttachPoint_Target Back 09", "AttachPoint_Target Back 10"};
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            this.buI.add(stringArray[n2]);
        }
        for (n2 = 0; n2 < stringArray2.length; ++n2) {
            this.buJ.add(stringArray2[n2]);
        }
    }
}

