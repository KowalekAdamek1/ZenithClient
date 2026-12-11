package pl.zenith.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    public void add(Module m) { modules.add(m); }
    public List<Module> all() { return List.copyOf(modules); }
    public List<Module> in(Module.Category c) { return modules.stream().filter(m -> m.category() == c).toList(); }
    public void tick(MinecraftClient client) {
        // Module hooks are intentionally separate; visual UI toggles are wired first.
    }
    public void registerDefaults() {
        // Combat
        add(new Module("Aim Assist", "Aim helper / configuration pending", Module.Category.COMBAT));
        add(new Module("Auto Clicker", "Click automation / configuration pending", Module.Category.COMBAT));
        add(new Module("Hit Sounds", "Custom hit feedback", Module.Category.COMBAT));
        add(new Module("Target HUD", "Target information overlay", Module.Category.COMBAT));
        add(new Module("CPS Counter", "Clicks-per-second display", Module.Category.COMBAT));
        add(new Module("Reach Display", "Interaction distance display", Module.Category.COMBAT));
        // Movement
        add(new Module("Toggle Sprint", "Keeps sprint preference enabled", Module.Category.MOVEMENT));
        add(new Module("Speed", "Movement profile / implementation pending", Module.Category.MOVEMENT));
        add(new Module("Step", "Step assist / implementation pending", Module.Category.MOVEMENT));
        add(new Module("Timer", "Tick-rate profile / implementation pending", Module.Category.MOVEMENT));
        add(new Module("Safe Walk", "Edge sneak assistance", Module.Category.MOVEMENT));
        // Render
        add(new Module("Fullbright", "Brightness override / implementation pending", Module.Category.RENDER));
        add(new Module("ESP", "Entity outline / implementation pending", Module.Category.RENDER));
        add(new Module("Tracers", "Entity direction lines / implementation pending", Module.Category.RENDER));
        add(new Module("Nametags", "Enhanced name labels", Module.Category.RENDER));
        add(new Module("Block Overlay", "Block highlight customization", Module.Category.RENDER));
        add(new Module("HUD Editor", "On-screen widget layout", Module.Category.RENDER));
        // Player
        add(new Module("Nuker", "Area mining / implementation pending", Module.Category.PLAYER));
        add(new Module("Scaffold", "Block placement helper / implementation pending", Module.Category.PLAYER));
        add(new Module("Fast Break", "Mining assistance / implementation pending", Module.Category.PLAYER));
        add(new Module("Auto Tool", "Selects a suitable hotbar tool", Module.Category.PLAYER));
        add(new Module("Inventory Move", "Inventory movement profile", Module.Category.PLAYER));
        // Misc
        add(new Module("Keystrokes", "Movement key display", Module.Category.MISC));
        add(new Module("FPS Counter", "Frames-per-second display", Module.Category.MISC));
        add(new Module("Ping Display", "Network latency display", Module.Category.MISC));
        add(new Module("Armor HUD", "Equipped armor display", Module.Category.MISC));
        add(new Module("Coordinates", "Player position display", Module.Category.MISC));
    }
}
