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

/* compiled from: RecurringPlanUpdatePeriodScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringPlanUpdatePeriodScreenKt {
    public static final ComposableSingletons$RecurringPlanUpdatePeriodScreenKt INSTANCE = new ComposableSingletons$RecurringPlanUpdatePeriodScreenKt();

    /* renamed from: lambda$-57689408, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f495lambda$57689408 = ComposableLambdaKt.composableLambdaInstance(-57689408, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__57689408$lambda$0;
            lambda__57689408$lambda$0 = ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda__57689408$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__57689408$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$476658236 = ComposableLambdaKt.composableLambdaInstance(476658236, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_476658236$lambda$1;
            lambda_476658236$lambda$1 = ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda_476658236$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_476658236$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2012736841 = ComposableLambdaKt.composableLambdaInstance(2012736841, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2012736841$lambda$2;
            lambda_2012736841$lambda$2 = ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda_2012736841$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2012736841$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$644577661 = ComposableLambdaKt.composableLambdaInstance(644577661, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_644577661$lambda$3;
            lambda_644577661$lambda$3 = ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda_644577661$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_644577661$lambda$3;
        }
    });

    /* renamed from: lambda$-1546597338, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f494lambda$1546597338 = ComposableLambdaKt.composableLambdaInstance(-1546597338, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1546597338$lambda$4;
            lambda__1546597338$lambda$4 = ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda__1546597338$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1546597338$lambda$4;
        }
    });

    /* renamed from: getLambda$-1546597338$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18306getLambda$1546597338$app_playStoreRelease() {
        return f494lambda$1546597338;
    }

    /* renamed from: getLambda$-57689408$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18307getLambda$57689408$app_playStoreRelease() {
        return f495lambda$57689408;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2012736841$app_playStoreRelease() {
        return lambda$2012736841;
    }

    public final Function2<Composer, Integer, Unit> getLambda$476658236$app_playStoreRelease() {
        return lambda$476658236;
    }

    public final Function2<Composer, Integer, Unit> getLambda$644577661$app_playStoreRelease() {
        return lambda$644577661;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2012736841$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@3979L218:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2012736841, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda$2012736841.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:104)");
            }
            MfToolbarKt.MfToolbar(f495lambda$57689408, null, null, false, lambda$476658236, null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__57689408$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C105@4038L7,105@4019L85:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-57689408, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda$-57689408.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:105)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16855getRecurringPlanEditScheduleDetailsJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_476658236$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@4163L15:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(476658236, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda$476658236.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:107)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_644577661$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C147@5452L7,147@5433L87:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(644577661, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda$644577661.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:147)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16856getRecurringPlanEditScheduleFrequencyJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1546597338$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C156@5800L7,156@5781L84:RecurringPlanUpdatePeriodScreen.kt#14zc68");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1546597338, i, -1, "com.moneyfarm.sections.addfunds.recurringPlan.ComposableSingletons$RecurringPlanUpdatePeriodScreenKt.lambda$-1546597338.<anonymous> (RecurringPlanUpdatePeriodScreen.kt:156)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16858getRecurringPlanEditSchedulePeriodJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
