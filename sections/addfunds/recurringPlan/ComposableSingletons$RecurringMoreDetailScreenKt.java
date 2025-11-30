package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: RecurringMoreDetailScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringMoreDetailScreenKt {
    public static final ComposableSingletons$RecurringMoreDetailScreenKt INSTANCE = new ComposableSingletons$RecurringMoreDetailScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1761137450 = ComposableLambdaKt.composableLambdaInstance(1761137450, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringMoreDetailScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1761137450$lambda$0;
            lambda_1761137450$lambda$0 = ComposableSingletons$RecurringMoreDetailScreenKt.lambda_1761137450$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1761137450$lambda$0;
        }
    });

    /* renamed from: lambda$-1764514002, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f487lambda$1764514002 = ComposableLambdaKt.composableLambdaInstance(-1764514002, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringMoreDetailScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1764514002$lambda$1;
            lambda__1764514002$lambda$1 = ComposableSingletons$RecurringMoreDetailScreenKt.lambda__1764514002$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1764514002$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$287748289 = ComposableLambdaKt.composableLambdaInstance(287748289, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringMoreDetailScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_287748289$lambda$2;
            lambda_287748289$lambda$2 = ComposableSingletons$RecurringMoreDetailScreenKt.lambda_287748289$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_287748289$lambda$2;
        }
    });

    /* renamed from: getLambda$-1764514002$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18289getLambda$1764514002$app_playStoreRelease() {
        return f487lambda$1764514002;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1761137450$app_playStoreRelease() {
        return lambda$1761137450;
    }

    public final Function2<Composer, Integer, Unit> getLambda$287748289$app_playStoreRelease() {
        return lambda$287748289;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_287748289$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2853L199:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(287748289, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringMoreDetailScreenKt.lambda$287748289.<anonymous> (RecurringMoreDetailScreen.kt:72)");
            }
            MfToolbarKt.MfToolbar(lambda$1761137450, null, null, false, f487lambda$1764514002, null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1761137450$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@2908L7,73@2889L82:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1761137450, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringMoreDetailScreenKt.lambda$1761137450.<anonymous> (RecurringMoreDetailScreen.kt:73)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16889getRecurringPlanInvestmentsTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1764514002$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3022L15:RecurringMoreDetailScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1764514002, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringMoreDetailScreenKt.lambda$-1764514002.<anonymous> (RecurringMoreDetailScreen.kt:75)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
