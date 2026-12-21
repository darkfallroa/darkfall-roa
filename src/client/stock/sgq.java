// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

public class sgq {
    String cqqw = "";
    int cqqv;
    private final njj cvly;
    final nfo cvlz = new nfo();
    private final ndf cvma = new sgr(this);

    public sgq(njj njj2) {
        this.cvly = njj2;
        this.cvly.btpz.aab(true, rsj.class, this.cvma);
    }

    public void dispose() {
        this.cvly.btpz.aab(false, rsj.class, this.cvma);
    }

    public boolean yms() {
        return this.cqqw.length() > 0;
    }

    public nfo ymt() {
        return this.cvlz;
    }

    public boolean ymu() {
        String string = this.cqqw;
        if (!string.startsWith("https://") && !string.startsWith("http://")) {
            return false;
        }
        try {
            new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", string).start();
            return true;
        }
        catch (IOException iOException) {
            nhv.aav(5, "SFManagerForSurvey", "Could not open the survey in the web browser: " + String.valueOf(iOException));
            return false;
        }
    }
}

