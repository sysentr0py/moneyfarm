package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$1781630161 = ComposableLambdaKt.composableLambdaInstance(1781630161, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1781630161$lambda$0;
            lambda_1781630161$lambda$0 = ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1Kt.lambda_1781630161$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1781630161$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1781630161$app_playStoreRelease() {
        return lambda$1781630161;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1781630161$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@778L42:OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1781630161, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1Kt.lambda$1781630161.<anonymous> (OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleListTextAndIconContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
