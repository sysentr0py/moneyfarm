package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: FundingDetailsMenuScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FundingDetailsMenuScreenKt {
    public static final ComposableSingletons$FundingDetailsMenuScreenKt INSTANCE = new ComposableSingletons$FundingDetailsMenuScreenKt();

    /* renamed from: lambda$-32341368, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f456lambda$32341368 = ComposableLambdaKt.composableLambdaInstance(-32341368, false, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsMenuScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__32341368$lambda$0;
            lambda__32341368$lambda$0 = ComposableSingletons$FundingDetailsMenuScreenKt.lambda__32341368$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__32341368$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$826954664 = ComposableLambdaKt.composableLambdaInstance(826954664, false, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsMenuScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_826954664$lambda$1;
            lambda_826954664$lambda$1 = ComposableSingletons$FundingDetailsMenuScreenKt.lambda_826954664$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_826954664$lambda$1;
        }
    });

    /* renamed from: getLambda$-32341368$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18060getLambda$32341368$app_playStoreRelease() {
        return f456lambda$32341368;
    }

    public final Function2<Composer, Integer, Unit> getLambda$826954664$app_playStoreRelease() {
        return lambda$826954664;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_826954664$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3201L62:FundingDetailsMenuScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(826954664, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsMenuScreenKt.lambda$826954664.<anonymous> (FundingDetailsMenuScreen.kt:81)");
            }
            SmithersContextKt.SmithersContext(null, f456lambda$32341368, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__32341368$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C82@3227L30:FundingDetailsMenuScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-32341368, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.ComposableSingletons$FundingDetailsMenuScreenKt.lambda$-32341368.<anonymous> (FundingDetailsMenuScreen.kt:82)");
            }
            FundingDetailsMenuScreenKt.FundingDetailsMenuScreen(null, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
