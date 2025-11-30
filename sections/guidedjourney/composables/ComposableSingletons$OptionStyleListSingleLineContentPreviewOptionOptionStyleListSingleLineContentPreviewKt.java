package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreviewKt {
    public static final ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreviewKt INSTANCE = new ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreviewKt();

    /* renamed from: lambda$-728200805, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f549lambda$728200805 = ComposableLambdaKt.composableLambdaInstance(-728200805, false, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__728200805$lambda$0;
            lambda__728200805$lambda$0 = ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreviewKt.lambda__728200805$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__728200805$lambda$0;
        }
    });

    /* renamed from: getLambda$-728200805$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18814getLambda$728200805$app_playStoreRelease() {
        return f549lambda$728200805;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__728200805$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@772L41:OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview.kt#6rgw39");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-728200805, i, -1, "com.moneyfarm.sections.guidedjourney.composables.ComposableSingletons$OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreviewKt.lambda$-728200805.<anonymous> (OptionStyleListSingleLineContentPreviewOptionOptionStyleListSingleLineContentPreview.kt:14)");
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
