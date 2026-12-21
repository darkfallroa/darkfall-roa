// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class bia
extends ckm {
    private String ctv = "audio/cannons/emote_test.xml";
    private SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    private float ctw = 10.0f;
    private float MaxRadius = 100.0f;
    private int ctx = 360;
    private int cty = 360;
    private jei ctz = new jei(0.0f, 0.0f, 0.0f, 1.0f);
    private long ConeOutsideVolume = 0L;
    private int ctA = 0;

    public bia() {
        this.dHF = SFLevelObject$Types.SOUND_EMITTER;
    }

    public int MU() {
        return this.ctx;
    }

    public Node a(Document document, cuj cuj2) {
        bia bia2 = this;
        Element element = document.createElement("SFLevelObjectSoundEmitter");
        Element element2 = cuj2.a(document, bia2.MY(), "SoundFile");
        element.appendChild(element2);
        element2 = cuj2.a(document, bia2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = cuj2.a(document, bia2.MZ(), "MinRadius");
        element.appendChild(element2);
        element2 = cuj2.a(document, bia2.getMaxRadius(), "MaxRadius");
        element.appendChild(element2);
        element2 = cuj2.a(document, bia2.MX(), "ConeAxis");
        element.appendChild(element2);
        element2 = cuj2.c(document, bia2.MU(), "ConeInnerAngle");
        element.appendChild(element2);
        element2 = cuj2.c(document, bia2.MW(), "ConeOuterAngle");
        element.appendChild(element2);
        element2 = cuj2.a(document, bia2.getConeOutsideVolume(), "ConeOutsideVolume");
        element.appendChild(element2);
        element2 = cuj2.c(document, bia2.getRollOffType(), "RollOffType");
        element.appendChild(element2);
        return element;
    }

    public void E(Node node) {
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("SoundFile")) {
                this.ctv = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                this.Position = jqv.dS(node2);
                continue;
            }
            if (node2.getNodeName().equals("MinRadius")) {
                this.ctw = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("MaxRadius")) {
                this.MaxRadius = jqv.dL(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeAxis")) {
                this.ctz = jqv.ea(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeInnerAngle")) {
                this.ctx = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeOuterAngle")) {
                this.cty = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeOutsideVolume")) {
                this.ConeOutsideVolume = jqv.dP(node2);
                continue;
            }
            if (!node2.getNodeName().equals("RollOffType")) continue;
            this.ctA = jqv.dO(node2);
        }
    }

    public SFVector3 MV() {
        return this.ctz.cx(new SFVector3(0.0f, 1.0f, 0.0f));
    }

    public void hL(int n2) {
        this.ctx = n2;
    }

    public int MW() {
        return this.cty;
    }

    public void hM(int n2) {
        this.cty = n2;
    }

    public jei MX() {
        return this.ctz;
    }

    public void n(jei jei2) {
        this.ctz = jei2;
    }

    public String MY() {
        return this.ctv;
    }

    public void dO(String string) {
        this.ctv = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public float MZ() {
        return this.ctw;
    }

    public void co(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        this.ctw = f2;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f2) {
        this.MaxRadius = f2;
    }

    public long getConeOutsideVolume() {
        return this.ConeOutsideVolume;
    }

    public void setConeOutsideVolume(long l2) {
        this.ConeOutsideVolume = l2;
    }

    public int getRollOffType() {
        return this.ctA;
    }

    public void setRollOffType(int n2) {
        this.ctA = n2;
    }
}

