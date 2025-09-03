import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferStrategy;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.Timer;
import javax.swing.WindowConstants;








public class Principal  extends JFrame implements Runnable{

	Image[] img;//vector de imagenes
	Image fondo;
	InputStream imgstream;
	BufferStrategy estrategia;
	int numeroimagen;
	Timer timer1;
	int x=50;
	int y=80;
	boolean nomueve;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	@Override
	public void run() {
		timer1=new Timer(100,(ActionListener) new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				if(nomueve==true) {
					numeroimagen ++;
					if(numeroimagen>=7)
					{
						numeroimagen=0;
					}
				}
				else {
					if(numeroimagen<=7) {
						numeroimagen=8;
					}
					numeroimagen ++;
					if(numeroimagen==15)
					{
						numeroimagen=8;
					}
				}
			}});
		timer1.start();
		
	}
	public Principal() {
		this.setSize(600,500);
		this.setVisible(true);
		this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		this.createBufferStrategy(2);
		estrategia=getBufferStrategy();
		this.setResizable(false);
		numeroimagen=1;
		nomueve=true;
		cargarimagenes();
		repaint();
	}
	public void paint(Graphics g) {
		Graphics2D g2d=(Graphics2D)estrategia.getDrawGraphics();
		g2d.drawImage(fondo,0,0,600,250,null);
		g2d.drawImage(img[numeroimagen],x,y,90,156,null);
		estrategia.show();
		repaint();
	}
public void cargarimagenes() {
	img=new Image[20];
	try {
		imgstream=Principal.class.getResourceAsStream("images/fondo.jpg");
		fondo=ImageIO.read(imgstream);
		for(int i=0; i<16;i++) {
			img[i]=ImageIO.read(imgstream);
		}
			
}
	catch (IOException ex) {
		ex.printStackTrace();}
	}

public static void main() {
	
}
}
