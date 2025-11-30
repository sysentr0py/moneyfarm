package com.moneyfarm.sections.pension.landing;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreviewKt {
    public static final ComposableSingletons$CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreviewKt INSTANCE = new ComposableSingletons$CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreviewKt();

    /* renamed from: lambda$-2077129004, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f696lambda$2077129004 = ComposableLambdaKt.composableLambdaInstance(-2077129004, false, new Function2() { // from class: com.moneyfarm.sections.pension.landing.ComposableSingletons$CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2077129004$lambda$0;
            lambda__2077129004$lambda$0 = ComposableSingletons$CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreviewKt.lambda__2077129004$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2077129004$lambda$0;
        }
    });

    /* renamed from: getLambda$-2077129004$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20046getLambda$2077129004$app_playStoreRelease() {
        return f696lambda$2077129004;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2077129004$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@711L29:CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreview.kt#5kgjic");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2077129004, i, -1, "com.moneyfarm.sections.pension.landing.ComposableSingletons$CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreviewKt.lambda$-2077129004.<anonymous> (CreatePensionLandingPreviewDefaultGroupCreatePensionLandingPreview.kt:14)");
            }
            CreatePensionLandingScreenKt.CreatePensionLandingPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
