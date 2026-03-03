package org.sandwich;

import net.minecraft.server.level.ServerPlayer;

public class sandwichmaker extends Block implements EntityBlock {

    public sandwichmaker(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new sandwichmakerEntity(pos, state);
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
                                 Player player, InteractionHand hand,
                                 BlockHitResult hit) {

        if (!level.isClientSide) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof sandwichmakerEntity) {
                NetworkHooks.openScreen((ServerPlayer) player,
                        (sandwichmakerEntity) blockEntity,
                        pos);
            }
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}