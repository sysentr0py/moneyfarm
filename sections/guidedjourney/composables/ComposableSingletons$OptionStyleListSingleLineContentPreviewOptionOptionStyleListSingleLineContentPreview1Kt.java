package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1Kt {
    public static final ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1Kt INSTANCE = new ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1Kt();

    /* renamed from: lambda$-1887865123, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f548lambda$1887865123 = ComposableLambdaKt.composableLambdaInstance(-1887865123, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1887865123$lambda$0;
            lambda__1887865123$lambda$0 = ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1Kt.lambda__1887865123$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1887865123$lambda$0;
        }
    });

    /* renamed from: getLambda$-1887865123$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18812getLambda$1887865123$app_playStoreRelease() {
        return f548lambda$1887865123;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1887865123$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@773L41:OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1887865123, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1Kt.lambda$-1887865123.<anonymous> (OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview1.kt:14)");
            }
            OptionKt.OptionStyleListSingleLineContentPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
