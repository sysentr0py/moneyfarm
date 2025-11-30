package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreviewKt {
    public static final ComposableSingletons$InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreviewKt INSTANCE = new ComposableSingletons$InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$955566408 = ComposableLambdaKt.composableLambdaInstance(955566408, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_955566408$lambda$0;
            lambda_955566408$lambda$0 = ComposableSingletons$InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreviewKt.lambda_955566408$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_955566408$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$955566408$app_playStoreRelease() {
        return lambda$955566408;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_955566408$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@747L31:InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreview.kt#52jspe");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(955566408, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreviewKt.lambda$955566408.<anonymous> (InfoSmallCardRowButtonPreviewDefaultGroupInfoSmallCardRowButtonPreview.kt:14)");
            }
            ViewHolderInfoSmallCardKt.InfoSmallCardRowButtonPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
