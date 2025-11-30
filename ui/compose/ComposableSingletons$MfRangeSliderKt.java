package com.moneyfarm.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* compiled from: MfRangeSlider.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$MfRangeSliderKt {
    public static final ComposableSingletons$MfRangeSliderKt INSTANCE = new ComposableSingletons$MfRangeSliderKt();

    /* renamed from: lambda$-1461777380, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f868lambda$1461777380 = ComposableLambdaKt.composableLambdaInstance(-1461777380, false, new Function2() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$MfRangeSliderKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1461777380$lambda$6;
            lambda__1461777380$lambda$6 = ComposableSingletons$MfRangeSliderKt.lambda__1461777380$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1461777380$lambda$6;
        }
    });

    /* renamed from: getLambda$-1461777380$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21317getLambda$1461777380$app_playStoreRelease() {
        return f868lambda$1461777380;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1461777380$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C228@9105L14,228@9143L15,228@9160L2,228@9052L110:MfRangeSlider.kt#b118cj");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1461777380, i, -1, "com.moneyfarm.ui.compose.ComposableSingletons$MfRangeSliderKt.lambda$-1461777380.<anonymous> (MfRangeSlider.kt:228)");
            }
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(0.0f, 100.0f);
            ComposerKt.sourceInformationMarkerStart(composer, -313754358, "CC(remember):MfRangeSlider.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$MfRangeSliderKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String lambda__1461777380$lambda$6$lambda$1$lambda$0;
                        lambda__1461777380$lambda$6$lambda$1$lambda$0 = ComposableSingletons$MfRangeSliderKt.lambda__1461777380$lambda$6$lambda$1$lambda$0(((Float) obj).floatValue());
                        return lambda__1461777380$lambda$6$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -313753141, "CC(remember):MfRangeSlider.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$MfRangeSliderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String lambda__1461777380$lambda$6$lambda$3$lambda$2;
                        lambda__1461777380$lambda$6$lambda$3$lambda$2 = ComposableSingletons$MfRangeSliderKt.lambda__1461777380$lambda$6$lambda$3$lambda$2(((Float) obj).floatValue());
                        return lambda__1461777380$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -313752610, "CC(remember):MfRangeSlider.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ui.compose.ComposableSingletons$MfRangeSliderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1461777380$lambda$6$lambda$5$lambda$4;
                        lambda__1461777380$lambda$6$lambda$5$lambda$4 = ComposableSingletons$MfRangeSliderKt.lambda__1461777380$lambda$6$lambda$5$lambda$4((ClosedFloatingPointRange) obj);
                        return lambda__1461777380$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfRangeSliderKt.MfRangeSlider(null, rangeTo, null, function1, function12, (Function1) rememberedValue3, composer, 224256, 5);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__1461777380$lambda$6$lambda$1$lambda$0(float f) {
        return f + "%";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String lambda__1461777380$lambda$6$lambda$3$lambda$2(float f) {
        return f + "%+";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1461777380$lambda$6$lambda$5$lambda$4(ClosedFloatingPointRange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
