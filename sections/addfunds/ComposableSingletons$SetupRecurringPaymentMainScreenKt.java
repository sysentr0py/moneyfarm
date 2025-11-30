package com.moneyfarm.sections.addfunds;

import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SetupRecurringPaymentMainScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$SetupRecurringPaymentMainScreenKt {
    public static final ComposableSingletons$SetupRecurringPaymentMainScreenKt INSTANCE = new ComposableSingletons$SetupRecurringPaymentMainScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$352149399 = ComposableLambdaKt.composableLambdaInstance(352149399, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_352149399$lambda$9;
            lambda_352149399$lambda$9 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_352149399$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda_352149399$lambda$9;
        }
    });

    /* renamed from: lambda$-1823853229, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f471lambda$1823853229 = ComposableLambdaKt.composableLambdaInstance(-1823853229, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1823853229$lambda$10;
            lambda__1823853229$lambda$10 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda__1823853229$lambda$10((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1823853229$lambda$10;
        }
    });

    /* renamed from: lambda$-208535501, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f473lambda$208535501 = ComposableLambdaKt.composableLambdaInstance(-208535501, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__208535501$lambda$11;
            lambda__208535501$lambda$11 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda__208535501$lambda$11((Composer) obj, ((Integer) obj2).intValue());
            return lambda__208535501$lambda$11;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1290776188 = ComposableLambdaKt.composableLambdaInstance(1290776188, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1290776188$lambda$20;
            lambda_1290776188$lambda$20 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_1290776188$lambda$20((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1290776188$lambda$20;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1051640632 = ComposableLambdaKt.composableLambdaInstance(1051640632, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1051640632$lambda$21;
            lambda_1051640632$lambda$21 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_1051640632$lambda$21((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1051640632$lambda$21;
        }
    });

    /* renamed from: lambda$-1976842728, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f472lambda$1976842728 = ComposableLambdaKt.composableLambdaInstance(-1976842728, false, new Function2() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1976842728$lambda$22;
            lambda__1976842728$lambda$22 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda__1976842728$lambda$22((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1976842728$lambda$22;
        }
    });

    /* renamed from: getLambda$-1823853229$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18194getLambda$1823853229$app_playStoreRelease() {
        return f471lambda$1823853229;
    }

    /* renamed from: getLambda$-1976842728$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18195getLambda$1976842728$app_playStoreRelease() {
        return f472lambda$1976842728;
    }

    /* renamed from: getLambda$-208535501$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18196getLambda$208535501$app_playStoreRelease() {
        return f473lambda$208535501;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1051640632$app_playStoreRelease() {
        return lambda$1051640632;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1290776188$app_playStoreRelease() {
        return lambda$1290776188;
    }

    public final Function2<Composer, Integer, Unit> getLambda$352149399$app_playStoreRelease() {
        return lambda$352149399;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__208535501$lambda$11(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C284@10702L1086:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-208535501, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda$-208535501.<anonymous> (SetupRecurringPaymentMainScreen.kt:284)");
            }
            SmithersContextKt.SmithersContext(null, f471lambda$1823853229, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1823853229$lambda$10(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C285@10732L1046:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1823853229, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda$-1823853229.<anonymous> (SetupRecurringPaymentMainScreen.kt:285)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$352149399, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_352149399$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C301@11624L7,302@11672L2,303@11696L2,304@11720L2,305@11744L2,286@10758L1006:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(352149399, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda$352149399.<anonymous> (SetupRecurringPaymentMainScreen.kt:286)");
            }
            PlatformEntity platformEntity = PlatformEntity.IT;
            String formatOrdinals = MfStringUtils.INSTANCE.formatOrdinals(12);
            ArrayList arrayList = new ArrayList(5);
            for (int i2 = 0; i2 < 5; i2++) {
                arrayList.add(new SetupRecurringPaymentScreenState.Source.DirectDebit(String.valueOf(i2), "Bank " + i2));
            }
            SetupRecurringPaymentScreenState setupRecurringPaymentScreenState = new SetupRecurringPaymentScreenState(platformEntity, formatOrdinals, 1, CollectionsKt.plus((Collection<? extends SetupRecurringPaymentScreenState.Source.Cash>) arrayList, SetupRecurringPaymentScreenState.Source.Cash.INSTANCE), SetupRecurringPaymentScreenState.SourceId.Cash.INSTANCE, null, true);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(composer, -886814119, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -886813351, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_352149399$lambda$9$lambda$4$lambda$3;
                        lambda_352149399$lambda$9$lambda$4$lambda$3 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_352149399$lambda$9$lambda$4$lambda$3((SetupRecurringPaymentScreenState.Source) obj);
                        return lambda_352149399$lambda$9$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -886812583, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_352149399$lambda$9$lambda$6$lambda$5;
                        lambda_352149399$lambda$9$lambda$6$lambda$5 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_352149399$lambda$9$lambda$6$lambda$5(((Integer) obj).intValue());
                        return lambda_352149399$lambda$9$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -886811815, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent(setupRecurringPaymentScreenState, smithersContext, function0, function1, function12, (Function0) rememberedValue4, null, composer, 224640, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_352149399$lambda$9$lambda$4$lambda$3(SetupRecurringPaymentScreenState.Source it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_352149399$lambda$9$lambda$6$lambda$5(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1976842728$lambda$22(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C317@11944L973:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1976842728, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda$-1976842728.<anonymous> (SetupRecurringPaymentMainScreen.kt:317)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1051640632, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1051640632$lambda$21(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C318@11974L933:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1051640632, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda$1051640632.<anonymous> (SetupRecurringPaymentMainScreen.kt:318)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1290776188, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1290776188$lambda$20(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C331@12753L7,332@12801L2,333@12825L2,334@12849L2,335@12873L2,319@12000L893:SetupRecurringPaymentMainScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1290776188, i, -1, "com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda$1290776188.<anonymous> (SetupRecurringPaymentMainScreen.kt:319)");
            }
            SetupRecurringPaymentScreenState setupRecurringPaymentScreenState = new SetupRecurringPaymentScreenState(PlatformEntity.IT, MfStringUtils.INSTANCE.formatOrdinals(12), 1, CollectionsKt.listOf(SetupRecurringPaymentScreenState.Source.NewBankAccount.INSTANCE), SetupRecurringPaymentScreenState.SourceId.NewBankAccount.INSTANCE, SetupRecurringPaymentScreenState.Alert.FirstPaymentNextMonth, false);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(composer, -809605666, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -809604898, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1290776188$lambda$20$lambda$15$lambda$14;
                        lambda_1290776188$lambda$20$lambda$15$lambda$14 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_1290776188$lambda$20$lambda$15$lambda$14((SetupRecurringPaymentScreenState.Source) obj);
                        return lambda_1290776188$lambda$20$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -809604130, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_1290776188$lambda$20$lambda$17$lambda$16;
                        lambda_1290776188$lambda$20$lambda$17$lambda$16 = ComposableSingletons$SetupRecurringPaymentMainScreenKt.lambda_1290776188$lambda$20$lambda$17$lambda$16(((Integer) obj).intValue());
                        return lambda_1290776188$lambda$20$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -809603362, "CC(remember):SetupRecurringPaymentMainScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.addfunds.ComposableSingletons$SetupRecurringPaymentMainScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SetupRecurringPaymentMainScreenKt.SetupRecurringPaymentMainScreenContent(setupRecurringPaymentScreenState, smithersContext, function0, function1, function12, (Function0) rememberedValue4, null, composer, 224640, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1290776188$lambda$20$lambda$15$lambda$14(SetupRecurringPaymentScreenState.Source it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1290776188$lambda$20$lambda$17$lambda$16(int i) {
        return Unit.INSTANCE;
    }
}
