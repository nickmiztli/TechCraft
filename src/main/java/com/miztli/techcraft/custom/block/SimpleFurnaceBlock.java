package com.miztli.techcraft.custom.block;

import com.miztli.techcraft.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class SimpleFurnaceBlock extends Block {
    public SimpleFurnaceBlock(Properties pProperties) {
        super(pProperties);
    }


    @Override
    public InteractionResult use(BlockState pState, Level pLevel, BlockPos pPos,
                                 Player pPlayer, InteractionHand pHand, BlockHitResult pHit) {


        ItemStack heldItem = pPlayer.getItemInHand(pHand);

        if (heldItem.is(ModItems.PIG_IRON_INGOT.get())) {

            if (pPlayer.getCooldowns().isOnCooldown(heldItem.getItem())) {
                return InteractionResult.FAIL;
            }

            if (pLevel.isClientSide) {
                for (int i = 0; i < 10; i++) {
                    double x = pPos.getX() + 0.5+ pLevel.random.nextDouble() - 0.5;
                    double y = pPos.getY() + 1.0;
                    double z = pPos.getZ() + 0.5+ pLevel.random.nextDouble() - 0.5;

                    pLevel.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0D, 0.05D, 0.0D);
                }
            }else {
                heldItem.shrink(1);
                ItemStack steel = new ItemStack(ModItems.STEEL_INGOT.get());

                if (!pPlayer.addItem(steel)) {
                    pPlayer.drop(steel, false);
                }
                pLevel.playSound(null,pPos, SoundEvents.ANVIL_USE,SoundSource.BLOCKS,1.0F,1.0F + pLevel.random.nextFloat() * 0.2F);

                pPlayer.getCooldowns().addCooldown(heldItem.getItem(), 200);

            }

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.PASS;
    }
}
