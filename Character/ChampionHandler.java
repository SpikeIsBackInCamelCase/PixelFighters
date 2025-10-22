
import java.util.ArrayList;
import java.util.List;

/**
 * Handles operations related to champions, including creation and retrieval based on alignment.
 */
public class ChampionHandler {
    /** Array of Tag objects for organizing champions by alignment. */
    static Tag[] box = {new Tag("good"), new Tag("evil")};
    /** List of lists for champion names, indexed by alignment. */
    static ArrayList<String>[] championNames = new ArrayList[2];
    /** Temporary variable for alignment selector. */
    static int ramOne;

    static {
        championNames[0] = new ArrayList<>(); // for "good"
        championNames[1] = new ArrayList<>(); // for "evil"
    }

    /**
     * Retrieves a champion based on alignment and champion index.
     *
     * @param alignment The alignment of the champion (e.g., "good" or "evil").
     * @param champion  The index of the champion.
     * @return The Champion object at the specified index for the alignment.
     * @throws IllegalArgumentException If the alignment is invalid or index is out of bounds.
     */
    public static Champion getChampion(String alignment, int champion) {
        int selector = getSelector(alignment);
        ramOne = selector;
        return box[selector].getChampion(champion);
    }

    /**
     * Helper method to get the selector index based on alignment.
     *
     * @param alignment The alignment string.
     * @return The selector index (0 for "good", 1 for "evil").
     * @throws IllegalArgumentException If the alignment is invalid.
     */
    public static int getSelector(String alignment) {
        switch (alignment) {
            case "good":
                return 0;
            case "evil":
                return 1;
            default:
                throw new IllegalArgumentException("Invalid alignment: " + alignment + " is not a valid alignment!");
        }
    }

    // New scenario logic
    /**
     * Applies scenario modifiers to advantage multiplier.
     * @param multiplier The base multiplier
     * @param scenario The scenario name (e.g., "neutral", "elemental_storm")
     * @return Modified multiplier
     */
    public static double applyScenario(double multiplier, String scenario) {
        switch (scenario) {
            case "neutral":
                return Math.min(multiplier, 1.3);  // Cap at 1.3
            case "elemental_storm":
                // Boost element advantages, assume element multiplier is part of total
                return multiplier * 1.1;  // Simple boost
            default:
                return multiplier;
        }
    }
}

/**
 * Represents a tag for grouping champions by alignment.
 */
class Tag {
    /** The alignment associated with the tag. */
    String alignment;
    /** The highest index of champions in this tag. */
    int highestNumber;
    /** A private list of champions belonging to this tag. */
    private List<Champion> champions;

    /**
     * Constructs a new Tag with the specified alignment.
     *
     * @param alignment The alignment for this tag.
     */
    public Tag(String alignment) {
        this.alignment = alignment;
        this.highestNumber = -1; // Start at -1, will be updated on add
        this.champions = new ArrayList<>();
    }

    /**
     * Retrieves a champion by index.
     *
     * @param index The index of the champion.
     * @return The Champion at the specified index.
     * @throws IndexOutOfBoundsException If the index is out of range.
     */
    public Champion getChampion(int index) {
        if (index < 0 || index >= champions.size()) {
            throw new IndexOutOfBoundsException("Champion index out of range: " + index);
        }
        return champions.get(index);
    }

    /**
     * Adds a champion to this tag and updates the highest number.
     *
     * @param champion The Champion to add.
     * @return The added Champion.
     */
    public Champion addChampion(Champion champion) {
        champions.add(champion);
        highestNumber = champions.size() - 1;
        return champion;
    }
}
