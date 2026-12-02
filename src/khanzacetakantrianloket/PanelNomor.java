package khanzacetakantrianloket;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JComponent;

/** Kartu kecil penampil nomor tiket terakhir yang diambil pasien. */
final class PanelNomor extends JComponent {

    private final double s;
    private String nomor = null;
    private String keterangan = "";
    private Color aksen = Tema.NAVY_TERANG;

    PanelNomor(double skala) {
        this.s = skala;
        setOpaque(false);
    }

    void tampilkan(String nomor, String keterangan, Color aksen) {
        this.nomor = nomor;
        this.keterangan = keterangan;
        this.aksen = aksen;
        repaint();
    }

    void kosongkan() {
        nomor = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g0) {
        Graphics2D g = (Graphics2D) g0.create();
        Tema.halus(g);
        double w = getWidth() - 4, h = getHeight() - 4;
        double r = 28 * s;
        if (nomor == null) {
            g.setColor(new Color(255, 255, 255, 120));
            g.fill(new RoundRectangle2D.Double(2, 2, w, h, r, r));
            g.setColor(Tema.TEKS_REDUP);
            g.setFont(Tema.font(Font.PLAIN, 30 * s));
            FontMetrics fm = g.getFontMetrics();
            String t = "Nomor antrian Anda akan tampil di sini";
            g.drawString(t, (float) (2 + (w - fm.stringWidth(t)) / 2), (float) (2 + h / 2 + fm.getAscent() / 2 - fm.getDescent()));
        } else {
            g.setColor(Color.WHITE);
            g.fill(new RoundRectangle2D.Double(2, 2, w, h, r, r));
            g.setColor(aksen);
            g.setStroke(new java.awt.BasicStroke((float) (4 * s)));
            g.draw(new RoundRectangle2D.Double(2, 2, w, h, r, r));
            g.setFont(Tema.font(Font.BOLD, 24 * s));
            FontMetrics fm = g.getFontMetrics();
            g.setColor(Tema.TEKS_REDUP);
            String a = "NOMOR ANTRIAN ANDA";
            g.drawString(a, (float) (2 + (w - fm.stringWidth(a)) / 2), (float) (2 + h * 0.21));
            g.setFont(Tema.font(Font.BOLD, 84 * s));
            fm = g.getFontMetrics();
            g.setColor(aksen.darker());
            g.drawString(nomor, (float) (2 + (w - fm.stringWidth(nomor)) / 2), (float) (2 + h * 0.69));
            g.setFont(Tema.font(Font.PLAIN, 24 * s));
            fm = g.getFontMetrics();
            g.setColor(Tema.TEKS_REDUP);
            g.drawString(keterangan, (float) (2 + (w - fm.stringWidth(keterangan)) / 2), (float) (2 + h * 0.91));
        }
        g.dispose();
    }
}
