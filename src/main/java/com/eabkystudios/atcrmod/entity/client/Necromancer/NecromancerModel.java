package com.eabkystudios.atcrmod.entity.client.Necromancer;

import com.eabkystudios.atcrmod.AgainstTheCreepingRot;
import com.eabkystudios.atcrmod.entity.custom.NecromancerEntity;
import com.geckolib.model.DefaultedEntityGeoModel;
import net.minecraft.resources.Identifier;

public class NecromancerModel extends DefaultedEntityGeoModel<NecromancerEntity> {
    public NecromancerModel() {
        super(Identifier.fromNamespaceAndPath(AgainstTheCreepingRot.MODID, "necromancer"));
    }
}
