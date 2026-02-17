package br.com.infnet.items;

import java.util.Map;

public class ItemFactory {

    private static final Map<String, ItemUpdater> UPDATERS = Map.of(
        "Aged Brie", new AgedBrieUpdater(),
        "Backstage passes to a TAFKAL80ETC concert", new BackstagePassUpdater(),
        "Sulfuras, Hand of Ragnaros", new SulfurasUpdater(),
        "Conjured Mana Cake", new ConjuredUpdater()
    );

    private static final ItemUpdater DEFAULT = new DefaultUpdater();

    public static ItemUpdater getUpdater(Item item) {
        return UPDATERS.getOrDefault(item.name, DEFAULT);
    }
}

