package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreviewKt {
    public static final ComposableSingletons$EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreviewKt INSTANCE = new ComposableSingletons$EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreviewKt();

    /* renamed from: lambda$-1378048988, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f185lambda$1378048988 = ComposableLambdaKt.composableLambdaInstance(-1378048988, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1378048988$lambda$0;
            lambda__1378048988$lambda$0 = ComposableSingletons$EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreviewKt.lambda__1378048988$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1378048988$lambda$0;
        }
    });

    /* renamed from: getLambda$-1378048988$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11567getLambda$1378048988$designSystem_playStoreRelease() {
        return f185lambda$1378048988;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1378048988$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@664L25:EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1378048988, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreviewKt.lambda$-1378048988.<anonymous> (EmptyStateNoIconPreviewEmptyStateEmptyStateNoIconPreview.kt:14)");
            }
            EmptyStateKt.EmptyStateNoIconPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
