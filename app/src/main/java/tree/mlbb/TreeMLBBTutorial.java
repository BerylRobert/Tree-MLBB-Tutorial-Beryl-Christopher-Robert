    package tree.mlbb;
    import java.util.ArrayList;
    import java.util.List;
    import java.util.Scanner;

    public class TreeMLBBTutorial {

        static class ItemNode {
            String name;
            String note;
            List<ItemNode> children;

            ItemNode(String name, String note) {
                this.name = name;
                this.note = note;
                this.children = new ArrayList<>();
            }

            void addChild(ItemNode child) {
                children.add(child);
            }
        }

        static void printTree(ItemNode node, int level) {
            if (node == null) return;
            String indent = " ".repeat(level);
            System.out.println(indent + "- " + node.name + " -> " + node.note);
            for (ItemNode child : node.children) {
                printTree(child, level + 1);
            }
        }

        static void printAllBuildPaths(ItemNode node, List<String> path) {
            if (node == null) return;
            path.add(node.name);
            if (node.children.isEmpty()) {
                System.out.println(String.join(" -> ", path));
            } else {
                for (ItemNode child : node.children) {
                    printAllBuildPaths(child, path);
                }
            }
            path.remove(path.size() - 1);
        }

        static int countNodes(ItemNode node) {
            if (node == null) return 0;
            int total = 1;
            for (ItemNode child : node.children) {
                total += countNodes(child);
            }
            return total;
        }

        static int countLeaves(ItemNode node) {
            if (node == null) return 0;
            if (node.children.isEmpty()) return 1;
            int total = 0;
            for (ItemNode child : node.children) {
                total += countLeaves(child);
            }
            return total;
        }       

        static int height(ItemNode node) {
            if (node == null) return 0;
            if (node.children.isEmpty()) return 1;
            int maxChildHeight = 0;
            for (ItemNode child : node.children) {
                maxChildHeight = Math.max(maxChildHeight, height(child));
            }
            return 1 + maxChildHeight;
        }

        static boolean findPath(ItemNode node, String target, List<String> path) {
            if (node == null) return false;
            path.add(node.name);
            if (node.name.equalsIgnoreCase(target)) return true;
            for (ItemNode child : node.children) {
                if (findPath(child, target, path)) return true;
            }
            path.remove(path.size() - 1);
            return false;
        }

        // TASK 2
        static int countItemOccurrences(ItemNode node, String target) {
            if (node == null) return 0;
            int count = 0;
            if (node.name.equalsIgnoreCase(target)) count++;
            for (ItemNode child : node.children) {
                count += countItemOccurrences(child, target);
            }
            return count;
        }

        // TASK 3
        static void printPathsEndingWith(ItemNode node, List<String> path, String target) {
            if (node == null) return;
            path.add(node.name);
            if (node.children.isEmpty() && node.name.equalsIgnoreCase(target)) {
                System.out.println(String.join(" -> ", path));
            } else {
                for (ItemNode child : node.children) {
                    printPathsEndingWith(child, path, target);
                }
            }
            path.remove(path.size() - 1);
        }
        
        public static void main(String[] args) {

            ItemNode root = new ItemNode("Start Build", "Choose your defensive item path");

            // LEVEL 1
            ItemNode brute    = new ItemNode("Brute Force Breastplate", "Defense + Movement Speed");
            ItemNode cursed   = new ItemNode("Cursed Helmet",           "Magic damage to nearby enemies");
            ItemNode chastise = new ItemNode("Chastise Pauldron",       "Reduce enemy healing");
            ItemNode fleeting = new ItemNode("Fleeting Time",           "Cooldown reduction after assist/kill");
            ItemNode blade    = new ItemNode("Blade Armor",             "Reflect physical damage");
            ItemNode athena   = new ItemNode("Athena's Shield",         "Anti-burst magic damage");
            ItemNode immortal = new ItemNode("Immortality",             "Resurrect after death"); // TASK 1

            root.addChild(brute);
            root.addChild(cursed);
            root.addChild(chastise);
            root.addChild(fleeting);
            root.addChild(blade);
            root.addChild(athena);
            root.addChild(immortal); // TASK 1

            // BRUTE FORCE
            ItemNode aresBelt1    = new ItemNode("Ares Belt",      "Provides HP");
            ItemNode heroRing1    = new ItemNode("Hero's Ring",    "Provides Magic Power");
            ItemNode leatherJerk1 = new ItemNode("Leather Jerkin", "Provides Armor");
            brute.addChild(aresBelt1);
            brute.addChild(heroRing1);
            brute.addChild(leatherJerk1);

            // CURSED HELMET
            ItemNode molten      = new ItemNode("Molten Essence",     "Magic power + HP");
            ItemNode aresBelt2   = new ItemNode("Ares Belt",          "Provides HP");
            ItemNode magicCloak1 = new ItemNode("Magic Resist Cloak", "Provides Magic Resistance");
            cursed.addChild(molten);
            cursed.addChild(aresBelt2);
            cursed.addChild(magicCloak1);

            // CHASTISE PAULDRON
            ItemNode steelLeg1 = new ItemNode("Steel Legplates", "Provides Armor + HP");
            ItemNode aresBelt3 = new ItemNode("Ares Belt",       "Provides HP");
            chastise.addChild(steelLeg1);
            chastise.addChild(aresBelt3);

            // FLEETING TIME
            ItemNode heroRing2    = new ItemNode("Hero's Ring",   "Provides Magic Power");
            ItemNode heroRing3    = new ItemNode("Hero's Ring",   "Provides Magic Power");
            ItemNode expertGloves = new ItemNode("Expert Gloves", "Provides Magic Power");
            fleeting.addChild(heroRing2);
            fleeting.addChild(heroRing3);
            fleeting.addChild(expertGloves);

            // BLADE ARMOR
            ItemNode steelLeg2    = new ItemNode("Steel Legplates", "Provides Armor + HP");
            ItemNode leatherJerk2 = new ItemNode("Leather Jerkin",  "Provides Armor");
            ItemNode leatherJerk3 = new ItemNode("Leather Jerkin",  "Provides Armor");
            blade.addChild(steelLeg2);
            blade.addChild(leatherJerk2);
            blade.addChild(leatherJerk3);

            // ATHENA'S SHIELD
            ItemNode silenceRobe = new ItemNode("Silence Robe",     "Provides Magic Resistance + HP");
            ItemNode vitalCrys1  = new ItemNode("Vitality Crystal", "Provides HP");
            athena.addChild(silenceRobe);
            athena.addChild(vitalCrys1);
            silenceRobe.addChild(new ItemNode("Vitality Crystal",   "Provides HP"));
            silenceRobe.addChild(new ItemNode("Magic Resist Cloak", "Provides Magic Resistance"));

            // IMMORTALITY
            ItemNode aresBelt4    = new ItemNode("Ares Belt",        "Provides HP");
            ItemNode vitalCrys2   = new ItemNode("Vitality Crystal", "Provides HP");
            ItemNode leatherJerk4 = new ItemNode("Leather Jerkin",   "Provides Armor");
            immortal.addChild(aresBelt4);
            immortal.addChild(vitalCrys2);
            immortal.addChild(leatherJerk4);

            // Immortality sebagai leaf di cabang lain (supaya Task 3 ada output)
            athena.addChild(new ItemNode("Immortality", "Resurrect after death"));
            blade.addChild(new ItemNode("Immortality",  "Resurrect after death"));

            // OUTPUT
            System.out.println("=== TREE STRUCTURE ===");
            printTree(root, 0);

            System.out.println("\n=== ALL BUILD PATHS ===");
            printAllBuildPaths(root, new ArrayList<>());

            System.out.println("\nTotal Nodes : " + countNodes(root));
            System.out.println("Total Leaves: " + countLeaves(root));
            System.out.println("Height      : " + height(root));

            // TASK 2
            System.out.println("\n'Ares Belt' muncul sebanyak: "
                    + countItemOccurrences(root, "Ares Belt") + " kali");

            // TASK 3
            System.out.println("\n=== PATHS ENDING WITH 'Immortality' ===");
            printPathsEndingWith(root, new ArrayList<>(), "Immortality");

            // TASK 4
            Scanner sc = new Scanner(System.in);
            System.out.print("\nMasukkan nama item yang ingin dicari: ");
            String input = sc.nextLine();

            List<String> searchPath = new ArrayList<>();
            if (findPath(root, input, searchPath)) {
                System.out.println("Path ditemukan:");
                System.out.println(String.join(" -> ", searchPath));
            } else {
                System.out.println("Item tidak ditemukan dalam tree.");
            }

            sc.close();
        }
    }