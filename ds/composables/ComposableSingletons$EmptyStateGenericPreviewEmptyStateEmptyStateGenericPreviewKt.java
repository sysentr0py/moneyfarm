package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreviewKt {
    public static final ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreviewKt INSTANCE = new ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreviewKt();

    /* renamed from: lambda$-1543821084, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f182lambda$1543821084 = ComposableLambdaKt.composableLambdaInstance(-1543821084, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1543821084$lambda$0;
            lambda__1543821084$lambda$0 = ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreviewKt.lambda__1543821084$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1543821084$lambda$0;
        }
    });

    /* renamed from: getLambda$-1543821084$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11562getLambda$1543821084$designSystem_playStoreRelease() {
        return f182lambda$1543821084;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1543821084$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@669L26:EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1543821084, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreviewKt.lambda$-1543821084.<anonymous> (EmptyStateGenericPreviewEmptyStateEmptyStateGenericPreview.kt:14)");
            }
            EmptyStateKt.EmptyStateGenericPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
