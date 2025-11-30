package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1Kt {
    public static final ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1Kt INSTANCE = new ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1Kt();

    /* renamed from: lambda$-2114809942, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f249lambda$2114809942 = ComposableLambdaKt.composableLambdaInstance(-2114809942, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2114809942$lambda$0;
            lambda__2114809942$lambda$0 = ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1Kt.lambda__2114809942$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2114809942$lambda$0;
        }
    });

    /* renamed from: getLambda$-2114809942$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11688getLambda$2114809942$designSystem_playStoreRelease() {
        return f249lambda$2114809942;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2114809942$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@747L33:MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2114809942, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1Kt.lambda$-2114809942.<anonymous> (MfModalBottomSheetLayoutPreviewMfModalBottomSheetLayoutMfModalBottomSheetLayoutPreview1.kt:14)");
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
