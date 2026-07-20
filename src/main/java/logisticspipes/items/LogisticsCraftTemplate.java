package logisticspipes.items;

import java.util.List;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class LogisticsCraftTemplate extends LogisticsItem {

    @Override
    public int getItemStackLimit() {

        return 16;
    }

    @Override
    public CreativeTabs getCreativeTab() {
        return CreativeTabs.tabRedstone;
    }

    @Override
    public void addInformation(ItemStack itemStack, EntityPlayer player, List<String> list, boolean flag) {
        if (itemStack.hasTagCompound()) {

        }
    }
}
