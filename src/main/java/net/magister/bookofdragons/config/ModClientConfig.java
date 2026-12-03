package net.magister.bookofdragons.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class ModClientConfig {
    public static final String MOD_ID = "bookofdragons";
    public static me.shedaniel.autoconfig.ConfigHolder<ClientConfig> HOLDER;
    public static ClientConfig SPEC;
    
    public static KeyMapping KEY_OPEN_BOOK;
    public static KeyMapping KEY_WHISTLE;
    public static KeyMapping KEY_RATTLE_STAFF;

    public static void register() {
        AutoConfig.register(ClientConfig.class, GsonConfigSerializer::new);
        HOLDER = AutoConfig.getConfigHolder(ClientConfig.class);
        SPEC = HOLDER.getConfig();
        
        // Register key bindings
        KEY_OPEN_BOOK = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.bookofdragons.open_book",
            GLFW.GLFW_KEY_B,
            "key.categories.bookofdragons"
        ));
        
        KEY_WHISTLE = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.bookofdragons.whistle",
            GLFW.GLFW_KEY_G,
            "key.categories.bookofdragons"
        ));
        
        KEY_RATTLE_STAFF = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.bookofdragons.rattle_staff",
            GLFW.GLFW_KEY_R,
            "key.categories.bookofdragons"
        ));
    }

    @Config(name = "bookofdragons-client")
    public static class ClientConfig implements ConfigData {
        public boolean showDragonNameTags = true;
        public boolean showDragonHealthBar = true;
        public boolean showDragonBondingProgress = true;
        public boolean showDiscoveryNotifications = true;
        public boolean enableRideCameraShake = true;
        public float rideCameraShakeIntensity = 1.0f;
        public boolean enableRideCameraLean = true;
        public float rideCameraLeanIntensity = 1.0f;
        public boolean enableParticleEffects = true;
        public boolean enableCustomDragonModels = true;
        public boolean enableCustomAnimations = true;
        public int guiScale = 0; // 0 = auto
        public boolean showAdvancedTooltips = false;
        public boolean enableDebugOverlay = false;
    }
}