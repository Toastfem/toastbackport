package io.github.toastfem.toastbackport.mixin;

import io.github.toastfem.toastbackport.ToastBackport;
import net.minecraft.entity.mob.ZombieEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ZombieEntity.class)
public class ZombieEntityMixin {
    @Inject(method = "getDroppedItemId", at = @At("HEAD"), cancellable = true)
    private void replaceZombieDrop(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(ToastBackport.rottenFlesh.id);
    }
}
