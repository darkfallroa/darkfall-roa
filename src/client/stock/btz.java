// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class btz
extends bte {
    @Override
    public void initialize() {
        int n;
        float f;
        int n2;
        boolean bl;
        float f2;
        float f3;
        float f4;
        int n3;
        super.initialize();
        String string = (String)this.naq.get("numobjs");
        String string2 = (String)this.naq.get("updaterate");
        String string3 = (String)this.naq.get("speed");
        String string4 = (String)this.naq.get("distance");
        String string5 = (String)this.naq.get("attachedsensors");
        String string6 = (String)this.naq.get("numdisctests");
        String string7 = (String)this.naq.get("sensorradius");
        String string8 = (String)this.naq.get("numactivetimers");
        if (string == null || string2 == null || string3 == null || string4 == null || string5 == null || string6 == null || string7 == null || string8 == null) {
            this.akq("Required params: numobjs=1 updaterate=0.1 speed=2.0 distance=20 attachedsensors=false numdisctests=0 sensorradius=200.0 numactivetimers=100");
            return;
        }
        try {
            n3 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("numobjs is not a valid int: " + string);
            return;
        }
        try {
            f4 = Float.parseFloat(string2);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("updaterate is not a valid float: " + string2);
            return;
        }
        try {
            f3 = Float.parseFloat(string3);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("speed is not a valid float: " + string3);
            return;
        }
        try {
            f2 = Float.parseFloat(string4);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("distance is not a valid float: " + string4);
            return;
        }
        if ((double)f2 < 1.0) {
            f2 = 1.0f;
        }
        try {
            bl = Boolean.parseBoolean(string5);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("attachedsensors is not a valid int: " + string5);
            return;
        }
        try {
            n2 = Integer.parseInt(string6);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("numdisctests is not a valid int: " + string6);
            return;
        }
        try {
            f = Float.parseFloat(string7);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("sensorradius is not a valid float: " + string7);
            return;
        }
        try {
            n = Integer.parseInt(string8);
        }
        catch (NumberFormatException numberFormatException) {
            this.akq("numactivetimers is not a valid int: " + string8);
            return;
        }
        SFGUID sFGUID = new SFGUID(65534, net.bpcn.getObjectSpaceGUID(), net.bpcn.getObjectGUID());
        gxk gxk2 = (gxk)this.MessageDelegator.aap(11089, this.getGUID(), sFGUID);
        gxk2.rjq = 510;
        gxk2.sok = f4;
        gxk2.Speed = f3;
        gxk2.akbj = n3;
        gxk2.avy = f2;
        gxk2.akbk = bl;
        gxk2.akbl = n2;
        gxk2.svb = f;
        gxk2.akbm = n;
        this.MessageDelegator.abd(gxk2);
        this.ezk();
    }
}

