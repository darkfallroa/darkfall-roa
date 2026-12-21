// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cqv
extends awl {
    @Override
    public void initialize() {
        int n2;
        float f2;
        int n3;
        boolean bl2;
        float f3;
        float f4;
        float f5;
        int n4;
        super.initialize();
        String string = (String)this.bmO.get("numobjs");
        String string2 = (String)this.bmO.get("updaterate");
        String string3 = (String)this.bmO.get("speed");
        String string4 = (String)this.bmO.get("distance");
        String string5 = (String)this.bmO.get("attachedsensors");
        String string6 = (String)this.bmO.get("numdisctests");
        String string7 = (String)this.bmO.get("sensorradius");
        String string8 = (String)this.bmO.get("numactivetimers");
        if (string == null || string2 == null || string3 == null || string4 == null || string5 == null || string6 == null || string7 == null || string8 == null) {
            this.cU("Required params: numobjs=1 updaterate=0.1 speed=2.0 distance=20 attachedsensors=false numdisctests=0 sensorradius=200.0 numactivetimers=100");
            return;
        }
        try {
            n4 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("numobjs is not a valid int: " + string);
            return;
        }
        try {
            f5 = Float.parseFloat(string2);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("updaterate is not a valid float: " + string2);
            return;
        }
        try {
            f4 = Float.parseFloat(string3);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("speed is not a valid float: " + string3);
            return;
        }
        try {
            f3 = Float.parseFloat(string4);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("distance is not a valid float: " + string4);
            return;
        }
        if ((double)f3 < 1.0) {
            f3 = 1.0f;
        }
        try {
            bl2 = Boolean.parseBoolean(string5);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("attachedsensors is not a valid int: " + string5);
            return;
        }
        try {
            n3 = Integer.parseInt(string6);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("numdisctests is not a valid int: " + string6);
            return;
        }
        try {
            f2 = Float.parseFloat(string7);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("sensorradius is not a valid float: " + string7);
            return;
        }
        try {
            n2 = Integer.parseInt(string8);
        }
        catch (NumberFormatException numberFormatException) {
            this.cU("numactivetimers is not a valid int: " + string8);
            return;
        }
        SFGUID sFGUID = new SFGUID(65534, bvd.cXB.getObjectSpaceGUID(), bvd.cXB.getObjectGUID());
        dbv dbv2 = (dbv)this.MessageDelegator.a(11089, this.getGUID(), sFGUID);
        dbv2.FO = 510;
        dbv2.emH = f5;
        dbv2.Speed = f4;
        dbv2.emG = n4;
        dbv2.lB = f3;
        dbv2.emI = bl2;
        dbv2.emJ = n3;
        dbv2.emK = f2;
        dbv2.emL = n2;
        this.MessageDelegator.w(dbv2);
        this.FS();
    }
}

