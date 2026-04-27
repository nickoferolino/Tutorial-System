import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

abstract class BaseManager<T extends Identifiable> {

    protected List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public T getByID(int id) {
        for (T item : items) {
            if (item.getID() == id) {
                return item;
            }
        }
        return null;
    }

    public void removeByID(int id) {
        Iterator<T> it = items.iterator();

        while (it.hasNext()) {
            T item = it.next();

            if (item.getID() == id) {
                it.remove(); // 
                break;
            }
        }
    }

    public List<T> getList() {
        return items;
    }
}