package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.Variant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SegmentedControl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$SegmentedControlKt {
    public static final ComposableSingletons$SegmentedControlKt INSTANCE = new ComposableSingletons$SegmentedControlKt();

    /* renamed from: lambda$-928850247, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f308lambda$928850247 = ComposableLambdaKt.composableLambdaInstance(-928850247, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__928850247$lambda$2;
            lambda__928850247$lambda$2 = ComposableSingletons$SegmentedControlKt.lambda__928850247$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__928850247$lambda$2;
        }
    });

    /* renamed from: lambda$-352580833, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f307lambda$352580833 = ComposableLambdaKt.composableLambdaInstance(-352580833, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__352580833$lambda$5;
            lambda__352580833$lambda$5 = ComposableSingletons$SegmentedControlKt.lambda__352580833$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__352580833$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$517255467 = ComposableLambdaKt.composableLambdaInstance(517255467, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_517255467$lambda$8;
            lambda_517255467$lambda$8 = ComposableSingletons$SegmentedControlKt.lambda_517255467$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_517255467$lambda$8;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1527023341 = ComposableLambdaKt.composableLambdaInstance(1527023341, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1527023341$lambda$11;
            lambda_1527023341$lambda$11 = ComposableSingletons$SegmentedControlKt.lambda_1527023341$lambda$11((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1527023341$lambda$11;
        }
    });

    /* renamed from: getLambda$-352580833$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11789getLambda$352580833$designSystem_playStoreRelease() {
        return f307lambda$352580833;
    }

    /* renamed from: getLambda$-928850247$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11790getLambda$928850247$designSystem_playStoreRelease() {
        return f308lambda$928850247;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1527023341$designSystem_playStoreRelease() {
        return lambda$1527023341;
    }

    public final Function2<Composer, Integer, Unit> getLambda$517255467$designSystem_playStoreRelease() {
        return lambda$517255467;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__928850247$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C241@9808L2,237@9639L171:SegmentedControl.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-928850247, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt.lambda$-928850247.<anonymous> (SegmentedControl.kt:237)");
            }
            Variant.Primary primary = Variant.Primary.INSTANCE;
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Segment 1", "Segment 2", "Segment 3"});
            ComposerKt.sourceInformationMarkerStart(composer, 728115931, "CC(remember):SegmentedControl.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__928850247$lambda$2$lambda$1$lambda$0;
                        lambda__928850247$lambda$2$lambda$1$lambda$0 = ComposableSingletons$SegmentedControlKt.lambda__928850247$lambda$2$lambda$1$lambda$0(((Integer) obj).intValue());
                        return lambda__928850247$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SegmentedControlKt.SegmentedControl(primary, listOf, null, 0, (Function1) rememberedValue, composer, 27702, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__928850247$lambda$2$lambda$1$lambda$0(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__352580833$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C254@10158L2,250@9989L171:SegmentedControl.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-352580833, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt.lambda$-352580833.<anonymous> (SegmentedControl.kt:250)");
            }
            Variant.Primary primary = Variant.Primary.INSTANCE;
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Segment 1", "Segment 2", "Segment 3"});
            ComposerKt.sourceInformationMarkerStart(composer, 472241601, "CC(remember):SegmentedControl.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__352580833$lambda$5$lambda$4$lambda$3;
                        lambda__352580833$lambda$5$lambda$4$lambda$3 = ComposableSingletons$SegmentedControlKt.lambda__352580833$lambda$5$lambda$4$lambda$3(((Integer) obj).intValue());
                        return lambda__352580833$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SegmentedControlKt.SegmentedControl(primary, listOf, null, 1, (Function1) rememberedValue, composer, 27702, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__352580833$lambda$5$lambda$4$lambda$3(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_517255467$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C267@10511L2,263@10340L173:SegmentedControl.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(517255467, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt.lambda$517255467.<anonymous> (SegmentedControl.kt:263)");
            }
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Segment 1", "Segment 2", "Segment 3"});
            ComposerKt.sourceInformationMarkerStart(composer, -1133696755, "CC(remember):SegmentedControl.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_517255467$lambda$8$lambda$7$lambda$6;
                        lambda_517255467$lambda$8$lambda$7$lambda$6 = ComposableSingletons$SegmentedControlKt.lambda_517255467$lambda$8$lambda$7$lambda$6(((Integer) obj).intValue());
                        return lambda_517255467$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SegmentedControlKt.SegmentedControl(secondary, listOf, null, 0, (Function1) rememberedValue, composer, 27702, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_517255467$lambda$8$lambda$7$lambda$6(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1527023341$lambda$11(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C280@10865L2,276@10694L173:SegmentedControl.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1527023341, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt.lambda$1527023341.<anonymous> (SegmentedControl.kt:276)");
            }
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Segment 1", "Segment 2", "Segment 3"});
            ComposerKt.sourceInformationMarkerStart(composer, -1409378737, "CC(remember):SegmentedControl.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$SegmentedControlKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1527023341$lambda$11$lambda$10$lambda$9;
                        lambda_1527023341$lambda$11$lambda$10$lambda$9 = ComposableSingletons$SegmentedControlKt.lambda_1527023341$lambda$11$lambda$10$lambda$9(((Integer) obj).intValue());
                        return lambda_1527023341$lambda$11$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SegmentedControlKt.SegmentedControl(secondary, listOf, null, 1, (Function1) rememberedValue, composer, 27702, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1527023341$lambda$11$lambda$10$lambda$9(int i) {
        return Unit.INSTANCE;
    }
}
