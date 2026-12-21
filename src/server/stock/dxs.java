// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.filechooser.FileView;

class dxs
extends FileView {
    private Map eJT = kvs.cgz();
    final /* synthetic */ krn aOg;

    dxs(krn krn2) {
        this.aOg = krn2;
    }

    public void axD() {
        krn.cfu().clear();
        this.aOg.kIR.clear();
        this.eJT.clear();
        this.aOg.updateUI();
        krn.e(this.aOg);
    }

    @Override
    public Icon getIcon(File file) {
        String string = this.aOg.cfs().getAbsolutePath();
        if (!file.getParent().equals(string)) {
            return null;
        }
        ImageIcon imageIcon = (ImageIcon)krn.cfu().get(file.getName());
        if (imageIcon == null) {
            boolean bl2;
            String string2 = hip.igT + "worldbuilder/thumbnails/";
            String string3 = file.getName();
            string3 = string3.replace(".xlk", ".jpg");
            string3 = string3.replace(".xml", ".jpg");
            string3 = string2 + string3;
            File file2 = new File(string3);
            boolean bl3 = false;
            if (file.isDirectory()) {
                string3 = hip.igT + "worldbuilder/icons/open.gif";
            } else if (!file2.exists()) {
                string3 = hip.igT + "worldbuilder/icons/silk/brick.gif";
            }
            String string4 = file.getName();
            int n2 = string4.lastIndexOf(".");
            if (n2 != -1) {
                string4 = string4.substring(0, n2);
            }
            imageIcon = new ImageIcon(string3, "desc");
            krn.cfu().put(file.getName(), imageIcon);
            Image image = imageIcon.getImage();
            Graphics2D graphics2D = (Graphics2D)this.aOg.getGraphics();
            FontRenderContext fontRenderContext = graphics2D.getFontRenderContext();
            Rectangle2D rectangle2D = krn.cfv().getStringBounds(string4, fontRenderContext);
            if (!bl3) {
                Image image2 = image;
                image = image2.getScaledInstance(krn.d(this.aOg), krn.d(this.aOg), 2);
                image2.flush();
            }
            int n3 = Math.max((int)rectangle2D.getWidth(), krn.d(this.aOg));
            n3 = krn.d(this.aOg);
            int n4 = krn.d(this.aOg) + (int)rectangle2D.getHeight();
            if (bl3) {
                n4 = (int)rectangle2D.getHeight();
            }
            BufferedImage bufferedImage = new BufferedImage(n3, n4, 6);
            graphics2D = (Graphics2D)bufferedImage.getGraphics();
            if (!bl3) {
                // empty if block
            }
            if (!(bl2 = graphics2D.drawImage(image, 0, 0, new emr(this)))) {
                this.eJT.put(image, bufferedImage);
            }
            imageIcon.setImage(bufferedImage);
            graphics2D.setColor(Color.black);
            graphics2D.setFont(krn.cfv());
            int n5 = 0;
            if (bl3) {
                n5 = 17;
            }
            graphics2D.drawString(string4, n5, n4 - 2);
        }
        return imageIcon;
    }

    @Override
    public String getDescription(File file) {
        return "";
    }

    @Override
    public String getName(File file) {
        String string = this.aOg.cfs().getAbsolutePath();
        if (!file.getParent().equals(string)) {
            return null;
        }
        String string2 = file.getName();
        if (string2.length() > 1) {
            string2 = string2.substring(0, 2);
        }
        return string2;
    }

    static /* synthetic */ Map a(dxs dxs2) {
        return dxs2.eJT;
    }
}

