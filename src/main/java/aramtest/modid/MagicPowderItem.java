package aramtest.modid;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class MagicPowderItem extends Item {
    public MagicPowderItem(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context,List<Text> tooltip, TooltipType type) {
        super.appendTooltip(stack, context, tooltip, type);

        // 标题 - 绿色
        tooltip.add(Text.translatable("item.aramtest-mod.magic_powder.tooltip")
                .formatted(Formatting.GREEN));

        // 根据是否按下Shift显示不同内容
    }
}