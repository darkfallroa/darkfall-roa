// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.environment.SFEnvironment$AllowedEffects;
import spenefett.util.SFDarkfallConfig;

public class lvv {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();

    public void aaa(String string, List list, SFEnvironment$AllowedEffects sFEnvironment$AllowedEffects) {
        assert (list != null);
        assert (string != null);
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/environment/" + string);
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "EnvironmentConfig", this.abms);
        element.setAttribute("AllowedEffect", Integer.toString(sFEnvironment$AllowedEffects.ordinal()));
        document.appendChild(element);
        for (brg brg2 : list) {
            Element element2 = document.createElement("EnvironmentOS");
            element2.setAttribute("File", brg2.Filename);
            element2.setAttribute("StartTime", Integer.toString(brg2.mlf));
            element2.setAttribute("InterpolationTime", Integer.toString(brg2.mlg));
            element.appendChild(element2);
        }
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        Object object = null;
        object = lqo2.getAbsolutePath();
        lqo2 = new lqo((String)object);
        lrr.aaa(document, lqo2);
    }
}

