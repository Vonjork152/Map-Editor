import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Point; 

class View extends JPanel
{

	JButton save_button;
	JButton load_button;

	BufferedImage[] item_images;
	Model model;

	int horizontalScroll;
	int verticalScroll;

	int time;

	View(Model m)
	{
		this.model = m;

		//intialize a default value for horizontal and vertical scroll
		this.horizontalScroll = 100;
		this.verticalScroll = 100; 

		this.time = 0; 

		// Make load and save buttons
		this.save_button = new JButton("Save");
		this.add(save_button);

		this.load_button = new JButton("Load"); 
		this.add(load_button); 

		this.save_button.setFocusable(false);
  		this.load_button.setFocusable(false);

		// Load the images
		this.item_images = new BufferedImage[Main.MapItemTypes.length];
		for (int i = 0; i < Main.MapItemTypes.length; i++) {
			BufferedImage image = null;

			//if image fails to load, throw an error
			try
			{
				image = ImageIO.read(new File("images/" + Main.MapItemTypes[i] + ".png"));
			} catch(Exception e) {
				e.printStackTrace(System.err);
				System.exit(1);
			}
			this.item_images[i] = image;
		}


	}

	public void paintComponent(Graphics g)
	{
		// Clear the background
		g.setColor(new Color(64, 255, 128));
		g.fillRect(0, 0, this.getWidth(), this.getHeight());


		//Draw purple square in top right corner
		g.setColor(new Color(198, 21, 230));
		g.fillRect(0, 0, 200, 200);

		//Draw the currently selected image in the top-left corner
		BufferedImage image = this.item_images[model.current_item];
		g.drawImage(image, 30, 0, null); 

		// Draw all the item images
		for (int i = 0; i < model.items.size(); i++) {

			MapItem item = model.items.get(i);
			image = this.item_images[item.type];
			int w = image.getWidth();
			int h = image.getHeight();

			//used to add animations for certain objects on the map
			Point p = item.getPos(this.time);

			//detect if a mushroom is being placed
			if(item.type != 2) {

			//if its not a mushroom then just draw the image w/ the bottom center at(p.x, p.y)
			g.drawImage(image, (p.x - this.horizontalScroll) - w / 2, (p.y - this.verticalScroll) - h, null);
			}
			else {

			//if it is a mushroom, then draw the top and bottom half of the image seprately (used for mushroom animations)

			// Destination coordinates for the bottom (unchanged)
        	int dstx1Bottom = (int) (item.x - this.horizontalScroll) - 45, dsty1Bottom = (int) (item.y - this.verticalScroll) - 75;
        	int dstx2Bottom = ((item.x - this.horizontalScroll) + 45), dsty2Bottom = (int) ((item.y - this.verticalScroll));

        	// Source coordinates for the bottom
        	int srcx1Bottom = 0, srcy1Bottom = (int) (h * 0.55);
        	int srcx2Bottom = w, srcy2Bottom = h;

        	// Draw the bottom part of the mushroom (unchanged)
        	g.drawImage(image, dstx1Bottom, dsty1Bottom, dstx2Bottom, dsty2Bottom, srcx1Bottom, srcy1Bottom, srcx2Bottom, srcy2Bottom, null);
			
			// Destination coordinates for the top 
        	int dstx1Top = ((item.x - this.horizontalScroll) - 35), dsty1Top = ((item.y - this.verticalScroll) - 160);
        	int dstx2Top = ((p.x - this.horizontalScroll) + 50), dsty2Top = ((p.y - this.verticalScroll) - 60);

        	// Source coordinates for the top
        	int srcx1Top = 0, srcy1Top = 0;
        	int srcx2Top = w, srcy2Top = (int) (h * 0.55);

			//draw the top part of the mushroom
			g.drawImage(image, dstx1Top, dsty1Top, dstx2Top, dsty2Top, srcx1Top, srcy1Top, srcx2Top, srcy2Top, null);

			}

		} 

		this.time++;
	}
	
}
