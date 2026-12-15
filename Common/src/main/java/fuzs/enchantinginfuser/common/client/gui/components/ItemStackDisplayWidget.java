package fuzs.enchantinginfuser.common.client.gui.components;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.world.item.ItemStack;

public class ItemStackDisplayWidget extends AbstractWidget {
    private final Font font;
    private final ItemStack itemStack;

    public ItemStackDisplayWidget(int x, int y, Font font, ItemStack itemStack) {
        super(x, y, 16, 16, CommonComponents.EMPTY);
        this.font = font;
        this.itemStack = itemStack;
    }

    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor guiGraphics) {
        if (this.hasHighlight()) {
            guiGraphics.blitSprite(GuiPipeline.TEXTURED,
                    SlotWidget.SLOT_HIGHLIGHT_BACK_SPRITE,
                    this.getX() - 4,
                    this.getY() - 4,
                    24,
                    24);
        }

        guiGraphics.fakeItem(this.itemStack, this.getX(), this.getY());
        int posX = this.getX() + 19 - 2 - this.font.width(this.getMessage());
        int posY = this.getY() + 6 + 3;
        guiGraphics.text(this.font, this.getMessage(), posX, posY, -1);
        if (this.hasHighlight()) {
            guiGraphics.blitSprite(GuiPipeline.TEXTURED,
                    SlotWidget.SLOT_HIGHLIGHT_FRONT_SPRITE,
                    this.getX() - 4,
                    this.getY() - 4,
                    24,
                    24);
        }
    }

    private boolean hasHighlight() {
        return this.isHighlighted() && this.tooltip.get() != null;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent mouseButtonEvent, boolean doubleClick) {
        return false;
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        // NO-OP
    }
}
