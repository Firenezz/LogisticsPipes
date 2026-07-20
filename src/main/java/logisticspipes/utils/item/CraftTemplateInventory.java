package logisticspipes.utils.item;

import net.minecraft.item.ItemStack;

import logisticspipes.items.LogisticsCraftTemplate;

public class CraftTemplateInventory extends ItemIdentifierInventory {

    public CraftTemplateInventory(int size, String name) {
        super(size, name, 1);
    }

    @Override
    public boolean isItemValidForSlot(int slot, ItemStack stack) {
        return isTemplate(stack);
    }

    @Override
    public void setInventorySlotContents(int slot, ItemStack stack) {
        if (stack != null && !isTemplate(stack)) {
            return; // silently reject, same as liquid inventories
        }
        super.setInventorySlotContents(slot, stack);
    }

    @Override
    public void setInventorySlotContents(int slot, ItemIdentifierStack stack) {
        if (stack != null && !isTemplate(stack.makeNormalStack())) {
            return;
        }
        super.setInventorySlotContents(slot, stack);
    }

    private static boolean isTemplate(ItemStack stack) {
        return stack != null && stack.getItem() instanceof LogisticsCraftTemplate;
    }
}
