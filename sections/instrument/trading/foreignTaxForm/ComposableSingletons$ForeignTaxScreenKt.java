package com.moneyfarm.sections.instrument.trading.foreignTaxForm;

import androidx.compose.foundation.layout.SizeKt;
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
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: ForeignTaxScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$ForeignTaxScreenKt {
    public static final ComposableSingletons$ForeignTaxScreenKt INSTANCE = new ComposableSingletons$ForeignTaxScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1210361642 = ComposableLambdaKt.composableLambdaInstance(1210361642, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ComposableSingletons$ForeignTaxScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1210361642$lambda$0;
            lambda_1210361642$lambda$0 = ComposableSingletons$ForeignTaxScreenKt.lambda_1210361642$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1210361642$lambda$0;
        }
    });

    /* renamed from: lambda$-1046948029, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f655lambda$1046948029 = ComposableLambdaKt.composableLambdaInstance(-1046948029, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.ComposableSingletons$ForeignTaxScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1046948029$lambda$1;
            lambda__1046948029$lambda$1 = ComposableSingletons$ForeignTaxScreenKt.lambda__1046948029$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1046948029$lambda$1;
        }
    });

    /* renamed from: getLambda$-1046948029$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19543getLambda$1046948029$app_playStoreRelease() {
        return f655lambda$1046948029;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1210361642$app_playStoreRelease() {
        return lambda$1210361642;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1046948029$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@2165L7,40@2054L198:ForeignTaxScreen.kt#ptyk5o");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1046948029, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ComposableSingletons$ForeignTaxScreenKt.lambda$-1046948029.<anonymous> (ForeignTaxScreen.kt:40)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13639getDocumentW8benFlowNavigationTitleJxLJQgU(), new MfSParam[0]), fillMaxWidth$default, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1210361642$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@2446L27:ForeignTaxScreen.kt#ptyk5o");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1210361642, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.ComposableSingletons$ForeignTaxScreenKt.lambda$1210361642.<anonymous> (ForeignTaxScreen.kt:47)");
            }
            NavBackButtonKt.NavCloseButtonDefaultIcon(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
