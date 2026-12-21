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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;

final class oqd
extends JLabel {
    oxh bygl;
    private String bygm = "no name";
    final String bygn;
    private BufferedImage bygo = null;
    private Rectangle bygp = null;
    List bygq = ner.rzj();
    private boolean bygr = false;
    private boolean bygs = false;
    private boolean bygt = false;
    private boolean bygu = false;
    SFMinimapMarker bygv = null;
    SFMinimapMarker bygw = null;
    public static final int bygx = 1;
    public static final int bygy = 1;
    public static final int bygz = 768;
    public static final int byha = 768;
    public static final int byhb = 256;
    public static final int byhc = 256;

    public oqd(String string, oxh oxh2, Rectangle rectangle, lqo lqo2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        assert (rectangle != null);
        this.bygr = bl;
        this.bygs = bl2;
        this.bygt = bl3;
        this.bygu = bl4;
        this.bygl = oxh2;
        this.bygn = string;
        if (lqo2 == null) {
            assert (false);
            lqo2 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/minimap_default.jpg");
        } else if (!lqo2.exists()) {
            lqo2 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/minimap_default.jpg");
        }
        try {
            this.bygo = ImageIO.read(lqo2);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        this.bygp = rectangle;
        oqg oqg2 = new oqg(this, this);
        this.addMouseMotionListener(oqg2);
        this.addMouseListener(new oqf(this));
    }

    @Override
    public void paintComponent(Graphics graphics) {
        Graphics2D graphics2D = (Graphics2D)graphics;
        graphics2D.setColor(Color.WHITE);
        graphics2D.fillRect(0, 0, this.getWidth(), this.getHeight());
        graphics.drawImage(this.bygo, 0, 0, 768, 768, this);
        Font font = graphics.getFont();
        graphics.setFont(font.deriveFont(20.0f));
        Color color = graphics.getColor();
        graphics.setColor(Color.white);
        graphics.drawString(this.bygm, 60, 30);
        if (this.bygq != null && !this.bygq.isEmpty()) {
            for (SFMinimapMarker sFMinimapMarker : this.bygq) {
                int n;
                int n2;
                Point point;
                boolean bl = false;
                switch (sFMinimapMarker.tpt()) {
                    case VENDOR: {
                        if (!this.bygr) break;
                        bl = true;
                        break;
                    }
                    case QUEST_ITEMS: {
                        if (!this.bygs) break;
                        bl = true;
                        break;
                    }
                    case SPAWN_POINT: {
                        if (!this.bygt) break;
                        graphics.setColor(Color.lightGray);
                        point = sFMinimapMarker.tpu();
                        graphics2D.setComposite(AlphaComposite.getInstance(3, 0.7f));
                        n2 = (int)sFMinimapMarker.getRadius();
                        n = (int)sFMinimapMarker.getRadius();
                        graphics.fillOval(point.x - n2, point.y - n, (int)sFMinimapMarker.getRadius() * 2, (int)sFMinimapMarker.getRadius() * 2);
                        graphics2D.setComposite(AlphaComposite.Src);
                        graphics.setColor(Color.black);
                        graphics.drawOval(point.x - n2, point.y - n, (int)sFMinimapMarker.getRadius() * 2, (int)sFMinimapMarker.getRadius() * 2);
                        bl = true;
                        break;
                    }
                    case PORTALS: {
                        if (!this.bygu) break;
                        graphics.setColor(Color.lightGray);
                        point = sFMinimapMarker.tpu();
                        graphics2D.setComposite(AlphaComposite.getInstance(3, 0.7f));
                        n2 = (int)sFMinimapMarker.getRadius();
                        n = (int)sFMinimapMarker.getRadius();
                        graphics.fillOval(point.x - n2, point.y - n, (int)sFMinimapMarker.getRadius() * 2, (int)sFMinimapMarker.getRadius() * 2);
                        graphics2D.setComposite(AlphaComposite.Src);
                        graphics.setColor(Color.black);
                        graphics.drawOval(point.x - n2, point.y - n, (int)sFMinimapMarker.getRadius() * 2, (int)sFMinimapMarker.getRadius() * 2);
                        bl = true;
                        break;
                    }
                    case CITY: {
                        nhv.aav(0, this.getClass().getSimpleName(), "paintComponent() : Found CITY!");
                        break;
                    }
                    case BINDSTONE: {
                        nhv.aav(0, this.getClass().getSimpleName(), "paintComponent() : Found Bindstone!");
                        break;
                    }
                    case GUARDTOWERS: {
                        nhv.aav(0, this.getClass().getSimpleName(), "paintComponent() : Found GuardTower!");
                    }
                }
                if (!bl) continue;
                if (this.bygv != null && this.bygv == sFMinimapMarker) {
                    graphics.setColor(sFMinimapMarker.tpy());
                    point = sFMinimapMarker.tpu();
                    n2 = (int)((double)sFMinimapMarker.tpv().width / 2.0);
                    n = (int)((double)sFMinimapMarker.tpv().height / 2.0);
                    graphics.fillOval(point.x - n2, point.y - n, sFMinimapMarker.tpv().width, sFMinimapMarker.tpv().height);
                    graphics.setColor(Color.black);
                    graphics.drawString(sFMinimapMarker.abn(), sFMinimapMarker.tpu().x + 2, sFMinimapMarker.tpu().y + 2);
                    graphics.setColor(Color.white);
                    graphics.drawString(sFMinimapMarker.abn(), sFMinimapMarker.tpu().x, sFMinimapMarker.tpu().y);
                    continue;
                }
                graphics.setColor(sFMinimapMarker.tps());
                point = sFMinimapMarker.tpu();
                n2 = (int)((double)sFMinimapMarker.tpx().width / 2.0);
                n = (int)((double)sFMinimapMarker.tpx().height / 2.0);
                graphics.fillOval(point.x - n2, point.y - n, sFMinimapMarker.tpx().width, sFMinimapMarker.tpx().height);
            }
        }
        graphics.setColor(color);
    }

    public List tpo() {
        return this.bygq;
    }

    public void agj(List list) {
        this.bygq = list;
    }

    public String tpp() {
        return this.bygm;
    }

    public void bwj(String string) {
        this.bygm = string;
    }

    public Rectangle tpq() {
        return this.bygp;
    }

    SFVector3 akj(int n, int n2) {
        float f = 768.0f;
        float f2 = SFDarkfallConfig.bpkg.getZ();
        float f3 = (float)n * SFDarkfallConfig.bpkg.getX() / 768.0f;
        float f4 = (f - (float)n2) * f2 / f;
        float f5 = 0.0f;
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(this.bygn);
        SFVector3 sFVector32 = new SFVector3(f3, 0.0f, f4);
        sFVector3.add(sFVector32);
        return sFVector3;
    }
}

