package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreviewKt {
    public static final ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreviewKt INSTANCE = new ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreviewKt();

    /* renamed from: lambda$-1987698652, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f181lambda$1987698652 = ComposableLambdaKt.composableLambdaInstance(-1987698652, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1987698652$lambda$0;
            lambda__1987698652$lambda$0 = ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreviewKt.lambda__1987698652$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1987698652$lambda$0;
        }
    });

    /* renamed from: getLambda$-1987698652$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11561getLambda$1987698652$designSystem_playStoreRelease() {
        return f181lambda$1987698652;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1987698652$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@724L37:EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1987698652, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreviewKt.lambda$-1987698652.<anonymous> (EmptyStateErrorWithLongTextsPreviewEmptyStateEmptyStateErrorWithLongTextsPreview.kt:14)");
            }
            EmptyStateKt.EmptyStateErrorWithLongTextsPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
