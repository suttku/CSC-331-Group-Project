public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Working dir: " + System.getProperty("user.dir"));
        Player player = new Player("Hero");
        player.addGold(20); // Starting gold to test Shop right away

        mapGenerator generator = new mapGenerator();
        generator.mapFinal(player);

        // Quick smoke check that Boss and CombatManager construct cleanly
        Boss boss = new Boss("boss_smaug", "Smaug", 100, 100);
        CombatManager combat = new CombatManager(player, boss);
        System.out.println("\n--- Smoke Check ---");
        System.out.println(boss);
        System.out.println("Battle over initially? " + combat.isBattleOver());
        player.seeInventory();
        System.out.println("Final Gold: " + player.getGold());
    }
}
