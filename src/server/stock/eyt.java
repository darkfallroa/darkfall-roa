// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JLabel;
import spenefett.util.SFVector3;

final class eyt
extends JLabel {
    private bwc fIy;
    private String fIz = "no name";
    final String aCn;
    private BufferedImage fIA = null;
    private Rectangle fIB = null;
    private List fIC = kvs.cgy();
    private boolean fID = false;
    private boolean fIE = false;
    private boolean fIF = false;
    private boolean fIG = false;
    private cq fIH = null;
    private cq fII = null;
    public static final int fIJ = 1;
    public static final int fIK = 1;
    public static final int fIL = 768;
    public static final int fIM = 768;
    public static final int fIN = 256;
    public static final int fIO = 256;

    public eyt(String string, bwc bwc2, Rectangle rectangle, jtz jtz2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        assert (rectangle != null);
        this.fID = bl2;
        this.fIE = bl3;
        this.fIF = bl4;
        this.fIG = bl5;
        this.fIy = bwc2;
        this.aCn = string;
        if (jtz2 == null) {
            assert (false);
            jtz2 = new jtz(hip.igT + "worldbuilder/" + "minimap_default.jpg");
        } else if (!jtz2.exists()) {
            jtz2 = new jtz(hip.igT + "worldbuilder/" + "minimap_default.jpg");
        }
        try {
            this.fIA = ImageIO.read(jtz2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.fIB = rectangle;
        emi emi2 = new emi(this, this);
        this.addMouseMotionListener(emi2);
        this.addMouseListener(new euf(this, null));
    }

    @Override
    public void paintComponent(Graphics graphics) {
        Graphics2D graphics2D = (Graphics2D)graphics;
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(0, 0, this.getWidth(), this.getHeight());
        graphics.drawImage(this.fIA, 0, 0, 768, 768, this);
        Font font = graphics.getFont();
        graphics.setFont(font.deriveFont(20.0f));
        Color color = graphics.getColor();
        graphics.setColor(Color.white);
        graphics.drawString(this.fIz, 60, 30);
        if (this.fIC != null && !this.fIC.isEmpty()) {
            for (cq cq2 : this.fIC) {
                int n2;
                int n3;
                Point point;
                boolean bl2 = false;
                switch (cq2.bg()) {
                    case VENDOR: {
                        if (!this.fID) break;
                        bl2 = true;
                        break;
                    }
                    case QUEST_ITEMS: {
                        if (!this.fIE) break;
                        bl2 = true;
                        break;
                    }
                    case SPAWN_POINT: {
                        if (!this.fIF) break;
                        graphics.setColor(Color.lightGray);
                        point = cq2.bh();
                        graphics2D.setComposite(AlphaComposite.getInstance(3, 0.7f));
                        n3 = (int)cq2.getRadius();
                        n2 = (int)cq2.getRadius();
                        graphics.fillOval(point.x - n3, point.y - n2, (int)cq2.getRadius() * 2, (int)cq2.getRadius() * 2);
                        graphics2D.setComposite(AlphaComposite.Src);
                        graphics.setColor(Color.black);
                        graphics.drawOval(point.x - n3, point.y - n2, (int)cq2.getRadius() * 2, (int)cq2.getRadius() * 2);
                        bl2 = true;
                        break;
                    }
                    case PORTALS: {
                        if (!this.fIG) break;
                        graphics.setColor(Color.lightGray);
                        point = cq2.bh();
                        graphics2D.setComposite(AlphaComposite.getInstance(3, 0.7f));
                        n3 = (int)cq2.getRadius();
                        n2 = (int)cq2.getRadius();
                        graphics.fillOval(point.x - n3, point.y - n2, (int)cq2.getRadius() * 2, (int)cq2.getRadius() * 2);
                        graphics2D.setComposite(AlphaComposite.Src);
                        graphics.setColor(Color.black);
                        graphics.drawOval(point.x - n3, point.y - n2, (int)cq2.getRadius() * 2, (int)cq2.getRadius() * 2);
                        bl2 = true;
                        break;
                    }
                    case CITY: {
                        dkh.c(0, this.getClass().getSimpleName(), "paintComponent() : Found CITY!");
                        break;
                    }
                    case BINDSTONE: {
                        dkh.c(0, this.getClass().getSimpleName(), "paintComponent() : Found Bindstone!");
                        break;
                    }
                    case GUARDTOWERS: {
                        dkh.c(0, this.getClass().getSimpleName(), "paintComponent() : Found GuardTower!");
                    }
                }
                if (!bl2) continue;
                if (this.fIH != null && this.fIH == cq2) {
                    graphics.setColor(cq2.bk());
                    point = cq2.bh();
                    n3 = (int)((double)cq2.bj().width / 2.0);
                    n2 = (int)((double)cq2.bj().height / 2.0);
                    graphics.fillOval(point.x - n3, point.y - n2, cq2.bj().width, cq2.bj().height);
                    graphics.setColor(Color.black);
                    graphics.drawString(cq2.getObjectName(), cq2.bh().x + 2, cq2.bh().y + 2);
                    graphics.setColor(Color.white);
                    graphics.drawString(cq2.getObjectName(), cq2.bh().x, cq2.bh().y);
                    continue;
                }
                graphics.setColor(cq2.bf());
                point = cq2.bh();
                n3 = (int)((double)cq2.getSize().width / 2.0);
                n2 = (int)((double)cq2.getSize().height / 2.0);
                graphics.fillOval(point.x - n3, point.y - n2, cq2.getSize().width, cq2.getSize().height);
            }
        }
        graphics.setColor(color);
    }

    public List aKN() {
        return this.fIC;
    }

    public void ak(List list) {
        this.fIC = list;
    }

    public String aKO() {
        return this.fIz;
    }

    public void iC(String string) {
        this.fIz = string;
    }

    public Rectangle aKP() {
        return this.fIB;
    }

    private SFVector3 aQ(int n2, int n3) {
        float f2 = 768.0f;
        float f3 = hip.idN.getZ();
        float f4 = (float)n2 * hip.idN.getX() / 768.0f;
        float f5 = (f2 - (float)n3) * f3 / f2;
        float f6 = 0.0f;
        SFVector3 sFVector3 = hip.lI(this.aCn);
        SFVector3 sFVector32 = new SFVector3(f4, 0.0f, f5);
        sFVector3.add(sFVector32);
        return sFVector3;
    }

    static /* synthetic */ List b(eyt eyt2) {
        return eyt2.fIC;
    }

    static /* synthetic */ cq a(eyt eyt2, cq cq2) {
        eyt2.fIH = cq2;
        return eyt2.fIH;
    }

    static /* synthetic */ cq b(eyt eyt2, cq cq2) {
        eyt2.fII = cq2;
        return eyt2.fII;
    }

    static /* synthetic */ cq c(eyt eyt2) {
        return eyt2.fII;
    }

    static /* synthetic */ bwc d(eyt eyt2) {
        return eyt2.fIy;
    }

    static /* synthetic */ SFVector3 a(eyt eyt2, int n2, int n3) {
        return eyt2.aQ(n2, n3);
    }
}

