package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$600091547 = ComposableLambdaKt.composableLambdaInstance(600091547, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_600091547$lambda$0;
            lambda_600091547$lambda$0 = ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreviewKt.lambda_600091547$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_600091547$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$600091547$app_playStoreRelease() {
        return lambda$600091547;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_600091547$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@796L45:OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(600091547, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreviewKt.lambda$600091547.<anonymous> (OptionStyleChoiceTitleAndIconContentPreviewOptionOptionStyleChoiceTitleAndIconContentPreview.kt:15)");
            }
            OptionKt.OptionStyleChoiceTitleAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
