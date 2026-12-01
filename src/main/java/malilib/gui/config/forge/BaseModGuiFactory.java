package malilib.gui.config.forge;

import java.util.Collections;
import java.util.Set;
import java.util.function.Supplier;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.IModGuiFactory;

import malilib.gui.BaseScreen;

public abstract class BaseModGuiFactory implements IModGuiFactory
{
    protected final Supplier<BaseScreen> configScreenFactory;

    public BaseModGuiFactory(Supplier<BaseScreen> configScreenFactory)
    {
        this.configScreenFactory = configScreenFactory;
    }

    @Override
    public void initialize(Minecraft minecraftInstance)
    {
    }

    @Override
    public boolean hasConfigGui()
    {
        return true;
    }

    @Override
    public GuiScreen createConfigGui(GuiScreen parentScreen)
    {
        BaseScreen screen = this.configScreenFactory.get();
        screen.setParent(parentScreen);
        return screen;
    }

    @Override
    public Set<RuntimeOptionCategoryElement> runtimeGuiCategories()
    {
        return Collections.emptySet();
    }

    public Supplier<BaseScreen> getConfigScreenFactory()
    {
        return this.configScreenFactory;
    }
}
