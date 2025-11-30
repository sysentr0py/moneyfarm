package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreview.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreviewKt {
    public static final ComposableSingletons$FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreviewKt INSTANCE = new ComposableSingletons$FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreviewKt();

    /* renamed from: lambda$-1463519364, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f457lambda$1463519364 = ComposableLambdaKt.composableLambdaInstance(-1463519364, false, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreviewKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1463519364$lambda$0;
            lambda__1463519364$lambda$0 = ComposableSingletons$FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreviewKt.lambda__1463519364$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1463519364$lambda$0;
        }
    });

    /* renamed from: getLambda$-1463519364$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18061getLambda$1463519364$app_playStoreRelease() {
        return f457lambda$1463519364;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1463519364$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C14@761L33:FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreview.kt#13vzuu");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463519364, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreviewKt.lambda$-1463519364.<anonymous> (FundingDetailsMenuScreenPreviewDefaultGroupFundingDetailsMenuScreenPreview.kt:14)");
            }
            FundingDetailsMenuScreenKt.FundingDetailsMenuScreenPreview(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
