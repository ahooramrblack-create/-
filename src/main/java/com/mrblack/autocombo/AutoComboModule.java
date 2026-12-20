package com.mrblack.autocombo;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class AutoComboModule extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Ticks between repeated attack attempts.")
        .defaultValue(2).min(1).max(20).sliderMin(1).sliderMax(10).build());

    private final Setting<Boolean> playersOnly = sgGeneral.add(new BoolSetting.Builder()
        .name("players-only")
        .description("Only lock onto player entities.")
        .defaultValue(true).build());

    private final Setting<Boolean> releaseOnMiss = sgGeneral.add(new BoolSetting.Builder()
        .name("release-on-miss")
        .description("Release the lock when you press attack without aiming at an entity.")
        .defaultValue(false).build());

    private Entity target;
    private boolean wasAttackDown;
    private int ticks;

    public AutoComboModule() {
        super(AutoComboAddon.CATEGORY, "auto-combo", "After your first manual hit, repeats attack attempts on the same target.");
    }

    @Override
    public void onActivate() {
        target = null;
        wasAttackDown = false;
        ticks = 0;
    }

    @Override
    public void onDeactivate() {
        target = null;
        wasAttackDown = false;
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.world == null || mc.interactionManager == null) {
            target = null;
            return;
        }

        boolean attackDown = mc.options.attackKey.isPressed();
        if (attackDown && !wasAttackDown) {
            if (mc.crosshairTarget instanceof EntityHitResult hit) {
                Entity candidate = hit.getEntity();
                if (candidate != mc.player && candidate.isAlive()
                    && (!playersOnly.get() || candidate instanceof PlayerEntity)) {
                    target = candidate;
                    ticks = 0;
                }
            } else if (releaseOnMiss.get()) {
                target = null;
            }
        }
        wasAttackDown = attackDown;

        if (target == null) return;
        if (!target.isAlive() || target.isRemoved() || target.getWorld() != mc.world) {
            target = null;
            return;
        }

        if (++ticks >= delay.get()) {
            ticks = 0;
            // Uses the currently selected target; it does not alter Reach or spoof range.
            mc.interactionManager.attackEntity(mc.player, target);
            mc.player.swingHand(Hand.MAIN_HAND);
        }
    }
}
