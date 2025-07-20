import java.util.ArrayList;
import java.util.Comparator; 
import java.awt.Point; 
import java.lang.Math; 

class Model
{

	View view;

	int cursor_x;
	int cursor_y;

	public int current_item;

	//stores all mapitems placed by the user on the screen
	ArrayList<MapItem> items;

	//used to sort "items"
	ItemYComparator ItemYComp;

	Model()
	{
		this.view = null; 
		this.cursor_x = 150;
		this.cursor_y = 100;
		this.current_item = 0; 
		this.items = new ArrayList();
		this.ItemYComp = new ItemYComparator(); 
	}

	public void setView(View v) {

		this.view = v; 
	}

	public void update()
	{

	}

    public void reset()
    {
        this.items.clear();
		this.view.horizontalScroll = 100;
		this.view.verticalScroll = 100; 
    }


	public void setDestination(int x, int y)
	{
		this.cursor_x = x;
		this.cursor_y = y;
	}

	//called when the user left clicks to add an item onto the map
	public void addItem(int x, int y) {

		MapItem i = MapItem.newItem(x, y, this.current_item);

		//add to items array list
		this.items.add(i);

		//sorts "items" using the MapItems y value in ascending order (smallest y value is first)
		this.items.sort(this.ItemYComp);
		return; 
	}

	//removes an item from the "items" array list at the specified posistion
	public void removeItem(int pos) {
		this.items.remove(pos); 
		return; 
	}

	//changes the currently selected item
	public void changeItem() {

		//code to loop back to the first item once all items have been scrolled through
		if(this.current_item + 1 >= Main.MapItemTypes.length) {
			this.current_item = 0; 
			return; 
		}
		
		
		this.current_item++; 

	}

	//turns all objects in the "items" array list into a Json file
	public Json marshal() {

  		Json map = Json.newObject();
  		Json list_of_map_items = Json.newList();
		map.add("hor scroll", this.view.horizontalScroll);
		map.add("ver scroll", this.view.verticalScroll); 
  		map.add("items", list_of_map_items);

  		for (int i = 0; i < this.items.size(); i++)
  		{
    		list_of_map_items.add(this.items.get(i).marshal());
 	 	}

  		return map;
	}

	//turn all the objects in map.json into MapItem objects and places the into the "items" array list
	public void unmarshal(Json map) {

		//retrieve the horizontal and vertical scroll posistions
		this.view.horizontalScroll = map.getInt("hor scroll");
		this.view.verticalScroll = map.getInt("ver scroll");

		//clear all items on the current map
		this.items.clear(); 

		Json tmpList = map.get("items"); 

		//retrieve each item in the json map and add to the items array list accordingly
		for(int i = 0; i < tmpList.size(); i++) {
			this.items.add(MapItem.unmarshall(tmpList.get(i)));
		}

	}

}

class MapItem
{
	//x and y coordinate of the image
	protected int x;
	protected int y;

	//type denotes the image put on the screen
	public int type;

	protected MapItem() {
		this.x = 100;
		this.y = 100;
		this.type = 0;
	}

	//default constructor
	protected MapItem(int x, int y, int type)
	{
		this.x = x;
		this.y = y;
		this.type = type;
	}

	//getter methods for X and Y
	public int getItemX() {
		return this.x; 
	}

	public int getItemY() {
		return this.y; 
	}

	Point getPos(int time)
	{
		return new Point(this.x, this.y);
	}


	//convert MapItem object into a Json object
	public Json marshal() {

		Json temp = Json.newObject(); 
		temp.add("x", this.x);
		temp.add("y", this.y);  
		temp.add("type", this.type);


		return temp; 
	}

	//converts a object from the map.json file into a MapItem
	public static MapItem unmarshall(Json ob) {

	return newItem(ob.getInt("x"), ob.getInt("y"), ob.getInt("type"));
	
	}

	public static MapItem newItem(int x, int y, int type) {
		if (type == 3 || type == 9) {
			return new Jumper(x, y, type);
		}
		else if (type == 4 || type == 7) {
			return new Slider(x, y, type); 
		}
		else if(type == 2) {
			return new Mushroom(x, y, type);
		}
		else
			return new MapItem(x, y, type);
	}

}

//gives a jumping animation to outhouses (type 3) and turtles (type 9)
class Jumper extends MapItem
{

	Jumper(int x, int y, int type) {

		this.x = x;
		this.y = y;
		this.type = type; 
	}


	Point getPos(int time)
	{
		return new Point(this.x, this.y - (int)Math.max(0., 50 * Math.sin(((double)time) * 2 * Math.PI / 30)));
	}

}

//gives a sliding animation to pillars (type 4) and statues (type 7)
class Slider extends MapItem
{

	Slider(int x, int y, int type) {

		this.x = x;
		this.y = y;
		this.type = type; 
	}


	Point getPos(int time)
	{
		return new Point((this.x - (int)Math.max(0., 50 * Math.sin(((double)time) * 2 * Math.PI / 30))), this.y);
	}

}

class Mushroom extends MapItem{

	Mushroom(int x, int y, int type) {
		
		this.x = x;
		this.y = y;
		this.type = type; 
	}

	Point getPos(int time)
	{
		return new Point((this.x + (int)Math.max(0., 35 * Math.sin(((double)time) * 2 * Math.PI / 30))), this.y + (int)Math.max(0., 35 * Math.sin(((double)time) * 2 * Math.PI / 30)));
	}

}


// Sorts map items by their y-values
//Used to make it so MapItems with a smaller y value are drawn first (for a better psuedo 3d effect)
class ItemYComparator implements Comparator<MapItem>
{

	// Returns a negative value if a.y > b.y
	// Returns zero if a.y == b.y
	// Returns a positive value if a.y < b.y
	public int compare(MapItem a, MapItem b) {
		return a.getItemY() - b.getItemY();
  }

}