package com.moneyfarm.sections.pension.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreviewKt {
    public static final ComposableSingletons$FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreviewKt INSTANCE = new ComposableSingletons$FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreviewKt();

    /* renamed from: lambda$-432386780, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f702lambda$432386780 = ComposableLambdaKt.composableLambdaInstance(-432386780, false, new Function2() { // from class: com.moneyfarm.sections.pension.screens.ComposableSingletons$FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__432386780$lambda$0;
            lambda__432386780$lambda$0 = ComposableSingletons$FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreviewKt.lambda__432386780$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__432386780$lambda$0;
        }
    });

    /* renamed from: getLambda$-432386780$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20062getLambda$432386780$app_playStoreRelease() {
        return f702lambda$432386780;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__432386780$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C15@798L42:FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreview.kt#r5id9o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-432386780, i, -1, "com.moneyfarm.sections.pension.screens.ComposableSingletons$FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreviewKt.lambda$-432386780.<anonymous> (FindCheckAndTransferwithoutSippPreviewDefaultGroupFindCheckAndTransferwithoutSippPreview.kt:15)");
            }
            FindCheckAndTransferKt.FindCheckAndTransfer_withoutSipp_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
