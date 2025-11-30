package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreviewKt {
    public static final ComposableSingletons$TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreviewKt INSTANCE = new ComposableSingletons$TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreviewKt();

    /* renamed from: lambda$-1274847893, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f718lambda$1274847893 = ComposableLambdaKt.composableLambdaInstance(-1274847893, false, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1274847893$lambda$0;
            lambda__1274847893$lambda$0 = ComposableSingletons$TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreviewKt.lambda__1274847893$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1274847893$lambda$0;
        }
    });

    /* renamed from: getLambda$-1274847893$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20154getLambda$1274847893$app_playStoreRelease() {
        return f718lambda$1274847893;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1274847893$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@710L24:TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreview.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1274847893, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.ComposableSingletons$TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreviewKt.lambda$-1274847893.<anonymous> (TOPolicyScreenPreviewDefaultGroupTOPolicyScreenPreview.kt:14)");
            }
            TOPolicyScreenKt.TOPolicyScreen_Preview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
