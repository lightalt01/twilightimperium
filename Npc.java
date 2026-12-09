public class NPC { // placeholder name
   private int commodities, tGoods, vPoints, aRating;
   private String name;
   private Faction faction;

   public NPC(String name, int aRating, Faction faction) {
      this.name = name;
      this.aRating = aRating;
      this.faction = faction;
      this.tGoods = 0;
      this.vPoints = 0;
      this.commodities = 0;
   }

   // info methods
   public int getCommodities() {
      return commodities;
   }

   public int getPoints() {
      return vPoints;
   }

   public String getName() {
      return name;
   }

   // set methods
   public void exchangeCommodities(int exchanged) { // method to transform npc commodities into trade goods
      commodities -= exchanged;
      tGoods += exchanged;
   }
}
