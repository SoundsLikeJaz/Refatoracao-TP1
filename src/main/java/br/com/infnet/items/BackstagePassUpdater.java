package br.com.infnet.items;

public class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void updateQuality(Item item) {
        if (item.quality < 50) item.quality++;

        if (item.quality < 50 && item.sellIn < 11) item.quality++;
        if (item.quality < 50 && item.sellIn < 6) item.quality++;

        item.sellIn--;

        if (item.sellIn < 0) {
            item.quality = 0;
        }
    }
}
