package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1Kt();

    /* renamed from: lambda$-950583587, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f535lambda$950583587 = ComposableLambdaKt.composableLambdaInstance(-950583587, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__950583587$lambda$0;
            lambda__950583587$lambda$0 = ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1Kt.lambda__950583587$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__950583587$lambda$0;
        }
    });

    /* renamed from: getLambda$-950583587$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18791getLambda$950583587$app_playStoreRelease() {
        return f535lambda$950583587;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__950583587$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@773L41:OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-950583587, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1Kt.lambda$-950583587.<anonymous> (OptionStyleChoiceTextOnlyContentPreviewOptionOptionStyleChoiceTextOnlyContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleChoiceTextOnlyContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
