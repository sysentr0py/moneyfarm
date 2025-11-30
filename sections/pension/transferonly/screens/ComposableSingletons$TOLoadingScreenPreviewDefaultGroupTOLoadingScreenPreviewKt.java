package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreviewKt {
    public static final ComposableSingletons$TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreviewKt INSTANCE = new ComposableSingletons$TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$794632711 = ComposableLambdaKt.composableLambdaInstance(794632711, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_794632711$lambda$0;
            lambda_794632711$lambda$0 = ComposableSingletons$TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreviewKt.lambda_794632711$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_794632711$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$794632711$app_playStoreRelease() {
        return lambda$794632711;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_794632711$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@715L25:TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(794632711, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreviewKt.lambda$794632711.<anonymous> (TOLoadingScreenPreviewDefaultGroupTOLoadingScreenPreview.kt:14)");
            }
            TOLoadingScreenKt.TOLoadingScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
