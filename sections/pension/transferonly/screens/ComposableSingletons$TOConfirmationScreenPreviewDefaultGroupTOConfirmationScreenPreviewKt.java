package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreviewKt {
    public static final ComposableSingletons$TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreviewKt INSTANCE = new ComposableSingletons$TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreviewKt();

    /* renamed from: lambda$-1751925077, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f715lambda$1751925077 = ComposableLambdaKt.composableLambdaInstance(-1751925077, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1751925077$lambda$0;
            lambda__1751925077$lambda$0 = ComposableSingletons$TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreviewKt.lambda__1751925077$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1751925077$lambda$0;
        }
    });

    /* renamed from: getLambda$-1751925077$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20146getLambda$1751925077$app_playStoreRelease() {
        return f715lambda$1751925077;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1751925077$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@740L30:TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1751925077, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreviewKt.lambda$-1751925077.<anonymous> (TOConfirmationScreenPreviewDefaultGroupTOConfirmationScreenPreview.kt:14)");
            }
            TOConfirmationScreenKt.TOConfirmationScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
