import javax.imageio.ImageIO;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.Point2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

/** Creates the original Eternal Winter icon using only the JDK. */
public final class CreateIcon {
    private static final int SIZE = 1024;
    private static final double CENTER_X = 512;
    private static final double CENTER_Y = 500;
    private static final double RADIUS = 338;

    private CreateIcon() {
    }

    public static void main(String[] args) throws Exception {
        System.setProperty("java.awt.headless", "true");
        BufferedImage icon = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D background = icon.createGraphics();
        configure(background);
        Shape frame = new RoundRectangle2D.Double(10, 10, 1004, 1004, 360, 360);
        background.setComposite(AlphaComposite.Src);
        background.setPaint(new GradientPaint(0, 0, new Color(20, 111, 166), 0, SIZE, new Color(5, 24, 58)));
        background.fill(frame);
        background.setComposite(AlphaComposite.SrcOver);
        background.setClip(frame);
        background.setPaint(new RadialGradientPaint(
                new Point2D.Float(390, 280), 620,
                new float[]{0.0f, 1.0f},
                new Color[]{new Color(78, 198, 242, 125), new Color(20, 90, 150, 0)}
        ));
        background.fillRect(0, 0, SIZE, SIZE);

        Random random = new Random(21);
        for (int index = 0; index < 110; index++) {
            int x = 65 + random.nextInt(SIZE - 130);
            int y = 65 + random.nextInt(SIZE - 130);
            int radius = new int[]{2, 3, 4, 6}[random.nextInt(4)];
            background.setColor(new Color(180, 234, 255, 65));
            background.fillOval(x - radius, y - radius, radius * 2, radius * 2);
        }
        background.setColor(new Color(106, 212, 255, 210));
        background.setStroke(new BasicStroke(12));
        background.draw(new RoundRectangle2D.Double(22, 22, 980, 980, 336, 336));
        background.setColor(new Color(192, 240, 255, 65));
        background.setStroke(new BasicStroke(4));
        background.draw(new RoundRectangle2D.Double(43, 43, 938, 938, 300, 300));
        background.dispose();

        Graphics2D shadow = icon.createGraphics();
        configure(shadow);
        shadow.setClip(frame);
        shadow.translate(12, 18);
        drawFlake(shadow, new Color(0, 18, 46, 200), 64, 56);
        shadow.dispose();

        Graphics2D flake = icon.createGraphics();
        configure(flake);
        flake.setClip(frame);
        drawFlake(flake, new Color(229, 250, 255), 42, 34);
        Polygon center = new Polygon();
        for (int arm = 0; arm < 6; arm++) {
            Point2D.Double point = point(-Math.PI / 2 + arm * Math.PI / 3, 76);
            center.addPoint((int) point.x, (int) point.y);
        }
        flake.setColor(new Color(27, 121, 178));
        flake.fillPolygon(center);
        flake.setColor(new Color(229, 250, 255));
        flake.setStroke(new BasicStroke(22, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        flake.drawPolygon(center);
        flake.fillOval(491, 479, 42, 42);
        flake.dispose();

        BufferedImage output = new BufferedImage(512, 512, BufferedImage.TYPE_INT_ARGB);
        Graphics2D resized = output.createGraphics();
        configure(resized);
        resized.drawImage(icon, 0, 0, 512, 512, null);
        resized.dispose();
        Path path = Path.of("src/main/resources/assets/eternalwinter/icon.png");
        Files.createDirectories(path.getParent());
        ImageIO.write(output, "png", path.toFile());
        System.out.println("Created " + path.toAbsolutePath() + " (" + Files.size(path) + " bytes)");
    }

    private static void configure(Graphics2D graphics) {
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
    }

    private static void drawFlake(Graphics2D graphics, Color color, int armWidth, int branchWidth) {
        graphics.setColor(color);
        graphics.setStroke(new BasicStroke(armWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int arm = 0; arm < 6; arm++) {
            double angle = -Math.PI / 2 + arm * Math.PI / 3;
            Point2D.Double start = point(angle, 28);
            Point2D.Double end = point(angle, RADIUS);
            graphics.drawLine((int) start.x, (int) start.y, (int) end.x, (int) end.y);
            graphics.setStroke(new BasicStroke(branchWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            for (double[] branch : new double[][]{{0.58, 92}, {0.80, 72}}) {
                Point2D.Double joint = point(angle, RADIUS * branch[0]);
                for (int side : new int[]{-1, 1}) {
                    double branchAngle = angle + side * Math.PI / 3;
                    double endX = joint.x + Math.cos(branchAngle) * branch[1];
                    double endY = joint.y + Math.sin(branchAngle) * branch[1];
                    graphics.drawLine((int) joint.x, (int) joint.y, (int) endX, (int) endY);
                }
            }
            graphics.setStroke(new BasicStroke(armWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            graphics.fillOval((int) end.x - 20, (int) end.y - 20, 40, 40);
        }
    }

    private static Point2D.Double point(double angle, double distance) {
        return new Point2D.Double(CENTER_X + Math.cos(angle) * distance, CENTER_Y + Math.sin(angle) * distance);
    }
}
