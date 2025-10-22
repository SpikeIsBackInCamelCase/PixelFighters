import java.util.ArrayList;
import java.util.List;

public class Test{
    // Copied findAdvantage logic to avoid changing Champion.java
    public static double findAdvantage(Champion one, Champion two) {
        double advantageMultiplier = 1.0;
        String classOne = one.classType;
        String classTwo = two.classType;
        String kitOne = one.toolkit;
        String kitTwo = two.toolkit;
        String elementOne = one.element;
        String elementTwo = two.element;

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

        return advantageMultiplier;
    }

    public static void main(String[] args) {
        // Balance test: All possible matchups between classes, toolkits, elements
        String[] classes = {"rusher", "tactician", "defender"};
        String[] toolkits = {"techno", "machine", "analog", "magic"};
        String[] elements = {"chemical", "creation", "tele", "multimorph", "elementless"};

        List<String> results = new ArrayList<>();

        // Test all class vs class
        for (String c1 : classes) {
            for (String c2 : classes) {
                Champion champ1 = Champion.createChampion("Champ1", 100, 20, 10, "C1", "good", c1, "techno", "chemical");
                Champion champ2 = Champion.createChampion("Champ2", 100, 20, 10, "C2", "evil", c2, "techno", "chemical");
                double adv = findAdvantage(champ1, champ2);
                results.add("Class: " + c1 + " vs " + c2 + " -> Multiplier: " + adv);
            }
        }

        // Test all toolkit vs toolkit
        for (String t1 : toolkits) {
            for (String t2 : toolkits) {
                Champion champ1 = Champion.createChampion("Champ1", 100, 20, 10, "C1", "good", "rusher", t1, "chemical");
                Champion champ2 = Champion.createChampion("Champ2", 100, 20, 10, "C2", "evil", "rusher", t2, "chemical");
                double adv = findAdvantage(champ1, champ2);
                results.add("Toolkit: " + t1 + " vs " + t2 + " -> Multiplier: " + adv);
            }
        }

        // Test all element vs element
        for (String e1 : elements) {
            for (String e2 : elements) {
                Champion champ1 = Champion.createChampion("Champ1", 100, 20, 10, "C1", "good", "rusher", "techno", e1);
                Champion champ2 = Champion.createChampion("Champ2", 100, 20, 10, "C2", "evil", "rusher", "techno", e2);
                double adv = findAdvantage(champ1, champ2);
                results.add("Element: " + e1 + " vs " + e2 + " -> Multiplier: " + adv);
            }
        }

        // Print results
        for (String result : results) {
            System.out.println(result);
        }

        // Sample attack test
        Champion champ1 = Champion.createChampion("RusherBot", 100, 20, 10, "RB01", "good", "rusher", "techno", "chemical");
        Champion champ2 = Champion.createChampion("DefenderBot", 100, 15, 15, "DB01", "evil", "defender", "machine", "creation");
        System.out.println("Sample attack: Champ1 attacks Champ2");
        System.out.println("Before: Champ2 health: " + champ2.health);
        champ1.attack(champ2);
        System.out.println("After: Champ2 health: " + champ2.health);
    }
}
