package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$702193201 = ComposableLambdaKt.composableLambdaInstance(702193201, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_702193201$lambda$0;
            lambda_702193201$lambda$0 = ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1Kt.lambda_702193201$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_702193201$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$702193201$app_playStoreRelease() {
        return lambda$702193201;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_702193201$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@778L42:OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(702193201, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1Kt.lambda$702193201.<anonymous> (OptionStyleGridTextAndIconContentPreviewOptionOptionStyleGridTextAndIconContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleGridTextAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
