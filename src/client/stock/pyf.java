// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pyf {
    private nmk abms = new nmk(0, 1);
    private lwk bihc = new lwk();
    private lrs bhqy = new lrs();

    public void ugz() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/worldbuilder_configuration.xml");
        Document document = this.bihc.qnj();
        Element element = this.bihc.aaa(document, "SFConfiguration", this.abms);
        Element element2 = null;
        document.appendChild(element);
        nhv.aav(0, this.getClass().getName(), "Writing Worldbuilder Config file: " + String.valueOf(lqo2));
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvwr, "OneClickObjectSelect");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvws, "ShowThumbNails");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvwt, "SelectFromAll");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvwu, "OptimizeMeshForFullPreprocess");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvwv, "ShowPreProcessMessages");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvww, "SetShaderOnSelect");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvwx, "SetLastLoadedObjectSelected");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvxd, "OnlyOneInstance");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvxe, "PowerUser");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvwz, "MouseWheelSensitivity");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, (int)SFWorldbuilderGlobals.bvwy, "FrameDelay");
        element.appendChild(element2);
        element2 = this.bhqy.aaa(document, SFWorldbuilderGlobals.bvxb, "RandomRotateNatureObjects");
        element.appendChild(element2);
        nhv.aav(0, this.getClass().getName(), "The Filename is: " + String.valueOf(lqo2));
        lrr.aaa(document, lqo2);
    }
}

