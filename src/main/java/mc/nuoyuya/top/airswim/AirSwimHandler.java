package mc.nuoyuya.top.airswim;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public class AirSwimHandler {

    private static boolean wantsToGoUp = false;
    private static boolean wantsToGoDown = false;

    public static void setWantsToGoUp(boolean value) {
        wantsToGoUp = value;
    }

    public static void setWantsToGoDown(boolean value) {
        wantsToGoDown = value;
    }

    public static void handleAirSwim(PlayerEntity player) {
        if (!AirswimConfig.isSwimming()) return;

        // 只在空中游泳
        if (!player.isSubmergedInWater()) {
            // 禁用重力
            player.setNoGravity(true);

            // 设置游泳姿势
            player.setSwimming(true);

            // 处理游泳移动
            handleAirSwimMovement(player);

            // 氧气消耗
            if (AirswimConfig.requireOxygen()) {
                handleOxygenConsumption(player);
            }
        } else {
            // 在水中时恢复重力
            player.setNoGravity(false);
        }
    }

    private static void handleAirSwimMovement(PlayerEntity player) {
        // 获取输入
        float forward = player.forwardSpeed;
        float sideways = player.sidewaysSpeed;

        // 游泳移动速度（比水中稍快）
        float horizontalSpeed = 0.15f;
        float verticalSpeed = 0.1f;

        // 获取视角方向
        Vec3d lookVec = player.getRotationVector();

        // 计算移动方向
        Vec3d movement = new Vec3d(0, 0, 0);

        // 前后移动（基于视角）
        if (forward != 0) {
            Vec3d forwardVec = new Vec3d(lookVec.x, 0, lookVec.z).normalize();
            movement = movement.add(forwardVec.multiply(forward * horizontalSpeed));
        }

        // 左右移动
        if (sideways != 0) {
            // 获取右侧向量（视角方向顺时针旋转90度）
            float yaw = player.getYaw();
            double rightX = Math.cos(Math.toRadians(yaw));
            double rightZ = Math.sin(Math.toRadians(yaw));
            movement = movement.add(new Vec3d(rightX * sideways * horizontalSpeed, 0, rightZ * sideways * horizontalSpeed));
        }

        // 垂直移动
        if (wantsToGoUp) {
            movement = movement.add(0, verticalSpeed, 0);
        }
        if (wantsToGoDown) {
            movement = movement.add(0, -verticalSpeed, 0);
        }

        // 如果没有输入，添加轻微阻尼
        if (forward == 0 && sideways == 0 && !wantsToGoUp && !wantsToGoDown) {
            Vec3d velocity = player.getVelocity();
            player.setVelocity(velocity.multiply(0.9, 0.9, 0.9));
        } else {
            // 应用移动
            Vec3d currentVelocity = player.getVelocity();
            Vec3d newVelocity = currentVelocity.multiply(0.8, 0.8, 0.8).add(movement.multiply(0.2));
            player.setVelocity(newVelocity);

            // 限制最大速度
            double maxSpeed = 0.5;
            if (player.getVelocity().length() > maxSpeed) {
                Vec3d limitedVelocity = player.getVelocity().normalize().multiply(maxSpeed);
                player.setVelocity(limitedVelocity);
            }
        }
    }

    private static void handleOxygenConsumption(PlayerEntity player) {
        int air = player.getAir();

        if (air > -20) {
            // 每秒消耗1点氧气（20 ticks = 1秒）
            if (player.age % 20 == 0) {
                player.setAir(air - 1);
            }

            // 如果氧气耗尽，造成伤害（空气值小于0时）
            if (air <= 0) {
                player.damage(player.getDamageSources().drown(), 2.0F);
            }
        }
    }

    // 当停止空中游泳时调用
    public static void disableAirSwim(PlayerEntity player) {
        player.setNoGravity(false);
    }
}