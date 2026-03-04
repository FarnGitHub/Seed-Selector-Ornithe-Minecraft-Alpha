package farn.seed_selector.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import farn.seed_selector.gui.EnterSeedScreen;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(World.class)
public class WorldMixin {

	@Definition(id = "random", field = "Lnet/minecraft/world/World;random:Ljava/util/Random;")
	@Definition(id = "nextInt", method = "Ljava/util/Random;nextInt(I)I")
	@Expression("this.random.nextInt(4) == 0")
	@WrapOperation(method="<init>(Ljava/io/File;Ljava/lang/String;J)V", at = @At("MIXINEXTRAS:EXPRESSION"))
	public boolean test(int randNum, int target, Operation<Boolean> original) {
		byte winterType = EnterSeedScreen.winterMode;
		EnterSeedScreen.winterMode = 0;
		if(winterType >= 1)
			return winterType == 2;
		else
			return original.call(randNum, target);
	}
}
