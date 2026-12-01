package com.addyberry.tinytrinkets.common.entity.projectile;

import com.addyberry.tinytrinkets.core.registry.TTDamageTypes;
import com.addyberry.tinytrinkets.core.registry.TTEntities;
import com.addyberry.tinytrinkets.core.registry.TTItems;
import com.addyberry.tinytrinkets.core.registry.TTSounds;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class ThrownFossilizedEgg extends ThrowableItemProjectile {


    public ThrownFossilizedEgg(Level level, LivingEntity shooter) {
        super(TTEntities.THROWN_FOSSILIZED_EGG.get(), shooter, level);
    }

    public ThrownFossilizedEgg(Level level, double x, double y, double z) {
        super(TTEntities.THROWN_FOSSILIZED_EGG.get(), x, y, z, level);
    }

    public ThrownFossilizedEgg(EntityType<? extends ThrowableItemProjectile> thrownFossilizedEggEntityType, Level level) {
        super(TTEntities.THROWN_FOSSILIZED_EGG.get(), level);
    }


    public void handleEntityEvent(byte id) {
        if (id == 3) {
            for(int i = 0; i < 8; ++i) {
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), this.getX(), this.getY(), this.getZ(), ((double)this.random.nextFloat() - (double)0.5F) * 0.08, ((double)this.random.nextFloat() - (double)0.5F) * 0.08, ((double)this.random.nextFloat() - (double)0.5F) * 0.08);
            }
        }

    }

    protected void onHit(HitResult result) {
        super.onHit(result);
        Level level = level();
        if (!this.level().isClientSide) {
            this.level().broadcastEntityEvent(this, (byte)3);
            level.playSound(null, blockPosition(), TTSounds.FOSSILIZED_EGG_HIT.get(), SoundSource.PLAYERS, 0.5F, 0.9F + level.getRandom().nextFloat() * 0.2F);
            level.addFreshEntity(new ItemEntity(level, getX(), getY(), getZ(), TTItems.FOSSILIZED_EGG.toStack()));
            this.discard();
        }

    }

    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        Level level = level();
        result.getEntity().hurt(TTDamageTypes.getSimpleDamageSource(level, TTDamageTypes.ROCK_HIT), 4F);
    }

    @Override
    protected Item getDefaultItem() {
        return TTItems.FOSSILIZED_EGG.asItem();
    }
}
