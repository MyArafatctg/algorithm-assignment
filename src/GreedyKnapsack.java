import java.util.Arrays;
public class GreedyKnapsack {
    public float greedyKnapsack(int[] values, int[] weights, int capacity) {
        int n = values.length;
        Item[] items = new Item[n];

        // Create item array
        for (int i = 0; i < n; i++) {
            items[i] = new Item(values[i], weights[i]);
        }

        // Sort by value-to-weight ratio (descending)
        Arrays.sort(items);

        float totalValue = 0.0f;
        int remainingCapacity = capacity;

        for (Item item : items) {
            if (remainingCapacity <= 0)
                break;

            if (item.weight <= remainingCapacity) {
                // Take the full item
                totalValue += item.value;
                remainingCapacity -= item.weight;
            } else {
                // Take a fraction of the item
                float fraction = (float) remainingCapacity / item.weight;
                totalValue += item.value * fraction;
                remainingCapacity = 0;
            }
        }

        return totalValue;
    }
}

class Item implements Comparable<Item> {
    int value;
    int weight;
    float ratio;

    public Item(int value, int weight) {
        this.value = value;
        this.weight = weight;
        this.ratio = (float) value / weight;
    }

    @Override
    public int compareTo(Item other) {
        // Sort in descending order of ratio
        return Float.compare(other.ratio, this.ratio);
    }
}
