package br.com.infnet.items;

public class ConjuredUpdater implements ItemUpdater {
    @Override
    public void updateQuality(Item item) {
        item.sellIn--;

        if (item.quality > 0) item.quality -= 2;

        if (item.sellIn < 0 && item.quality > 0) item.quality -= 2;
    }
}
