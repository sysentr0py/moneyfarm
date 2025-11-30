package com.moneyfarm.sections.recurringOrder;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.trading.NextRecurringPurchaseEstimateEntity;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.sections.recurringOrder.RecurringOrderNextPurchaseEstimateSheetState;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderNextPurchaseEstimateSheet.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt {
    public static final ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt INSTANCE = new ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$1025314488 = ComposableLambdaKt.composableLambdaInstance(1025314488, false, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1025314488$lambda$2;
            lambda_1025314488$lambda$2 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda_1025314488$lambda$2((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1025314488$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1465240607 = ComposableLambdaKt.composableLambdaInstance(1465240607, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1465240607$lambda$3;
            lambda_1465240607$lambda$3 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda_1465240607$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1465240607$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$445771519 = ComposableLambdaKt.composableLambdaInstance(445771519, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_445771519$lambda$4;
            lambda_445771519$lambda$4 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda_445771519$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_445771519$lambda$4;
        }
    });

    /* renamed from: lambda$-413043904, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f811lambda$413043904 = ComposableLambdaKt.composableLambdaInstance(-413043904, false, new Function3() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__413043904$lambda$7;
            lambda__413043904$lambda$7 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda__413043904$lambda$7((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__413043904$lambda$7;
        }
    });

    /* renamed from: lambda$-1545994695, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f810lambda$1545994695 = ComposableLambdaKt.composableLambdaInstance(-1545994695, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1545994695$lambda$8;
            lambda__1545994695$lambda$8 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda__1545994695$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1545994695$lambda$8;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$153134937 = ComposableLambdaKt.composableLambdaInstance(153134937, false, new Function2() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_153134937$lambda$9;
            lambda_153134937$lambda$9 = ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda_153134937$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda_153134937$lambda$9;
        }
    });

    /* renamed from: getLambda$-1545994695$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20803getLambda$1545994695$app_playStoreRelease() {
        return f810lambda$1545994695;
    }

    /* renamed from: getLambda$-413043904$app_playStoreRelease, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m20804getLambda$413043904$app_playStoreRelease() {
        return f811lambda$413043904;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$1025314488$app_playStoreRelease() {
        return lambda$1025314488;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1465240607$app_playStoreRelease() {
        return lambda$1465240607;
    }

    public final Function2<Composer, Integer, Unit> getLambda$153134937$app_playStoreRelease() {
        return lambda$153134937;
    }

    public final Function2<Composer, Integer, Unit> getLambda$445771519$app_playStoreRelease() {
        return lambda$445771519;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_445771519$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@6038L1192:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(445771519, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda$445771519.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:149)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1465240607, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1465240607$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C150@6064L1160:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1465240607, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda$1465240607.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:150)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, lambda$1025314488, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1025314488$lambda$2(ColumnScope BottomSheetContent, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C152@6161L2,151@6097L1117:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BottomSheetContent) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1025314488, i2, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda$1025314488.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:151)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1779714682, "CC(remember):RecurringOrderNextPurchaseEstimateSheet.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda0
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
            RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent(BottomSheetContent, (Function0) rememberedValue, new RecurringOrderNextPurchaseEstimateSheetState(CollectionsKt.listOf((Object[]) new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem[]{new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", false, null, null, 28, null), new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", false, null, null, 28, null), new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", true, new TradingBreakdownSliceTextStyle(true, null, 2, null), null, 16, null), new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", true, null, null, 24, null)}), new NextRecurringPurchaseEstimateEntity.VolatilityReserve(new BigDecimal(String.valueOf(1.4d)), new BigDecimal(String.valueOf(3.126d)))), composer, (i2 & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_153134937$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C180@7362L1000:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153134937, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda$153134937.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:180)");
            }
            SmithersContextKt.SmithersContext(null, f810lambda$1545994695, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1545994695$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C181@7388L968:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1545994695, i, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda$-1545994695.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:181)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, f811lambda$413043904, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__413043904$lambda$7(ColumnScope BottomSheetContent, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C183@7485L2,182@7421L925:RecurringOrderNextPurchaseEstimateSheet.kt#hafpbo");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(BottomSheetContent) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-413043904, i2, -1, "com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt.lambda$-413043904.<anonymous> (RecurringOrderNextPurchaseEstimateSheet.kt:182)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1798198014, "CC(remember):RecurringOrderNextPurchaseEstimateSheet.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.ComposableSingletons$RecurringOrderNextPurchaseEstimateSheetKt$$ExternalSyntheticLambda1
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
            RecurringOrderNextPurchaseEstimateSheetKt.RecurringOrderNextPurchaseEstimateSheetContent(BottomSheetContent, (Function0) rememberedValue, new RecurringOrderNextPurchaseEstimateSheetState(CollectionsKt.listOf((Object[]) new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem[]{new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", false, null, null, 28, null), new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", false, null, null, 28, null), new RecurringOrderNextPurchaseEstimateSheetState.BreakdownItem("asdasd", "90e9je12", true, new TradingBreakdownSliceTextStyle(true, null, 2, null), new TradingBreakdownSliceTextStyle(true, TradingBreakdownSliceTextStyle.Color.Negative))}), null), composer, (i2 & 14) | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
