package com.netut.sudustrial.client.entity;

import com.netut.sudustrial.fox_girl.entity.FoxGirlVariant;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class FoxGirlRenderState extends LivingEntityRenderState {
    public FoxGirlVariant variant = FoxGirlVariant.CLASSIC;
    public boolean sitting;
}
