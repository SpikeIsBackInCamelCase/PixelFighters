package Character;
import java.util.ArrayList;

import Tool.Inventory;
import Tool.Item;

/**
 * Represents a champion in the turn-based game with stats, attributes, and advantage system.
 */
public class Champion {
    protected String name;
    protected double health;
    protected int attackDamage;
    protected int defense;
    public int stamina;
    protected String code;
    protected String alignment;
    protected String classType;  // Renamed from 'class' to avoid keyword conflict
    protected String toolkit;
    protected String element;
    // New fields for items and skills
    protected Inventory inventory;
    protected Item[] equippedItems;  // Up to 3 equipped items
    // TODO: Refactor skills to use Ability objects instead of strings
    // TODO: Create Ability class with fields: name, cooldown, effect (e.g., "class:rusher"), description
    // TODO: Change skills from String[] to Ability[]
    // TODO: Remove skillCooldowns array, integrate cooldown into Ability objects
    // TODO: Update activeSkillEffect to be part of Ability activation
    protected ArrayList<Ability> skills;  // Array of skill names

    /**
     * Private constructor for Champion. Use createChampion() static factory method instead.
     */
    private Champion() {
        // Private constructor
        this.equippedItems = new Item[3];  // Max 3 equipped
        this.skills = new ArrayList<>();  // Max 2 skills
    }

    /**
     * Static factory method to create and register a new Champion with all attributes.
     * This method replaces direct constructor usage and handles registration with ChampionHandler.
     *
     * @param name Champion's name
     * @param health Starting health
     * @param attackDamage Attack damage value
     * @param defense Defense value
     * @param code Unique code identifier
     * @param alignment "good" or "evil"
     * @param classType Class type (rusher, tactician, defender)
     * @param toolkit Toolkit type (techno, machine, analog, magic)
     * @param element Element type (chemical, creation, tele, multimorph, elementless)
     * @return The created and registered Champion instance
     * @throws IllegalArgumentException If alignment is invalid
     */
    public static Champion createChampion(String name, int health, int attackDamage, int defense,
    String code, String alignment, String classType, String toolkit, String element) {
        Champion champion = new Champion();
        champion.name = name;
        champion.health = health;
        champion.attackDamage = attackDamage;
        champion.defense = defense;
        champion.code = code;
        champion.alignment = alignment;
        champion.classType = classType;
        champion.toolkit = toolkit;
        champion.element = element;

        // Register with ChampionHandler
        ChampionHandler.box[ChampionHandler.getSelector(alignment)].addChampion(champion);

        return champion;
    }

    /**
     * Sets and returns the name (fluent interface).
     * @param name New name
     * @return The set name
     */
    public String name(String name) {
        this.name = name;
        return this.name;
    }

    /**
     * Calculates advantage multiplier between two champions based on class, toolkit, and element.
     * Now includes item effects and active skills.
     * !PLAN FOR ADVANTAGE SYSTEM
     * ? step one, find class advantage
     * ?-check between classic advantage types(i.e. rusher beats tactician, tactician beats defender, defender beats rusher etc.)
     * *step two  find elemental advantage(if there is any)
     * ? step three, combine advantages and apply relative buffs and debuffs
     * *step four, calculate threat levels and fear
     * ? step five, account for individual champion skills and abilities that may alter advantage/do damage
     *
     * @param one First champion
     * @param two Second champion
     * @return Advantage multiplier for damage calculation
     */
    private static double findAdvantage(Champion one, Champion two) {
        double advantageMultiplier = 1.0;
        String classOne = one.classType;
        String classTwo = two.classType;
        String kitOne = one.toolkit;
        String kitTwo = two.toolkit;
        String elementOne = one.element;
        String elementTwo = two.element;

        // Apply active skill effects for attacker
        for(Ability skill : one.skills) {
            skill.check("attack", one);
        }

        for(Ability skill : two.skills) {
            skill.check("defense", two);
        }

        // Apply item effects for attacker
        for (Item item : one.equippedItems) {
            if (item != null) {
                advantageMultiplier += item.multiplierModifier;
                if (item.specialEffect != null) {
                    if (item.specialEffect.startsWith("toolkit_shift:")) {
                        kitOne = item.specialEffect.substring(14);
                    } else if (item.specialEffect.startsWith("element_swap:")) {
                        elementOne = item.specialEffect.substring(13);
                    }
                }
            }
        }

        // =================== CLASS ADVANTAGE ===================
        // Rusher > Tactician > Defender > Rusher
        switch (classOne) {
            case "rusher":
                if (classTwo.equals("tactician")) {
                    advantageMultiplier *= 1.2;
                } else if (classTwo.equals("defender")) {
                    advantageMultiplier *= 0.8;
                }
                break;
            case "tactician":
                if (classTwo.equals("defender")) {
                    advantageMultiplier *= 1.2;
                } else if (classTwo.equals("rusher")) {
                    advantageMultiplier *= 0.8;
                }
                break;
            case "defender":
                if (classTwo.equals("rusher")) {
                    advantageMultiplier *= 1.2;
                } else if (classTwo.equals("tactician")) {
                    advantageMultiplier *= 0.8;
                }
                break;
        }

        // =================== TOOLKIT ADVANTAGE ===================
        // Techno → Machine → Analog → Magic → Techno
        switch (kitOne) {
            case "techno":
                switch (kitTwo) {
                    case "machine": advantageMultiplier *= 1.2; break;
                    case "magic":   advantageMultiplier *= 0.8; break;
                    case "analog":  advantageMultiplier *= 1.0; break;
                }
                break;
            case "machine":
                switch (kitTwo) {
                    case "analog":  advantageMultiplier *= 1.2; break;
                    case "techno":  advantageMultiplier *= 0.8; break;
                    case "magic":   advantageMultiplier *= 1.0; break;
                }
                break;
            case "analog":
                switch (kitTwo) {
                    case "magic":   advantageMultiplier *= 1.2; break;
                    case "machine": advantageMultiplier *= 0.8; break;
                    case "techno":  advantageMultiplier *= 1.0; break;
                }
                break;
            case "magic":
                switch (kitTwo) {
                    case "techno":  advantageMultiplier *= 1.2; break;
                    case "analog":  advantageMultiplier *= 0.8; break;
                    case "machine": advantageMultiplier *= 1.0; break;
                }
                break;
        }

        // =================== ELEMENT ADVANTAGE ===================
        // Chemical → Multimorph → Tele → Creation → Chemical (+ Elementless neutral)
        switch (elementOne) {
            case "chemical":
                switch (elementTwo) {
                    case "creation":    advantageMultiplier *= 0.8;  break;
                    case "tele":        advantageMultiplier *= 1.1;  break;
                    case "multimorph":  advantageMultiplier *= 1.3;  break;
                    case "elementless": advantageMultiplier *= 1.2;  break;
                }
                break;
            case "creation":
                switch (elementTwo) {
                    case "chemical":    advantageMultiplier *= 1.15; break;
                    case "tele":        advantageMultiplier *= 0.85; break;
                    case "multimorph":  advantageMultiplier *= 1.0;  break;
                    case "elementless": advantageMultiplier *= 0.9;  break;
                }
                break;
            case "tele":
                switch (elementTwo) {
                    case "chemical":    advantageMultiplier *= 0.9;  break;
                    case "creation":    advantageMultiplier *= 1.25; break;
                    case "multimorph":  advantageMultiplier *= 0.8;  break;
                    case "elementless": advantageMultiplier *= 1.15; break;
                }
                break;
            case "multimorph":
                switch (elementTwo) {
                    case "chemical":    advantageMultiplier *= 0.8;  break;
                    case "creation":    advantageMultiplier *= 1.05; break;
                    case "tele":        advantageMultiplier *= 1.25; break;
                    case "elementless": advantageMultiplier *= 1.1;  break;
                }
                break;
            case "elementless":
                switch (elementTwo) {
                    case "chemical":    advantageMultiplier *= 1.1;  break;
                    case "creation":    advantageMultiplier *= 1.1;  break;
                    case "tele":        advantageMultiplier *= 0.9;  break;
                    case "multimorph":  advantageMultiplier *= 1.1;  break;
                    case "elementless": advantageMultiplier *= 1.0;  break;
                }
                break;
        }
        for(Ability skill : one.skills){
            skill.postCheck(one);
        }
        for(Ability skill : two.skills){
            skill.postCheck(two);
        }

        return advantageMultiplier;
    }

    /**
     * Attacks a target champion, applying advantage-based damage.
     * Applies item stat boosts and resets skill after use.
     * @param target The champion to attack
     * @return The target's remaining health after attack
     */
    public double attack(Champion target) {
        // Apply item stat boosts
        int effectiveAttack = this.attackDamage;
        int effectiveDefense = target.defense;
        for (Item item : this.equippedItems) {
            if (item != null) {
                effectiveAttack += item.attackBoost;
                effectiveDefense -= item.defenseBoost;  // Boosts attacker's effective attack, reduces target's effective defense
            }
        }
        for (Item item : target.equippedItems) {
            if (item != null) {
                effectiveDefense += item.defenseBoost;
            }
        }

        double advantage = Champion.findAdvantage(this, target);
        int damageDealt = (int) ((effectiveAttack - effectiveDefense) * advantage);
        if (damageDealt < 0) damageDealt = 0;  // Ensure non-negative damage
        target.takeDamage(damageDealt);

        // Reset skill after attack
        for(Ability skill : this.skills) {
        }

        return target.health;
    }

    /**
     * Reduces health by damage amount, ensuring health doesn't go below 0.
     * @param damage Amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Checks if the champion is alive.
     * @return true if health > 0, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }

    // New methods for items and skills

    /**
     * Equips an item to the champion.
     * @param item The item to equip
     * @param slot The slot (0-2) to equip in
     */
    public void equipItem(Item item, int slot) {
        if (slot >= 0 && slot < 3) {
            this.equippedItems[slot] = item;
        }
    }

    /**
     * Unequips an item from the champion.
     * @param slot The slot (0-2) to unequip from
     */
    public void unequipItem(int slot) {
        if (slot >= 0 && slot < 3) {
            this.equippedItems[slot] = null;
        }
    }

    /**
     * Sets skills for the champion.
     * @param skill1 First skill name
     * @param skill2 Second skill name
     */
    public void addSkill(Ability skill) {
        skills.add(skill);
    }

    /**
     * Activates a skill for the champion.
     * @param skillIndex The index of the skill (0 or 1)
     * @return true if activated, false if on cooldown
     */
    //TODO make getters and editors
    public String getClassType(){
        return classType;
    }

    public String getToolkit() {
        return toolkit;
    }

    public String getElement() {
        return element;
    }
    public double getHealth(){
        return health;
    }
    /**
     * Reduces skill cooldowns at end of turn.
     */
    public void endTurn() {
        //TODO cycle to next champion in turn order
    }
}
