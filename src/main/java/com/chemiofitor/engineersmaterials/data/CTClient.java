package com.chemiofitor.engineersmaterials.data;

import net.createmod.catnip.config.ConfigBase;

public class CTClient extends ConfigBase {

	public final ConfigGroup client = group(0, "client", Comments.client);

    public final ConfigBool overlay = b(true, "enableCardboardArmorOverlay", Comments.overlay);
    
    @Override
    public String getName() {
        return "client";
    }

    private static class Comments {
        static final String client = "Client-only settings - If you're looking for general settings, look inside your worlds serverconfig folder!";
        static final String overlay = "Enable the overlay for the cardboard armor";
    }
}
