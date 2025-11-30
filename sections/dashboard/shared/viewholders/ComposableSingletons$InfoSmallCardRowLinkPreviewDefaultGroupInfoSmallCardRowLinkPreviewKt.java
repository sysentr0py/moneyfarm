package com.moneyfarm.sections.dashboard.shared.viewholders;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreviewKt {
    public static final ComposableSingletons$InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreviewKt INSTANCE = new ComposableSingletons$InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$806982856 = ComposableLambdaKt.composableLambdaInstance(806982856, false, new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_806982856$lambda$0;
            lambda_806982856$lambda$0 = ComposableSingletons$InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreviewKt.lambda_806982856$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_806982856$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$806982856$app_playStoreRelease() {
        return lambda$806982856;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_806982856$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@737L29:InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreview.kt#52jspe");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(806982856, i, -1, "com.moneyfarm.sections.dashboard.shared.viewholders.ComposableSingletons$InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreviewKt.lambda$806982856.<anonymous> (InfoSmallCardRowLinkPreviewDefaultGroupInfoSmallCardRowLinkPreview.kt:14)");
            }
            ViewHolderInfoSmallCardKt.InfoSmallCardRowLinkPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
