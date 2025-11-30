package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingUpdateRecurringPaymentSheetState;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingUpdateRecurringPaymentSheetFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt {
    public static final ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt INSTANCE = new ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt();

    /* renamed from: lambda$-405408576, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f685lambda$405408576 = ComposableLambdaKt.composableLambdaInstance(-405408576, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__405408576$lambda$6;
            lambda__405408576$lambda$6 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__405408576$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__405408576$lambda$6;
        }
    });

    /* renamed from: lambda$-336280096, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f684lambda$336280096 = ComposableLambdaKt.composableLambdaInstance(-336280096, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__336280096$lambda$7;
            lambda__336280096$lambda$7 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__336280096$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__336280096$lambda$7;
        }
    });

    /* renamed from: lambda$-1394721893, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f683lambda$1394721893 = ComposableLambdaKt.composableLambdaInstance(-1394721893, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1394721893$lambda$14;
            lambda__1394721893$lambda$14 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__1394721893$lambda$14((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1394721893$lambda$14;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$613237947 = ComposableLambdaKt.composableLambdaInstance(613237947, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_613237947$lambda$15;
            lambda_613237947$lambda$15 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda_613237947$lambda$15((Composer) obj, ((Integer) obj2).intValue());
            return lambda_613237947$lambda$15;
        }
    });

    /* renamed from: getLambda$-1394721893$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19769getLambda$1394721893$app_playStoreRelease() {
        return f683lambda$1394721893;
    }

    /* renamed from: getLambda$-336280096$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19770getLambda$336280096$app_playStoreRelease() {
        return f684lambda$336280096;
    }

    /* renamed from: getLambda$-405408576$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19771getLambda$405408576$app_playStoreRelease() {
        return f685lambda$405408576;
    }

    public final Function2<Composer, Integer, Unit> getLambda$613237947$app_playStoreRelease() {
        return lambda$613237947;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__336280096$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C263@11689L675:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-336280096, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda$-336280096.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:263)");
            }
            SmithersContextKt.SmithersContext(null, f685lambda$405408576, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__405408576$lambda$6(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C274@12314L2,275@12330L2,276@12346L2,264@11715L643:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-405408576, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda$-405408576.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:264)");
            }
            BigDecimal valueOf = BigDecimal.valueOf(69420.123d);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal TEN = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN, "TEN");
            BigDecimal TEN2 = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN2, "TEN");
            InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash cash = new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash("aaa", TEN2, 2);
            BigDecimal valueOf2 = BigDecimal.valueOf(23);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            InstrumentTradingUpdateRecurringPaymentSheetState instrumentTradingUpdateRecurringPaymentSheetState = new InstrumentTradingUpdateRecurringPaymentSheetState(valueOf, null, TEN, new InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs(cash, valueOf2));
            ComposerKt.sourceInformationMarkerStart(composer, 1244401890, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__405408576$lambda$6$lambda$1$lambda$0;
                        lambda__405408576$lambda$6$lambda$1$lambda$0 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__405408576$lambda$6$lambda$1$lambda$0((String) obj);
                        return lambda__405408576$lambda$6$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1244402402, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__405408576$lambda$6$lambda$3$lambda$2;
                        lambda__405408576$lambda$6$lambda$3$lambda$2 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__405408576$lambda$6$lambda$3$lambda$2((InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs) obj);
                        return lambda__405408576$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1244402914, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContent(instrumentTradingUpdateRecurringPaymentSheetState, function1, function12, (Function0) rememberedValue3, null, composer, 3504, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__405408576$lambda$6$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__405408576$lambda$6$lambda$3$lambda$2(InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_613237947$lambda$15(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C284@12499L1382:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(613237947, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda$613237947.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:284)");
            }
            SmithersContextKt.SmithersContext(null, f683lambda$1394721893, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1394721893$lambda$14(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C310@13831L2,311@13847L2,312@13863L2,285@12525L1350:InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1394721893, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda$-1394721893.<anonymous> (InstrumentTradingUpdateRecurringPaymentSheetFragment.kt:285)");
            }
            BigDecimal valueOf = BigDecimal.valueOf(69420.123d);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal TEN = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN, "TEN");
            BigDecimal TEN2 = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN2, "TEN");
            List listOf = CollectionsKt.listOf((Object[]) new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment[]{new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.DirectDebit("aaa", TEN, 2, "sad", new BankAccountEntity.ITBankAccountEntity(null, "qdasd", "aa", BankAccountEntity.Status.Valid, "ddq", null)), new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash("bbb", TEN2, null)});
            BigDecimal TEN3 = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN3, "TEN");
            BigDecimal TEN4 = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN4, "TEN");
            InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash cash = new InstrumentTradingUpdateRecurringPaymentSheetState.ExistingPayment.Cash("bbb", TEN4, 3);
            BigDecimal valueOf2 = BigDecimal.valueOf(23);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
            InstrumentTradingUpdateRecurringPaymentSheetState instrumentTradingUpdateRecurringPaymentSheetState = new InstrumentTradingUpdateRecurringPaymentSheetState(valueOf, listOf, TEN3, new InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs(cash, valueOf2));
            ComposerKt.sourceInformationMarkerStart(composer, -297900707, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1394721893$lambda$14$lambda$9$lambda$8;
                        lambda__1394721893$lambda$14$lambda$9$lambda$8 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__1394721893$lambda$14$lambda$9$lambda$8((String) obj);
                        return lambda__1394721893$lambda$14$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -297900195, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1394721893$lambda$14$lambda$11$lambda$10;
                        lambda__1394721893$lambda$14$lambda$11$lambda$10 = ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.lambda__1394721893$lambda$14$lambda$11$lambda$10((InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs) obj);
                        return lambda__1394721893$lambda$14$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -297899683, "CC(remember):InstrumentTradingUpdateRecurringPaymentSheetFragment.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingUpdateRecurringPaymentSheetFragmentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentTradingUpdateRecurringPaymentSheetFragmentKt.InstrumentTradingUpdateRecurringPaymentSheetContent(instrumentTradingUpdateRecurringPaymentSheetState, function1, function12, (Function0) rememberedValue3, null, composer, 3504, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1394721893$lambda$14$lambda$9$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1394721893$lambda$14$lambda$11$lambda$10(InstrumentTradingUpdateRecurringPaymentSheetState.UpdatePaymentSpecs it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
