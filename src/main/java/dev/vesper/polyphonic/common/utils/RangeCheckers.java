package dev.vesper.polyphonic.common.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class RangeCheckers {

	public static boolean withinRange(Vec3 checkedPos, int range){
		Player player = Minecraft.getInstance().player;
		return withinRange(BlockPos.containing(checkedPos.x, checkedPos.y, checkedPos.z), player, range);
	}

	public static boolean withinRange(Vec3 checkedPos, Player player, int range){
		return withinRange(BlockPos.containing(checkedPos.x, checkedPos.y, checkedPos.z), player, range);
	}

	public static boolean withinRange(BlockPos checkedPos, int range){
		Player player = Minecraft.getInstance().player;
		return withinRange(checkedPos, player, range);
	}

	public static boolean withinRange(BlockPos checkedPos, Player player, int range){
		BlockPos playerPos = player.blockPosition();
		int rainX = checkedPos.getX();
		int rainZ = checkedPos.getZ();
		return Mth.abs(rainX - playerPos.getX()) <= range || Mth.abs(rainZ - playerPos.getZ()) <= range;
	}
}
