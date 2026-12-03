package net.magister.bookofdragons.client.gui.book;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.UUID;

public class BookOfDragonsScreen extends Screen {
    private final UUID dragonId;

    public BookOfDragonsScreen(UUID dragonId) {
        super(Component.translatable("bookofdragons.book.title"));
        this.dragonId = dragonId;
    }

    @Override
    protected void init() {
        // Initialize book GUI
    }

    @Override
    public void render(com.mojang.blaze3d.vertex.PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(poseStack);
        super.render(poseStack, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}