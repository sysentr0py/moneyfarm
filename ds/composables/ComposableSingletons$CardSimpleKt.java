package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: CardSimple.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$CardSimpleKt {
    public static final ComposableSingletons$CardSimpleKt INSTANCE = new ComposableSingletons$CardSimpleKt();
    private static Function2<Composer, Integer, Unit> lambda$669296490 = ComposableLambdaKt.composableLambdaInstance(669296490, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_669296490$lambda$2;
            lambda_669296490$lambda$2 = ComposableSingletons$CardSimpleKt.lambda_669296490$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_669296490$lambda$2;
        }
    });

    /* renamed from: lambda$-1245701128, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f155lambda$1245701128 = ComposableLambdaKt.composableLambdaInstance(-1245701128, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1245701128$lambda$3;
            lambda__1245701128$lambda$3 = ComposableSingletons$CardSimpleKt.lambda__1245701128$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1245701128$lambda$3;
        }
    });

    /* renamed from: lambda$-678148744, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f156lambda$678148744 = ComposableLambdaKt.composableLambdaInstance(-678148744, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__678148744$lambda$6;
            lambda__678148744$lambda$6 = ComposableSingletons$CardSimpleKt.lambda__678148744$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__678148744$lambda$6;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1200218246 = ComposableLambdaKt.composableLambdaInstance(1200218246, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1200218246$lambda$7;
            lambda_1200218246$lambda$7 = ComposableSingletons$CardSimpleKt.lambda_1200218246$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1200218246$lambda$7;
        }
    });

    /* renamed from: getLambda$-1245701128$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11520getLambda$1245701128$designSystem_playStoreRelease() {
        return f155lambda$1245701128;
    }

    /* renamed from: getLambda$-678148744$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11521getLambda$678148744$designSystem_playStoreRelease() {
        return f156lambda$678148744;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1200218246$designSystem_playStoreRelease() {
        return lambda$1200218246;
    }

    public final Function2<Composer, Integer, Unit> getLambda$669296490$designSystem_playStoreRelease() {
        return lambda$669296490;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1245701128$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@1379L164:CardSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1245701128, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt.lambda$-1245701128.<anonymous> (CardSimple.kt:47)");
            }
            CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, null, lambda$669296490, composer, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_669296490$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@1531L2,48@1451L82:CardSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(669296490, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt.lambda$669296490.<anonymous> (CardSimple.kt:48)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1051164500, "CC(remember):CardSimple.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Click me", m1221padding3ABfNKs, null, null, null, null, false, false, (Function0) rememberedValue, composer, 100663350, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1200218246$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@1743L164:CardSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1200218246, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt.lambda$1200218246.<anonymous> (CardSimple.kt:61)");
            }
            CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, null, f156lambda$678148744, composer, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__678148744$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@1895L2,62@1815L82:CardSimple.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-678148744, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt.lambda$-678148744.<anonymous> (CardSimple.kt:62)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1134089018, "CC(remember):CardSimple.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$CardSimpleKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Click me", m1221padding3ABfNKs, null, null, null, null, false, false, (Function0) rememberedValue, composer, 100663350, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
