// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;

public class hjj {
    private dux ResourceTree = hsj.bvJ();

    public void lM(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(SFMovementSpeedInfo.class, "ResourceType");
        Annotations.configureAliases(xStream, SFMovementSpeedInfo.class);
        String string2 = null;
        try {
            string2 = kqo.qF(string);
        }
        catch (Exception exception) {
            throw new haf("Parsing of file '" + string + "' failed.", exception);
        }
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (SFMovementSpeedInfo sFMovementSpeedInfo : list) {
            sFMovementSpeedInfo.ResourceType = this.ResourceTree.getType(sFMovementSpeedInfo.ResourceName);
            if (sFMovementSpeedInfo.ResourceType <= 0) {
                throw new fwd("ResourceName '" + sFMovementSpeedInfo.ResourceName + "' is invalid.");
            }
            sFMovementSpeedInfo.ResourceName = null;
            if (lji.KT(sFMovementSpeedInfo.ResourceType)) {
                throw new fwd("MovementSpeedInfo for resource '" + sFMovementSpeedInfo.getResourceName() + "' already exists.");
            }
            lji.c(sFMovementSpeedInfo);
        }
    }
}

