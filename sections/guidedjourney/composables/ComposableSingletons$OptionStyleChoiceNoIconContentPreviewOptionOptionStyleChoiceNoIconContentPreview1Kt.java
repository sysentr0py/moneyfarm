package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1773740061 = ComposableLambdaKt.composableLambdaInstance(1773740061, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1773740061$lambda$0;
            lambda_1773740061$lambda$0 = ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1Kt.lambda_1773740061$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1773740061$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1773740061$app_playStoreRelease() {
        return lambda$1773740061;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1773740061$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@763L39:OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773740061, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1Kt.lambda$1773740061.<anonymous> (OptionStyleChoiceNoIconContentPreviewOptionOptionStyleChoiceNoIconContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleChoiceNoIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
