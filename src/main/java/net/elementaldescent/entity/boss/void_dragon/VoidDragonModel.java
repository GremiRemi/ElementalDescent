package net.elementaldescent.entity.boss.void_dragon;

import com.geckolib.model.DefaultedEntityGeoModel;
import net.elementaldescent.ElementalDescent;
import net.minecraft.resources.Identifier;

public class VoidDragonModel extends DefaultedEntityGeoModel<VoidDragon> {
    public VoidDragonModel() {
        // Looks in geo/entity/, animations/entity/ and textures/entity/ for "void_dragon"
        super(Identifier.fromNamespaceAndPath(ElementalDescent.MOD_ID, "void_dragon"));
    }
}