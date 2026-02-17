package br.com.infnet.items;

public class DefaultUpdater implements ItemUpdater {
    @Override
    public void updateQuality(Item item) {
        item.sellIn--;

        if (item.quality > 0) item.quality--;

        if (item.sellIn < 0 && item.quality > 0) item.quality--;
    }
}
