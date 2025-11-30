package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1Kt {
    public static final ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1Kt();

    /* renamed from: lambda$-689710734, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f97lambda$689710734 = ComposableLambdaKt.composableLambdaInstance(-689710734, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__689710734$lambda$0;
            lambda__689710734$lambda$0 = ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1Kt.lambda__689710734$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__689710734$lambda$0;
        }
    });

    /* renamed from: getLambda$-689710734$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11410getLambda$689710734$designSystem_playStoreRelease() {
        return f97lambda$689710734;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__689710734$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@695L31:ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-689710734, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1Kt.lambda$-689710734.<anonymous> (ActionCardDrawableLeftPreviewActionCardActionCardDrawableLeftPreview1.kt:14)");
            }
            ActionCardKt.ActionCardDrawableLeftPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
