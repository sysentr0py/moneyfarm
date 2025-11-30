package com.moneyfarm.sections.instrument.corporateactions;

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
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: CorporateActionDetailsActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsActivityKt {
    public static final ComposableSingletons$CorporateActionDetailsActivityKt INSTANCE = new ComposableSingletons$CorporateActionDetailsActivityKt();

    /* renamed from: lambda$-1287465459, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f596lambda$1287465459 = ComposableLambdaKt.composableLambdaInstance(-1287465459, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1287465459$lambda$0;
            lambda__1287465459$lambda$0 = ComposableSingletons$CorporateActionDetailsActivityKt.lambda__1287465459$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1287465459$lambda$0;
        }
    });

    /* renamed from: lambda$-1917668335, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f597lambda$1917668335 = ComposableLambdaKt.composableLambdaInstance(-1917668335, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsActivityKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1917668335$lambda$1;
            lambda__1917668335$lambda$1 = ComposableSingletons$CorporateActionDetailsActivityKt.lambda__1917668335$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1917668335$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$631424838 = ComposableLambdaKt.composableLambdaInstance(631424838, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsActivityKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_631424838$lambda$2;
            lambda_631424838$lambda$2 = ComposableSingletons$CorporateActionDetailsActivityKt.lambda_631424838$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_631424838$lambda$2;
        }
    });

    /* renamed from: getLambda$-1287465459$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19026getLambda$1287465459$app_playStoreRelease() {
        return f596lambda$1287465459;
    }

    /* renamed from: getLambda$-1917668335$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19027getLambda$1917668335$app_playStoreRelease() {
        return f597lambda$1917668335;
    }

    public final Function2<Composer, Integer, Unit> getLambda$631424838$app_playStoreRelease() {
        return lambda$631424838;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1287465459$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@4265L7,109@4210L164:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1287465459, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsActivityKt.lambda$-1287465459.<anonymous> (CorporateActionDetailsActivity.kt:109)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15209getPortfolioAssetsInstrumentEventsCalendarDetailTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1917668335$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C114@4461L15:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1917668335, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsActivityKt.lambda$-1917668335.<anonymous> (CorporateActionDetailsActivity.kt:114)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_631424838$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@5487L7,131@5338L230:CorporateActionDetailsActivity.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(631424838, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsActivityKt.lambda$631424838.<anonymous> (CorporateActionDetailsActivity.kt:131)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("customer-support");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            UniconKt.m12227UniconfWhpE4E(icon, ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
