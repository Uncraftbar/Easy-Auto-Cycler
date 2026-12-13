package com.uncraftbar.easyautocycler;

import com.uncraftbar.easyautocycler.gui.ConfigScreen;
import com.uncraftbar.easyautocycler.gui.CustomImageButton;
import com.uncraftbar.easyautocycler.config.ClientConfig;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class ClientEventHandler {

    private static final Identifier CONFIG_BUTTON_NORMAL_RL = Identifier.fromNamespaceAndPath(EasyAutoCyclerMod.MODID, "textures/gui/config_button.png");
    private static final Identifier CONFIG_BUTTON_HOVER_RL = Identifier.fromNamespaceAndPath(EasyAutoCyclerMod.MODID, "textures/gui/config_button_highlighted.png");
    private static final Identifier PLAY_BUTTON_NORMAL_RL = Identifier.fromNamespaceAndPath(EasyAutoCyclerMod.MODID, "textures/gui/play_button.png");
    private static final Identifier PLAY_BUTTON_HOVER_RL = Identifier.fromNamespaceAndPath(EasyAutoCyclerMod.MODID, "textures/gui/play_button_highlighted.png");

    private static final int MERCHANT_IMAGE_WIDTH = 276;
    private static final int MERCHANT_IMAGE_HEIGHT = 166;

    private static int merchantLeft(MerchantScreen screen) {
        return (screen.width - MERCHANT_IMAGE_WIDTH) / 2;
    }

    private static int merchantTop(MerchantScreen screen) {
        return (screen.height - MERCHANT_IMAGE_HEIGHT) / 2;
    }

    /**
     * Register per-MerchantScreen keyboard handler. Called from BEFORE_INIT (earliest point
     * at which ScreenKeyboardEvents exist on the fresh screen instance, per Fabric docs).
     * The toggle keybind doesn't fire through KeyMapping.consumeClick() while a Screen has input
     * focus, so we hook the screen's key-press event directly.
     */
    public static void onScreenBeforeInit(Minecraft client, Screen screen, int scaledWidth, int scaledHeight) {
        if (!(screen instanceof MerchantScreen)) return;

        ScreenKeyboardEvents.beforeKeyPress(screen).register((s, event) -> {
            if (Keybindings.toggleAutoTradeKey == null) return;
            if (!Keybindings.toggleAutoTradeKey.matches(event)) return;
            AutomationManager.INSTANCE.toggle();
        });
    }

    public static void onScreenInit(Minecraft client, Screen screen, int scaledWidth, int scaledHeight) {
        if (!(screen instanceof MerchantScreen merchantScreen)) {
            return;
        }

        // Since 26.4, a resized or re-shown MerchantScreen keeps its widgets while Fabric still
        // fires AFTER_INIT, so drop the buttons added by the previous init before adding new ones.
        if (Screens.getWidgets(screen).removeIf(widget -> widget instanceof CycleAwareImageButton)) {
            EasyAutoCyclerMod.LOGGER.debug("Replaced merchant screen buttons from a previous init");
        }

        ClientConfig.Config clientConfig = ClientConfig.load();
        ClientConfig.ButtonLocation buttonLocation = clientConfig.parsedButtonLocation();
        if (buttonLocation == ClientConfig.ButtonLocation.NONE) return;
        int leftPos = merchantLeft(merchantScreen);
        int topPos = merchantTop(merchantScreen);
        int buttonWidth = 18;
        int buttonHeight = 18;
        int buttonPadding = 2;
        int anchorX = buttonLocation == ClientConfig.ButtonLocation.TOP_RIGHT ? 250 : 107;
        int cycleButtonPosX = leftPos + anchorX + clientConfig.buttonOffsetX;
        int cycleButtonPosY = topPos + 8 + clientConfig.buttonOffsetY;
        int cycleButtonHeight = 14;
        int configButtonX = cycleButtonPosX;
        int configButtonY = cycleButtonPosY + cycleButtonHeight + buttonPadding;
        int toggleButtonX = cycleButtonPosX;
        int toggleButtonY = configButtonY + buttonHeight + buttonPadding;

        CustomImageButton configButton = new CycleAwareImageButton(
                    merchantScreen,
                configButtonX, configButtonY, buttonWidth, buttonHeight,
                CONFIG_BUTTON_NORMAL_RL, CONFIG_BUTTON_HOVER_RL,
                Component.translatable("gui.easyautocycler.button.config.tooltip"),
                (button) -> Minecraft.getInstance().setScreenAndShow(
                        new ConfigScreen(merchantScreen, Component.translatable("gui.easyautocycler.config.title"))));

        CustomImageButton toggleButton = new CycleAwareImageButton(
                    merchantScreen,
                toggleButtonX, toggleButtonY, buttonWidth, buttonHeight,
                PLAY_BUTTON_NORMAL_RL, PLAY_BUTTON_HOVER_RL,
                Component.translatable("gui.easyautocycler.button.toggle.tooltip"),
                (button) -> AutomationManager.INSTANCE.toggle());

        Screens.getWidgets(screen).add(configButton);
        Screens.getWidgets(screen).add(toggleButton);
    }

    private static class CycleAwareImageButton extends CustomImageButton {
        private final MerchantScreen merchantScreen;
        private final int panelOffsetX;
        private final int panelOffsetY;
        private boolean cycleAvailable;

        CycleAwareImageButton(MerchantScreen merchantScreen, int x, int y, int width, int height,
                              Identifier textureNormal, Identifier textureHover,
                              Component tooltip, OnPress onPress) {
            super(x, y, width, height, textureNormal, textureHover, tooltip, onPress);
            this.merchantScreen = merchantScreen;
            this.panelOffsetX = x - merchantLeft(merchantScreen);
            this.panelOffsetY = y - merchantTop(merchantScreen);
        }

        /**
         * Since 26.4, MerchantScreen moves its own widgets on resize instead of rebuilding the
         * screen, so a button added at init must follow the trade panel itself.
         */
        private void followMerchantPanel() {
            this.setPosition(merchantLeft(this.merchantScreen) + this.panelOffsetX,
                    merchantTop(this.merchantScreen) + this.panelOffsetY);
        }

        private void refreshCycleAvailability() {
            // Keep visible=true: Minecraft stops invoking the inner render hook for invisible widgets,
            // which would permanently prevent a temporarily unavailable button from recovering.
            this.cycleAvailable = AutomationManager.INSTANCE.canCycleTrades(this.merchantScreen.getMenu());
            this.active = this.cycleAvailable;
        }

        @Override
        protected void extractContents(GuiGraphicsExtractor graphics) {
            followMerchantPanel();
            refreshCycleAvailability();
            if (this.cycleAvailable) {
                super.extractContents(graphics);
            }
        }

        @Override
        public void onPress(InputWithModifiers input) {
            refreshCycleAvailability();
            if (this.cycleAvailable) {
                super.onPress(input);
            }
        }
    }

}
