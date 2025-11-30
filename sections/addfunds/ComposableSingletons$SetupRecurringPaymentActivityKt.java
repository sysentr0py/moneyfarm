package com.moneyfarm.sections.addfunds;

import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SetupRecurringPaymentActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$SetupRecurringPaymentActivityKt {
    public static final ComposableSingletons$SetupRecurringPaymentActivityKt INSTANCE = new ComposableSingletons$SetupRecurringPaymentActivityKt();

    /* renamed from: lambda$-304980473, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f470lambda$304980473 = ComposableLambdaKt.composableLambdaInstance(-304980473, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__304980473$lambda$0;
            lambda__304980473$lambda$0 = ComposableSingletons$SetupRecurringPaymentActivityKt.lambda__304980473$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__304980473$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1296771795 = ComposableLambdaKt.composableLambdaInstance(1296771795, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1296771795$lambda$1;
            lambda_1296771795$lambda$1 = ComposableSingletons$SetupRecurringPaymentActivityKt.lambda_1296771795$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1296771795$lambda$1;
        }
    });

    /* renamed from: lambda$-1581746813, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f468lambda$1581746813 = ComposableLambdaKt.composableLambdaInstance(-1581746813, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1581746813$lambda$2;
            lambda__1581746813$lambda$2 = ComposableSingletons$SetupRecurringPaymentActivityKt.lambda__1581746813$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1581746813$lambda$2;
        }
    });

    /* renamed from: lambda$-1712194928, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f469lambda$1712194928 = ComposableLambdaKt.composableLambdaInstance(-1712194928, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1712194928$lambda$3;
            lambda__1712194928$lambda$3 = ComposableSingletons$SetupRecurringPaymentActivityKt.lambda__1712194928$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1712194928$lambda$3;
        }
    });

    /* renamed from: getLambda$-1581746813$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18186getLambda$1581746813$app_playStoreRelease() {
        return f468lambda$1581746813;
    }

    /* renamed from: getLambda$-1712194928$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18187getLambda$1712194928$app_playStoreRelease() {
        return f469lambda$1712194928;
    }

    /* renamed from: getLambda$-304980473$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18188getLambda$304980473$app_playStoreRelease() {
        return f470lambda$304980473;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1296771795$app_playStoreRelease() {
        return lambda$1296771795;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1712194928$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@1864L695:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1712194928, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt.lambda$-1712194928.<anonymous> (SetupRecurringPaymentActivity.kt:51)");
            }
            MfToolbarKt.MfToolbar(f470lambda$304980473, null, null, false, f468lambda$1581746813, null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__304980473$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@1972L7,53@1953L78:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-304980473, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt.lambda$-304980473.<anonymous> (SetupRecurringPaymentActivity.kt:53)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15534getPortfolioAutoPaymentTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1581746813$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2154L341:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1581746813, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt.lambda$-1581746813.<anonymous> (SetupRecurringPaymentActivity.kt:56)");
            }
            NavBackButtonKt.NavBackButton(null, lambda$1296771795, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1296771795$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@2270L74,57@2210L247:SetupRecurringPaymentActivity.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1296771795, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentActivityKt.lambda$1296771795.<anonymous> (SetupRecurringPaymentActivity.kt:57)");
            }
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
