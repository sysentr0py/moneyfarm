package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreviewKt {
    public static final ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$903627739 = ComposableLambdaKt.composableLambdaInstance(903627739, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_903627739$lambda$0;
            lambda_903627739$lambda$0 = ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreviewKt.lambda_903627739$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_903627739$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$903627739$app_playStoreRelease() {
        return lambda$903627739;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_903627739$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@777L42:OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(903627739, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreviewKt.lambda$903627739.<anonymous> (OptionStyleListTextAndIconContentPreviewOptionOptionStyleListTextAndIconContentPreview.kt:14)");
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
