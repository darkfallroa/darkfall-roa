// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kao
implements kyl {
    final /* synthetic */ kam axex;

    kao(kam kam2) {
        this.axex = kam2;
    }

    @Override
    public String bar(String string) {
        return string;
    }

    @Override
    public void mvt() {
        double d;
        String string = this.axex.axen.barz.mvl();
        if (string.length() == 0) {
            this.axex.axen.barz.bbx(true);
            return;
        }
        try {
            string = string.replaceAll(",", ".");
            d = this.axex.axep > 0 ? Double.parseDouble(string) : (double)Integer.parseInt(string);
        }
        catch (Exception exception) {
            this.axex.axen.barz.bbx(true);
            return;
        }
        if (d < this.axex.axet || d > this.axex.axeu) {
            this.axex.axen.barz.bbx(true);
            return;
        }
        this.axex.axes = d;
        this.axex.axen.barz.bbx(false);
    }

    @Override
    public void mvu() {
    }
}

