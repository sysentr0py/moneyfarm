package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreviewKt {
    public static final ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$300610203 = ComposableLambdaKt.composableLambdaInstance(300610203, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_300610203$lambda$0;
            lambda_300610203$lambda$0 = ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreviewKt.lambda_300610203$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_300610203$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$300610203$app_playStoreRelease() {
        return lambda$300610203;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300610203$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@762L39:OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(300610203, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreviewKt.lambda$300610203.<anonymous> (OptionStyleListTextOnlyContentPreviewOptionOptionStyleListTextOnlyContentPreview.kt:14)");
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
