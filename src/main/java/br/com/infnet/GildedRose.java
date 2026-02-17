package br.com.infnet;

import br.com.infnet.items.Item;
import br.com.infnet.items.ItemFactory;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemFactory.getUpdater(item).updateQuality(item);
        }
    }
}
