package logisticspipes.pipes;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.cleanroommc.modularui.api.widget.IWidget;
import com.cleanroommc.modularui.factory.PosGuiData;
import com.cleanroommc.modularui.screen.ModularPanel;
import com.cleanroommc.modularui.utils.item.InvWrapper;
import com.cleanroommc.modularui.value.sync.PanelSyncManager;
import com.cleanroommc.modularui.widgets.SlotGroupWidget;
import com.cleanroommc.modularui.widgets.slot.ItemSlot;
import com.cleanroommc.modularui.widgets.slot.ModularSlot;

import logisticspipes.api.IMUICompatiblePipe;
import logisticspipes.compat.ModularUIHelper;
import logisticspipes.items.LogisticsCraftTemplate;
import logisticspipes.modules.ModuleAdvancedCrafter;
import logisticspipes.modules.abstractmodules.LogisticsModule.ModulePositionType;
import logisticspipes.pipes.basic.CoreRoutedPipe;
import logisticspipes.textures.Textures;
import logisticspipes.textures.Textures.TextureType;

public class PipeAdvancedCraftingLogistics extends CoreRoutedPipe implements IMUICompatiblePipe {

    private ModuleAdvancedCrafter _module;

    public PipeAdvancedCraftingLogistics(Item item) {
        super(item);
        _module = new ModuleAdvancedCrafter(this);
        _module.registerPosition(ModulePositionType.IN_PIPE, 0);
    }

    @Override
    public ItemSendMode getItemSendMode() {
        return null;
    }

    @Override
    public TextureType getCenterTexture() {
        return Textures.LOGISTICSPIPE_ADVANCED_CRAFTING_TEXTURE;
    }

    @Override
    public ModuleAdvancedCrafter getLogisticsModule() {
        return _module;
    }

    @Override
    public void onWrenchClicked(EntityPlayer player) {
        openGui(player, this);
    }

    @Override
    public String getId() {
        return "advanced_crafting_logistics";
    }

    @Override
    public int getGuiWidth() {
        return 184;
    }

    @Override
    public int getGuiHeight() {
        return 186;
    }

    @Override
    public void addUIWidgets(ModularPanel panel, PosGuiData data, PanelSyncManager syncManager) {
        InvWrapper templates = new InvWrapper(_module.getTemplateInventory());
        SlotGroupWidget templateSlots = new SlotGroupWidget().name("advanced_templates").coverChildren().left(11)
                .top(8);
        for (int slot = 0; slot < ModuleAdvancedCrafter.TEMPLATE_SLOTS; slot++) {
            ModularSlot modularSlot = new ModularSlot(templates, slot).filter(this::isTemplateItem);
            templateSlots.child(new ItemSlot().slot(modularSlot).pos((slot % 9) * 18, (slot / 9) * 18).size(18, 18));
        }

        panel.background(ModularUIHelper.BACKGROUND_TEXTURE).bindPlayerInventory().child(templateSlots)
                .child(getBuildControl());
    }

    protected IWidget getBuildControl() {

        return new SlotGroupWidget();
    }

    private boolean isTemplateItem(ItemStack stack) {
        return stack != null && stack.getItem() instanceof LogisticsCraftTemplate;
    }
}
