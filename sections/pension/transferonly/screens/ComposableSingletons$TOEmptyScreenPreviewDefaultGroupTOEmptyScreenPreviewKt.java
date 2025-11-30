package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreviewKt {
    public static final ComposableSingletons$TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreviewKt INSTANCE = new ComposableSingletons$TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreviewKt();
    private static Function2<Composer, Integer, Unit> lambda$183753419 = ComposableLambdaKt.composableLambdaInstance(183753419, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_183753419$lambda$0;
            lambda_183753419$lambda$0 = ComposableSingletons$TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreviewKt.lambda_183753419$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_183753419$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$183753419$app_playStoreRelease() {
        return lambda$183753419;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_183753419$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@705L23:TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(183753419, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreviewKt.lambda$183753419.<anonymous> (TOEmptyScreenPreviewDefaultGroupTOEmptyScreenPreview.kt:14)");
            }
            TOEmptyScreenKt.TOEmptyScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
