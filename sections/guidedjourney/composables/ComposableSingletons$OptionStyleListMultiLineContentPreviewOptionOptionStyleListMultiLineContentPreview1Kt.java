package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1Kt();
    private static Function2<Composer, Integer, Unit> lambda$577977849 = ComposableLambdaKt.composableLambdaInstance(577977849, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_577977849$lambda$0;
            lambda_577977849$lambda$0 = ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1Kt.lambda_577977849$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_577977849$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$577977849$app_playStoreRelease() {
        return lambda$577977849;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_577977849$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@768L40:OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(577977849, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1Kt.lambda$577977849.<anonymous> (OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleListMultiLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
