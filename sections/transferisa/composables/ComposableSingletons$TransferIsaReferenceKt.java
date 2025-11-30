package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaReference.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComposableSingletons$TransferIsaReferenceKt {
    public static final ComposableSingletons$TransferIsaReferenceKt INSTANCE = new ComposableSingletons$TransferIsaReferenceKt();

    /* renamed from: lambda$-1304432195, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f837lambda$1304432195 = ComposableLambdaKt.composableLambdaInstance(-1304432195, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferenceKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1304432195$lambda$4;
            lambda__1304432195$lambda$4 = ComposableSingletons$TransferIsaReferenceKt.lambda__1304432195$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1304432195$lambda$4;
        }
    });

    /* renamed from: lambda$-257819775, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f838lambda$257819775 = ComposableLambdaKt.composableLambdaInstance(-257819775, false, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferenceKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__257819775$lambda$5;
            lambda__257819775$lambda$5 = ComposableSingletons$TransferIsaReferenceKt.lambda__257819775$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__257819775$lambda$5;
        }
    });

    /* renamed from: getLambda$-1304432195$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20999getLambda$1304432195$app_playStoreRelease() {
        return f837lambda$1304432195;
    }

    /* renamed from: getLambda$-257819775$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21000getLambda$257819775$app_playStoreRelease() {
        return f838lambda$257819775;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__257819775$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@3616L193:TransferIsaReference.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-257819775, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferenceKt.lambda$-257819775.<anonymous> (TransferIsaReference.kt:98)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f837lambda$1304432195, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1304432195$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C101@3750L2,102@3783L2,99@3638L161:TransferIsaReference.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1304432195, i, -1, "com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferenceKt.lambda$-1304432195.<anonymous> (TransferIsaReference.kt:99)");
            }
            TransferIsaReferenceUiState transferIsaReferenceContent = TransferIsaReferenceKt.transferIsaReferenceContent();
            ComposerKt.sourceInformationMarkerStart(composer, 571115071, "CC(remember):TransferIsaReference.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferenceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1304432195$lambda$4$lambda$1$lambda$0;
                        lambda__1304432195$lambda$4$lambda$1$lambda$0 = ComposableSingletons$TransferIsaReferenceKt.lambda__1304432195$lambda$4$lambda$1$lambda$0((String) obj);
                        return lambda__1304432195$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 571116127, "CC(remember):TransferIsaReference.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferisa.composables.ComposableSingletons$TransferIsaReferenceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TransferIsaReferenceKt.TransferIsaReference(transferIsaReferenceContent, function1, (Function0) rememberedValue2, null, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1304432195$lambda$4$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
