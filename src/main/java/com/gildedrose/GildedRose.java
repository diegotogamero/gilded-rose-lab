package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                continue;
            }

            switch (items[i].name) {
                case "Aged Brie":
                    increaseQuality(items[i], 1);
                    break;

                case "Backstage passes to a TAFKAL80ETC concert":
                    increaseQuality(items[i], 1);
                    if (items[i].sellIn < 11) {
                        increaseQuality(items[i], 1);
                    }
                    if (items[i].sellIn < 6) {
                        increaseQuality(items[i], 1);
                    }
                    break;

                default:
                    decreaseQuality(items[i], 1);
                    break;
            }

            items[i].sellIn = items[i].sellIn - 1;

            if (items[i].sellIn < 0) {
                switch (items[i].name) {
                    case "Aged Brie":
                        increaseQuality(items[i], 1);
                        break;

                    case "Backstage passes to a TAFKAL80ETC concert":
                        items[i].quality = 0;
                        break;

                    default:
                        decreaseQuality(items[i], 1);
                        break;
                }
            }
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }
}