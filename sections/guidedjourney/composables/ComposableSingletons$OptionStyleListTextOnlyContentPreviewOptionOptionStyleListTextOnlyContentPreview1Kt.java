package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$62151965 = ComposableLambdaKt.composableLambdaInstance(62151965, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_62151965$lambda$0;
            lambda_62151965$lambda$0 = ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1Kt.lambda_62151965$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_62151965$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$62151965$app_playStoreRelease() {
        return lambda$62151965;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_62151965$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@763L39:OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(62151965, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1Kt.lambda$62151965.<anonymous> (OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleListTextOnlyContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
