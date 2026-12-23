package com.forsteri.createendertransmission;

import com.forsteri.createendertransmission.blocks.MatterWorldSavedData;
import com.forsteri.createendertransmission.entry.TransmissionBlockEntities;
import com.forsteri.createendertransmission.entry.TransmissionBlocks;
import com.forsteri.createendertransmission.entry.TransmissionLang;
import com.forsteri.createendertransmission.entry.TransmissionPackets;
import com.simibubi.create.foundation.data.CreateRegistrate;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;

public class CreateEnderTransmission implements ModInitializer {

    public static final String MOD_ID = "createendertransmission";

    public static MatterWorldSavedData savedData = null;

    @Override
    public void onInitialize() {
        TransmissionBlocks.register();
        TransmissionBlockEntities.register();
        TransmissionPackets.registerPackets();
        TransmissionLang.register();

        REGISTRATE.register();

        ServerLifecycleEvents.SERVER_STARTED.register(server -> savedData = MatterWorldSavedData.load(server));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> savedData = null);
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> savedData = MatterWorldSavedData.load(server));
    }

    public static CreateRegistrate registrate() {
        return REGISTRATE;
    }

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(CreateEnderTransmission.MOD_ID);
}
