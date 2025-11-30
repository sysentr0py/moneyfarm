package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1Kt {
    public static final ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1Kt INSTANCE = new ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1Kt();

    /* renamed from: lambda$-456067194, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f98lambda$456067194 = ComposableLambdaKt.composableLambdaInstance(-456067194, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1Kt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__456067194$lambda$0;
            lambda__456067194$lambda$0 = ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1Kt.lambda__456067194$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__456067194$lambda$0;
        }
    });

    /* renamed from: getLambda$-456067194$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11411getLambda$456067194$designSystem_playStoreRelease() {
        return f98lambda$456067194;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__456067194$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@730L38:ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-456067194, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1Kt.lambda$-456067194.<anonymous> (ActionCardDrawableRightNoClipPreviewActionCardActionCardDrawableRightNoClipPreview1.kt:14)");
            }
            ActionCardKt.ActionCardDrawableRightNoClipPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
