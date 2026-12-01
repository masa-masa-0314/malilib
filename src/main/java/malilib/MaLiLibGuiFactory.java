package malilib;

import malilib.gui.config.forge.BaseModGuiFactory;

public class MaLiLibGuiFactory extends BaseModGuiFactory
{
    public MaLiLibGuiFactory()
    {
        super(MaLiLibConfigScreen::create);
    }
}
