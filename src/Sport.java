public class Sport {
    private String name;
    private String category;

    public Sport(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }

    public String toString() {
        return "Sport: " + name + "Category: " + category;
    }
    public boolean equals(Object o) {
    if (this==o)
        return true;
    if (!(o instanceof Sport))
            return false;
        Sport sport = (Sport) o;
        return name.equals(sport.name) && category.equals(sport.category);
    }
    public int hashCode(){
        return name.hashCode() + category.hashCode();
        }
}