/*
  This file is licensed under the MIT License!
  https://github.com/sylvxa/sswaystones/blob/main/LICENSE
*/
package lol.sylvie.sswaystones.util;

import lol.sylvie.sswaystones.Waystones;
import net.fabricmc.fabric.api.permission.v1.PermissionNode;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.entity.player.Player;

public class WaystonePermissions {
    private static PermissionNode<Boolean> permission(String name) {
        return PermissionNode.of(Waystones.id(name));
    }

    public static boolean checkOrLevel(Player player, PermissionNode<Boolean> node, PermissionLevel level) {
        return player.checkPermission(node, player.getPermissionContext().permissionLevel().isEqualOrHigherThan(level));
    }

    public static PermissionNode<Boolean> COMMAND = permission("command");
    public static PermissionNode<Boolean> SHOW_ALL = permission("showall");

    public static PermissionNode<Boolean> MANAGER = permission("manager");
    public static PermissionNode<Boolean> MANAGER_NO_LIMIT = permission("manager/bypass_limit");

    public static PermissionNode<Boolean> CREATE_PLACE = permission("create/place");
    public static PermissionNode<Boolean> CREATE_SERVER = permission("create/server");
    public static PermissionNode<Boolean> CREATE_GLOBAL = permission("create/global");
    public static PermissionNode<Boolean> CREATE_TEAM = permission("create/team");
}
