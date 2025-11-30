package com.moneyfarm.core.strings;

import androidx.compose.material.SurfaceKt;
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
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SmithersContext.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SmithersContextKt {
    public static final ComposableSingletons$SmithersContextKt INSTANCE = new ComposableSingletons$SmithersContextKt();

    /* renamed from: lambda$-1612854034, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f93lambda$1612854034 = ComposableLambdaKt.composableLambdaInstance(-1612854034, false, new Function2() { // from class: com.moneyfarm.core.strings.ComposableSingletons$SmithersContextKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1612854034$lambda$0;
            lambda__1612854034$lambda$0 = ComposableSingletons$SmithersContextKt.lambda__1612854034$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1612854034$lambda$0;
        }
    });

    /* renamed from: lambda$-1163049814, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f92lambda$1163049814 = ComposableLambdaKt.composableLambdaInstance(-1163049814, false, new Function2() { // from class: com.moneyfarm.core.strings.ComposableSingletons$SmithersContextKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1163049814$lambda$1;
            lambda__1163049814$lambda$1 = ComposableSingletons$SmithersContextKt.lambda__1163049814$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1163049814$lambda$1;
        }
    });

    /* renamed from: lambda$-493117558, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f94lambda$493117558 = ComposableLambdaKt.composableLambdaInstance(-493117558, false, new Function2() { // from class: com.moneyfarm.core.strings.ComposableSingletons$SmithersContextKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__493117558$lambda$2;
            lambda__493117558$lambda$2 = ComposableSingletons$SmithersContextKt.lambda__493117558$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__493117558$lambda$2;
        }
    });

    /* renamed from: getLambda$-1163049814$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10994getLambda$1163049814$app_playStoreRelease() {
        return f92lambda$1163049814;
    }

    /* renamed from: getLambda$-1612854034$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10995getLambda$1612854034$app_playStoreRelease() {
        return f93lambda$1612854034;
    }

    /* renamed from: getLambda$-493117558$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m10996getLambda$493117558$app_playStoreRelease() {
        return f94lambda$493117558;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__493117558$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@1827L169:SmithersContext.kt#n0ovyg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-493117558, i, -1, "com.moneyfarm.core.strings.ComposableSingletons$SmithersContextKt.lambda$-493117558.<anonymous> (SmithersContext.kt:56)");
            }
            SmithersContextKt.SmithersContext(null, f92lambda$1163049814, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1163049814$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@1853L137:SmithersContext.kt#n0ovyg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1163049814, i, -1, "com.moneyfarm.core.strings.ComposableSingletons$SmithersContextKt.lambda$-1163049814.<anonymous> (SmithersContext.kt:57)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f93lambda$1612854034, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1612854034$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@1894L7,58@1875L105:SmithersContext.kt#n0ovyg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1612854034, i, -1, "com.moneyfarm.core.strings.ComposableSingletons$SmithersContextKt.lambda$-1612854034.<anonymous> (SmithersContext.kt:58)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2626Text4IGK_g(((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15028getPortfolioAssetsInstrumentCertificateKeyDocumentLabelJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
