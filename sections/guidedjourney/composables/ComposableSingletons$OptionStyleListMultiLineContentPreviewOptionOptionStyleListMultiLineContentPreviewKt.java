package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreviewKt();

    /* renamed from: lambda$-949238437, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f544lambda$949238437 = ComposableLambdaKt.composableLambdaInstance(-949238437, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__949238437$lambda$0;
            lambda__949238437$lambda$0 = ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreviewKt.lambda__949238437$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__949238437$lambda$0;
        }
    });

    /* renamed from: getLambda$-949238437$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18806getLambda$949238437$app_playStoreRelease() {
        return f544lambda$949238437;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__949238437$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@767L40:OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-949238437, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreviewKt.lambda$-949238437.<anonymous> (OptionStyleListMultiLineContentPreviewOptionOptionStyleListMultiLineContentPreview.kt:14)");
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
