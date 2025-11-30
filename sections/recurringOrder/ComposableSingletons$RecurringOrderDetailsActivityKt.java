package com.moneyfarm.sections.recurringOrder;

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

/* compiled from: RecurringOrderDetailsActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringOrderDetailsActivityKt {
    public static final ComposableSingletons$RecurringOrderDetailsActivityKt INSTANCE = new ComposableSingletons$RecurringOrderDetailsActivityKt();

    /* renamed from: lambda$-1383001903, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f801lambda$1383001903 = ComposableLambdaKt.composableLambdaInstance(-1383001903, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1383001903$lambda$0;
            lambda__1383001903$lambda$0 = ComposableSingletons$RecurringOrderDetailsActivityKt.lambda__1383001903$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1383001903$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1709165901 = ComposableLambdaKt.composableLambdaInstance(1709165901, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1709165901$lambda$1;
            lambda_1709165901$lambda$1 = ComposableSingletons$RecurringOrderDetailsActivityKt.lambda_1709165901$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1709165901$lambda$1;
        }
    });

    /* renamed from: lambda$-116424166, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f800lambda$116424166 = ComposableLambdaKt.composableLambdaInstance(-116424166, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__116424166$lambda$2;
            lambda__116424166$lambda$2 = ComposableSingletons$RecurringOrderDetailsActivityKt.lambda__116424166$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__116424166$lambda$2;
        }
    });

    /* renamed from: getLambda$-116424166$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20786getLambda$116424166$app_playStoreRelease() {
        return f800lambda$116424166;
    }

    /* renamed from: getLambda$-1383001903$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20787getLambda$1383001903$app_playStoreRelease() {
        return f801lambda$1383001903;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1709165901$app_playStoreRelease() {
        return lambda$1709165901;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__116424166$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@3451L294:RecurringOrderDetailsActivity.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-116424166, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsActivityKt.lambda$-116424166.<anonymous> (RecurringOrderDetailsActivity.kt:91)");
            }
            MfToolbarKt.MfToolbar(f801lambda$1383001903, null, null, false, lambda$1709165901, null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1383001903$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@3535L7,93@3516L87:RecurringOrderDetailsActivity.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1383001903, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsActivityKt.lambda$-1383001903.<anonymous> (RecurringOrderDetailsActivity.kt:93)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14042getInstrumentOrderRecurringOrderTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1709165901$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@3690L15:RecurringOrderDetailsActivity.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1709165901, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderDetailsActivityKt.lambda$1709165901.<anonymous> (RecurringOrderDetailsActivity.kt:96)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
