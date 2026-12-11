package com.lx862.takeaseat;

import net.fabricmc.fabric.api.permission.v1.PermissionNode;

public class SitPermissions {
    public static final PermissionNode<Boolean> RELOAD = PermissionNode.of(TakeASeat.id("reload"));
    public static final PermissionNode<Boolean> SIT = PermissionNode.of(TakeASeat.id("sit"));
}
