package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: Banner.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$BannerKt {
    public static final ComposableSingletons$BannerKt INSTANCE = new ComposableSingletons$BannerKt();

    /* renamed from: lambda$-1150631893, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f142lambda$1150631893 = ComposableLambdaKt.composableLambdaInstance(-1150631893, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BannerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1150631893$lambda$0;
            lambda__1150631893$lambda$0 = ComposableSingletons$BannerKt.lambda__1150631893$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1150631893$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$448234555 = ComposableLambdaKt.composableLambdaInstance(448234555, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BannerKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_448234555$lambda$1;
            lambda_448234555$lambda$1 = ComposableSingletons$BannerKt.lambda_448234555$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_448234555$lambda$1;
        }
    });

    /* renamed from: lambda$-39577309, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f143lambda$39577309 = ComposableLambdaKt.composableLambdaInstance(-39577309, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BannerKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__39577309$lambda$2;
            lambda__39577309$lambda$2 = ComposableSingletons$BannerKt.lambda__39577309$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__39577309$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1450352947 = ComposableLambdaKt.composableLambdaInstance(1450352947, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BannerKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1450352947$lambda$3;
            lambda_1450352947$lambda$3 = ComposableSingletons$BannerKt.lambda_1450352947$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1450352947$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1143044936 = ComposableLambdaKt.composableLambdaInstance(1143044936, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BannerKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1143044936$lambda$4;
            lambda_1143044936$lambda$4 = ComposableSingletons$BannerKt.lambda_1143044936$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1143044936$lambda$4;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$86242616 = ComposableLambdaKt.composableLambdaInstance(86242616, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BannerKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_86242616$lambda$5;
            lambda_86242616$lambda$5 = ComposableSingletons$BannerKt.lambda_86242616$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda_86242616$lambda$5;
        }
    });

    /* renamed from: getLambda$-1150631893$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11491getLambda$1150631893$designSystem_playStoreRelease() {
        return f142lambda$1150631893;
    }

    /* renamed from: getLambda$-39577309$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11492getLambda$39577309$designSystem_playStoreRelease() {
        return f143lambda$39577309;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1143044936$designSystem_playStoreRelease() {
        return lambda$1143044936;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1450352947$designSystem_playStoreRelease() {
        return lambda$1450352947;
    }

    public final Function2<Composer, Integer, Unit> getLambda$448234555$designSystem_playStoreRelease() {
        return lambda$448234555;
    }

    public final Function2<Composer, Integer, Unit> getLambda$86242616$designSystem_playStoreRelease() {
        return lambda$86242616;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1150631893$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C114@3468L21:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1150631893, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BannerKt.lambda$-1150631893.<anonymous> (Banner.kt:114)");
            }
            BannerKt.BannerButtonContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_448234555$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@3896L33:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(448234555, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BannerKt.lambda$448234555.<anonymous> (Banner.kt:133)");
            }
            BannerKt.BannerIllustrationButtonContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__39577309$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@4240L19:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-39577309, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BannerKt.lambda$-39577309.<anonymous> (Banner.kt:151)");
            }
            BannerKt.BannerLinkContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1450352947$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C170@4660L31:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1450352947, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BannerKt.lambda$1450352947.<anonymous> (Banner.kt:170)");
            }
            BannerKt.BannerIllustrationLinkContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1143044936$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C187@4944L20:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1143044936, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BannerKt.lambda$1143044936.<anonymous> (Banner.kt:187)");
            }
            BannerKt.BannerNoCtaContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_86242616$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C205@5307L32:Banner.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(86242616, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BannerKt.lambda$86242616.<anonymous> (Banner.kt:205)");
            }
            BannerKt.BannerIllustrationNoCtaContent(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
