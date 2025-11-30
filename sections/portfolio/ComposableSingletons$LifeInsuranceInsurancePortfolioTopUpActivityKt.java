package com.moneyfarm.sections.portfolio;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: LifeInsuranceInsurancePortfolioTopUpActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt {
    public static final ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt INSTANCE = new ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt();
    private static Function2<Composer, Integer, Unit> lambda$1807075659 = ComposableLambdaKt.composableLambdaInstance(1807075659, false, new Function2() { // from class: com.moneyfarm.sections.portfolio.ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1807075659$lambda$0;
            lambda_1807075659$lambda$0 = ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt.lambda_1807075659$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1807075659$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1807075659$app_playStoreRelease() {
        return lambda$1807075659;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1807075659$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C95@3962L15:LifeInsuranceInsurancePortfolioTopUpActivity.kt#6p8zil");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1807075659, i, -1, "com.moneyfarm.sections.portfolio.ComposableSingletons$LifeInsuranceInsurancePortfolioTopUpActivityKt.lambda$1807075659.<anonymous> (LifeInsuranceInsurancePortfolioTopUpActivity.kt:95)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
