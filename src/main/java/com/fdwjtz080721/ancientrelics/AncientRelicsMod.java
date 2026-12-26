package com.fdwjtz080721.ancientrelics;

import com.evacipated.cardcrawl.modthespire.lib.SpireInitializer;

/** Entry point. Relics will be registered in small, testable batches. */
@SpireInitializer
public class AncientRelicsMod {
    public AncientRelicsMod() {
        // Shared desktop / SlayTheAmethyst JavaSE entry point.
    }

    public static void initialize() {
        new AncientRelicsMod();
    }
}
