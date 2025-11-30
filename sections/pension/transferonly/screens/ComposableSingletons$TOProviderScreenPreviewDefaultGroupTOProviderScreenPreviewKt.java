package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TOProviderScreenPreviewDefaultGroupTOProviderScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOProviderScreenPreviewDefaultGroupTOProviderScreenPreviewKt {
    public static final ComposableSingletons$TOProviderScreenPreviewDefaultGroupTOProviderScreenPreviewKt INSTANCE = new ComposableSingletons$TOProviderScreenPreviewDefaultGroupTOProviderScreenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$1252757675 = ComposableLambdaKt.composableLambdaInstance(1252757675, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOProviderScreenPreviewDefaultGroupTOProviderScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1252757675$lambda$0;
            lambda_1252757675$lambda$0 = ComposableSingletons$TOProviderScreenPreviewDefaultGroupTOProviderScreenPreviewKt.lambda_1252757675$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1252757675$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1252757675$app_playStoreRelease() {
        return lambda$1252757675;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1252757675$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@720L26:TOProviderScreenPreviewDefaultGroupTOProviderScreenPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1252757675, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOProviderScreenPreviewDefaultGroupTOProviderScreenPreviewKt.lambda$1252757675.<anonymous> (TOProviderScreenPreviewDefaultGroupTOProviderScreenPreview.kt:14)");
            }
            TOProviderScreenKt.TOProviderScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
