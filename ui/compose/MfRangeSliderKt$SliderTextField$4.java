package com.moneyfarm.ui.compose;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material.TextFieldDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfRangeSlider.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MfRangeSliderKt$SliderTextField$4 implements TextFieldDecorator {
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ TextFieldState $state;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MfRangeSliderKt$SliderTextField$4(TextFieldState textFieldState, MutableInteractionSource mutableInteractionSource) {
        this.$state = textFieldState;
        this.$interactionSource = mutableInteractionSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Decoration$lambda$0(MfRangeSliderKt$SliderTextField$4 mfRangeSliderKt$SliderTextField$4, Function2 function2, int i, Composer composer, int i2) {
        mfRangeSliderKt$SliderTextField$4.Decoration(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.text.input.TextFieldDecorator
    public final void Decoration(final Function2<? super Composer, ? super Integer, Unit> innerTextField, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
        Composer startRestartGroup = composer.startRestartGroup(-1326224572);
        ComposerKt.sourceInformation(startRestartGroup, "C(Decoration)N(innerTextField)213@8628L6,212@8556L119,207@8326L538:MfRangeSlider.kt#b118cj");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(innerTextField) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(this) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1326224572, i2, -1, "com.moneyfarm.ui.compose.SliderTextField.<no name provided>.Decoration (MfRangeSlider.kt:207)");
            }
            composer2 = startRestartGroup;
            TextFieldDefaults.INSTANCE.TextFieldDecorationBox(this.$state.getText().toString(), innerTextField, true, true, VisualTransformation.INSTANCE.getNone(), this.$interactionSource, false, null, null, null, null, null, TextFieldDefaults.INSTANCE.m2601outlinedTextFieldColorsdx8h9Zs(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, 48, CoroutineScheduler.MAX_SUPPORTED_POOL_SIZE), PaddingKt.m1214PaddingValues0680j_4(Dp.m8848constructorimpl(0)), composer2, ((i2 << 3) & b.p) | 224640, 27648, 4032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.MfRangeSliderKt$SliderTextField$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Decoration$lambda$0;
                    Decoration$lambda$0 = MfRangeSliderKt$SliderTextField$4.Decoration$lambda$0(MfRangeSliderKt$SliderTextField$4.this, innerTextField, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Decoration$lambda$0;
                }
            });
        }
    }
}
