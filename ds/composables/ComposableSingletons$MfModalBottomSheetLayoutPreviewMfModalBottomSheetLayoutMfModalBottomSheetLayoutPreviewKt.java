package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreviewKt {
    public static final ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreviewKt INSTANCE = new ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreviewKt();

    /* renamed from: lambda$-1329058076, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f250lambda$1329058076 = ComposableLambdaKt.composableLambdaInstance(-1329058076, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1329058076$lambda$0;
            lambda__1329058076$lambda$0 = ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreviewKt.lambda__1329058076$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1329058076$lambda$0;
        }
    });

    /* renamed from: getLambda$-1329058076$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11690getLambda$1329058076$designSystem_playStoreRelease() {
        return f250lambda$1329058076;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1329058076$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@746L33:MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1329058076, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreviewKt.lambda$-1329058076.<anonymous> (MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview.kt:14)");
            }
            MfModalBottomSheetLayoutKt.MfModalBottomSheetLayoutPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
