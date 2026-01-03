import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class HeartShapeWindows {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 创建主窗口
            JFrame frame = new JFrame("心形排列");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            
            // 创建心形面板
            HeartPanel heartPanel = new HeartPanel();
            frame.add(heartPanel);
            
            // 添加键盘监听，按ESC退出
            frame.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                        System.exit(0);
                    }
                }
            });
            
            frame.setVisible(true);
        });
    }
}

class HeartPanel extends JPanel {
    private final List<HeartLabel> labels = new ArrayList<>();
    private final int labelCount = 100; // 标签数量
    private final double scale = 15; // 心形缩放比例
    
    public HeartPanel() {
        setLayout(null); // 使用绝对定位
        setBackground(Color.BLACK);
        
        // 创建心形排列的标签
        createHeartLabels();
    }
    
    private void createHeartLabels() {
        for (int i = 0; i < labelCount; i++) {
            // 计算心形曲线上的点
            double t = i * 2 * Math.PI / labelCount;
            double x = 16 * Math.pow(Math.sin(t), 3);
            double y = 13 * Math.cos(t) - 5 * Math.cos(2*t) - 2 * Math.cos(3*t) - Math.cos(4*t);
            
            // 缩放并转换为屏幕坐标
            int screenX = (int) (x * scale) + getWidth() / 2;
            int screenY = (int) (-y * scale) + getHeight() / 2; // 注意y轴翻转
            
            // 创建标签
            HeartLabel label = new HeartLabel("❤");
            label.setBounds(screenX, screenY, 30, 30);
            label.setFont(new Font("Arial", Font.BOLD, 20));
            label.setHorizontalAlignment(SwingConstants.CENTER);
            
            // 添加标签到面板
            add(label);
            labels.add(label);
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // 绘制心形轮廓线
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.PINK);
        
        List<Point> points = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            double t = i * 2 * Math.PI / 200;
            double x = 16 * Math.pow(Math.sin(t), 3);
            double y = 13 * Math.cos(t) - 5 * Math.cos(2*t) - 2 * Math.cos(3*t) - Math.cos(4*t);
            
            int screenX = (int) (x * scale) + getWidth() / 2;
            int screenY = (int) (-y * scale) + getHeight() / 2;
            points.add(new Point(screenX, screenY));
        }
        
        // 绘制心形轮廓
        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
        
        // 添加提示文本
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("楷体", Font.BOLD, 16));
        g2d.drawString("按ESC键退出程序", 20, getHeight() - 30);
    }
}

class HeartLabel extends JLabel {
    public HeartLabel(String text) {
        super(text);
        setOpaque(false);
        setForeground(Color.RED);
    }
}