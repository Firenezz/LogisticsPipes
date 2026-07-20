package logisticspipes.pipes;

import net.minecraft.item.Item;

import logisticspipes.modules.abstractmodules.LogisticsModule;
import logisticspipes.pipes.basic.CoreRoutedPipe;
import logisticspipes.textures.Textures;

public class PipeResultLogistics extends CoreRoutedPipe {

    public int id;

    public PipeResultLogistics(Item item) {
        super(item);
    }

    @Override
    public ItemSendMode getItemSendMode() {
        return null;
    }

    @Override
    public Textures.TextureType getCenterTexture() {
        return Textures.LOGISTICSPIPE_RESULT_TEXTURE;
    }

    @Override
    public LogisticsModule getLogisticsModule() {
        return null;
    }
}
