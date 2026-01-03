import javax.swing.*; 
import java.awt.*;
 import java.util.Random;
 import java.util.Timer;
 import java.util.TimerTask;
 public class SimpleLoveWindows { public static void main(String[] args) { 
Timer timer = new Timer(); 
Random random = new Random(); 
Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize(); // 每隔10毫秒创建一个窗口，共创建200个 
for (int i = 0; i < 200; i++) 
{ final int x = random.nextInt(screenSize.width - 220); 
final int y = random.nextInt(screenSize.height - 100); 
timer.schedule(new TimerTask() { 
@Override 
public void run() { 
SwingUtilities.invokeLater(() -> createWindow(x, y));
 } 
}, i * 40); // 延迟创建，避免同时出现
 }
 }
 private static void createWindow(int x, int y) {
 JFrame window = new JFrame("元旦快乐"); 
window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
 window.setSize(220, 100);
 window.setLocation(x, y); 
JLabel label = new JLabel("我想你了！", SwingConstants.CENTER);
 label.setFont(new Font("楷体", Font.PLAIN, 18));
 label.setOpaque(true);
 label.setBackground(Color.PINK); 
window.add(label); 
window.setVisible(true);
 }

 } 