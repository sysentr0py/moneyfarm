package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1Kt {
    public static final ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1Kt INSTANCE = new ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1Kt();

    /* renamed from: lambda$-1770273482, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f180lambda$1770273482 = ComposableLambdaKt.composableLambdaInstance(-1770273482, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1770273482$lambda$0;
            lambda__1770273482$lambda$0 = ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1Kt.lambda__1770273482$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1770273482$lambda$0;
        }
    });

    /* renamed from: getLambda$-1770273482$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11559getLambda$1770273482$designSystem_playStoreRelease() {
        return f180lambda$1770273482;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1770273482$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@685L29:EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1770273482, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1Kt.lambda$-1770273482.<anonymous> (EmptyStateErrorSmallPreviewEmptyStateEmptyStateErrorSmallPreview1.kt:14)");
            }
            EmptyStateKt.EmptyStateErrorSmallPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
