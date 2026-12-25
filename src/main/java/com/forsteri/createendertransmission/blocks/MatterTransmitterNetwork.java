package com.forsteri.createendertransmission.blocks;

import com.forsteri.createendertransmission.blocks.fluidTrasmitter.SerializableSmartFluidTank;
import com.forsteri.createendertransmission.CreateEnderTransmission;
import io.github.fabricators_of_create.porting_lib_ufo.core.util.INBTSerializable;
import io.github.fabricators_of_create.porting_lib_ufo.transfer.item.ItemStackHandler;
import net.minecraft.nbt.CompoundTag;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public enum MatterTransmitterNetwork {
    ITEM(() -> new ItemStackHandler() {
        @Override
        protected void onContentsChanged(int slot) {
            super.onContentsChanged(slot);
            markDirty();
        }
    }),
    FLUID(() -> new SerializableSmartFluidTank(1000, contents -> markDirty()))
    ;

    public final List<Map<String, INBTSerializable<CompoundTag>>> channels;

    public final Supplier<INBTSerializable<CompoundTag>> defaultInv;

    MatterTransmitterNetwork(Supplier<INBTSerializable<CompoundTag>> defaultInv){
        this.channels = new ArrayList<>();
        this.defaultInv = defaultInv;
        for (int i = 0; i < 10; i++) {
            channels.add(new HashMap<>());
        }
    }

    /**
     * Called from the storage callbacks. During SavedData deserialization the global
     * {@link CreateEnderTransmission#savedData} has not been assigned yet; the loaded data is already
     * the current world state in that case, so it is safe to skip markDirty().
     */
    private static void markDirty() {
        if (CreateEnderTransmission.savedData != null)
            CreateEnderTransmission.savedData.setDirty();
    }
}
