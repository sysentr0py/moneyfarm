package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentTradingUiState;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingInputTypeUI;
import com.moneyfarm.sections.instrument.trading.model.MarketAlertModel;
import com.moneyfarm.ui.InputNumericField;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailTradingScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentDetailTradingScreenKt {
    public static final ComposableSingletons$InstrumentDetailTradingScreenKt INSTANCE = new ComposableSingletons$InstrumentDetailTradingScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$2078131614 = ComposableLambdaKt.composableLambdaInstance(2078131614, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2078131614$lambda$0;
            lambda_2078131614$lambda$0 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_2078131614$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2078131614$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$676366292 = ComposableLambdaKt.composableLambdaInstance(676366292, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_676366292$lambda$25;
            lambda_676366292$lambda$25 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_676366292$lambda$25((Composer) obj, ((Integer) obj2).intValue());
            return lambda_676366292$lambda$25;
        }
    });

    /* renamed from: lambda$-862404364, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f671lambda$862404364 = ComposableLambdaKt.composableLambdaInstance(-862404364, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__862404364$lambda$26;
            lambda__862404364$lambda$26 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__862404364$lambda$26((Composer) obj, ((Integer) obj2).intValue());
            return lambda__862404364$lambda$26;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$300789233 = ComposableLambdaKt.composableLambdaInstance(300789233, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_300789233$lambda$51;
            lambda_300789233$lambda$51 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_300789233$lambda$51((Composer) obj, ((Integer) obj2).intValue());
            return lambda_300789233$lambda$51;
        }
    });

    /* renamed from: lambda$-1029873455, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f660lambda$1029873455 = ComposableLambdaKt.composableLambdaInstance(-1029873455, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1029873455$lambda$52;
            lambda__1029873455$lambda$52 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1029873455$lambda$52((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1029873455$lambda$52;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$977093544 = ComposableLambdaKt.composableLambdaInstance(977093544, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_977093544$lambda$77;
            lambda_977093544$lambda$77 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_977093544$lambda$77((Composer) obj, ((Integer) obj2).intValue());
            return lambda_977093544$lambda$77;
        }
    });

    /* renamed from: lambda$-900510072, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f672lambda$900510072 = ComposableLambdaKt.composableLambdaInstance(-900510072, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__900510072$lambda$78;
            lambda__900510072$lambda$78 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__900510072$lambda$78((Composer) obj, ((Integer) obj2).intValue());
            return lambda__900510072$lambda$78;
        }
    });

    /* renamed from: lambda$-1214306733, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f662lambda$1214306733 = ComposableLambdaKt.composableLambdaInstance(-1214306733, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1214306733$lambda$103;
            lambda__1214306733$lambda$103 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1214306733$lambda$103((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1214306733$lambda$103;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2061191475 = ComposableLambdaKt.composableLambdaInstance(2061191475, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_2061191475$lambda$104;
            lambda_2061191475$lambda$104 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_2061191475$lambda$104((Composer) obj, ((Integer) obj2).intValue());
            return lambda_2061191475$lambda$104;
        }
    });

    /* renamed from: lambda$-2005944281, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f668lambda$2005944281 = ComposableLambdaKt.composableLambdaInstance(-2005944281, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2005944281$lambda$107;
            lambda__2005944281$lambda$107 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__2005944281$lambda$107((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2005944281$lambda$107;
        }
    });

    /* renamed from: lambda$-731299065, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f670lambda$731299065 = ComposableLambdaKt.composableLambdaInstance(-731299065, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__731299065$lambda$108;
            lambda__731299065$lambda$108 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__731299065$lambda$108((Composer) obj, ((Integer) obj2).intValue());
            return lambda__731299065$lambda$108;
        }
    });

    /* renamed from: lambda$-1788247251, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f666lambda$1788247251 = ComposableLambdaKt.composableLambdaInstance(-1788247251, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda22
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1788247251$lambda$111;
            lambda__1788247251$lambda$111 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1788247251$lambda$111((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1788247251$lambda$111;
        }
    });

    /* renamed from: lambda$-695731123, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f669lambda$695731123 = ComposableLambdaKt.composableLambdaInstance(-695731123, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda33
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__695731123$lambda$112;
            lambda__695731123$lambda$112 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__695731123$lambda$112((Composer) obj, ((Integer) obj2).intValue());
            return lambda__695731123$lambda$112;
        }
    });

    /* renamed from: lambda$-1153310027, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f661lambda$1153310027 = ComposableLambdaKt.composableLambdaInstance(-1153310027, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda44
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1153310027$lambda$117;
            lambda__1153310027$lambda$117 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1153310027$lambda$117((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1153310027$lambda$117;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1546531953 = ComposableLambdaKt.composableLambdaInstance(1546531953, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda55
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1546531953$lambda$118;
            lambda_1546531953$lambda$118 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_1546531953$lambda$118((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1546531953$lambda$118;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1054793553 = ComposableLambdaKt.composableLambdaInstance(1054793553, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda66
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1054793553$lambda$119;
            lambda_1054793553$lambda$119 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_1054793553$lambda$119((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1054793553$lambda$119;
        }
    });

    /* renamed from: lambda$-1691093023, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f665lambda$1691093023 = ComposableLambdaKt.composableLambdaInstance(-1691093023, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda74
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1691093023$lambda$124;
            lambda__1691093023$lambda$124 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1691093023$lambda$124((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1691093023$lambda$124;
        }
    });

    /* renamed from: lambda$-1303197027, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f663lambda$1303197027 = ComposableLambdaKt.composableLambdaInstance(-1303197027, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda75
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1303197027$lambda$125;
            lambda__1303197027$lambda$125 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1303197027$lambda$125((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1303197027$lambda$125;
        }
    });

    /* renamed from: lambda$-1417396867, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f664lambda$1417396867 = ComposableLambdaKt.composableLambdaInstance(-1417396867, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda76
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1417396867$lambda$126;
            lambda__1417396867$lambda$126 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1417396867$lambda$126((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1417396867$lambda$126;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$55875701 = ComposableLambdaKt.composableLambdaInstance(55875701, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_55875701$lambda$129;
            lambda_55875701$lambda$129 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_55875701$lambda$129((Composer) obj, ((Integer) obj2).intValue());
            return lambda_55875701$lambda$129;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1137125425 = ComposableLambdaKt.composableLambdaInstance(1137125425, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1137125425$lambda$130;
            lambda_1137125425$lambda$130 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_1137125425$lambda$130((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1137125425$lambda$130;
        }
    });

    /* renamed from: lambda$-1874836719, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f667lambda$1874836719 = ComposableLambdaKt.composableLambdaInstance(-1874836719, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1874836719$lambda$131;
            lambda__1874836719$lambda$131 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1874836719$lambda$131((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1874836719$lambda$131;
        }
    });

    /* renamed from: getLambda$-1029873455$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19618getLambda$1029873455$app_playStoreRelease() {
        return f660lambda$1029873455;
    }

    /* renamed from: getLambda$-1153310027$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19619getLambda$1153310027$app_playStoreRelease() {
        return f661lambda$1153310027;
    }

    /* renamed from: getLambda$-1214306733$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19620getLambda$1214306733$app_playStoreRelease() {
        return f662lambda$1214306733;
    }

    /* renamed from: getLambda$-1303197027$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19621getLambda$1303197027$app_playStoreRelease() {
        return f663lambda$1303197027;
    }

    /* renamed from: getLambda$-1417396867$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19622getLambda$1417396867$app_playStoreRelease() {
        return f664lambda$1417396867;
    }

    /* renamed from: getLambda$-1691093023$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19623getLambda$1691093023$app_playStoreRelease() {
        return f665lambda$1691093023;
    }

    /* renamed from: getLambda$-1788247251$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19624getLambda$1788247251$app_playStoreRelease() {
        return f666lambda$1788247251;
    }

    /* renamed from: getLambda$-1874836719$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19625getLambda$1874836719$app_playStoreRelease() {
        return f667lambda$1874836719;
    }

    /* renamed from: getLambda$-2005944281$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19626getLambda$2005944281$app_playStoreRelease() {
        return f668lambda$2005944281;
    }

    /* renamed from: getLambda$-695731123$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19627getLambda$695731123$app_playStoreRelease() {
        return f669lambda$695731123;
    }

    /* renamed from: getLambda$-731299065$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19628getLambda$731299065$app_playStoreRelease() {
        return f670lambda$731299065;
    }

    /* renamed from: getLambda$-862404364$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19629getLambda$862404364$app_playStoreRelease() {
        return f671lambda$862404364;
    }

    /* renamed from: getLambda$-900510072$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19630getLambda$900510072$app_playStoreRelease() {
        return f672lambda$900510072;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1054793553$app_playStoreRelease() {
        return lambda$1054793553;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1137125425$app_playStoreRelease() {
        return lambda$1137125425;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1546531953$app_playStoreRelease() {
        return lambda$1546531953;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2061191475$app_playStoreRelease() {
        return lambda$2061191475;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2078131614$app_playStoreRelease() {
        return lambda$2078131614;
    }

    public final Function2<Composer, Integer, Unit> getLambda$300789233$app_playStoreRelease() {
        return lambda$300789233;
    }

    public final Function2<Composer, Integer, Unit> getLambda$55875701$app_playStoreRelease() {
        return lambda$55875701;
    }

    public final Function2<Composer, Integer, Unit> getLambda$676366292$app_playStoreRelease() {
        return lambda$676366292;
    }

    public final Function2<Composer, Integer, Unit> getLambda$977093544$app_playStoreRelease() {
        return lambda$977093544;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2078131614$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C234@10929L15:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2078131614, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$2078131614.<anonymous> (InstrumentDetailTradingScreen.kt:234)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__862404364$lambda$26(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C415@17898L1251:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-862404364, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-862404364.<anonymous> (InstrumentDetailTradingScreen.kt:415)");
            }
            SmithersContextKt.SmithersContext(null, lambda$676366292, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_676366292$lambda$25(Composer composer, int i) {
        InstrumentTradingUiState instrumentTradingUiState;
        InstrumentTradingUiState instrumentTradingUiState2;
        ComposerKt.sourceInformation(composer, "C433@18678L2,434@18716L2,435@18755L2,436@18792L2,437@18832L2,438@18878L2,439@18926L2,440@18969L2,441@19013L2,442@19054L2,444@19123L2,443@19088L2,432@18598L541:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(676366292, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$676366292.<anonymous> (InstrumentDetailTradingScreen.kt:416)");
            }
            instrumentTradingUiState = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("Market", true);
            instrumentTradingUiState2 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState copy$default = InstrumentTradingUiState.copy$default(instrumentTradingUiState, toolbarState, null, new MarketAlertModel(AlertStyle.Info.INSTANCE, "Market alert text", "Market alert message"), null, null, InstrumentTradingUiState.SegmentTradingMode.copy$default(instrumentTradingUiState2.getSegmentTradingMode(), InstrumentTradingInputTypeUI.Unit, null, true, 2, null), null, null, null, null, null, null, null, null, false, null, false, 131034, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1447969366, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda30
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
            ComposerKt.sourceInformationMarkerStart(composer, 1447970582, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_676366292$lambda$25$lambda$4$lambda$3;
                        lambda_676366292$lambda$25$lambda$4$lambda$3 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_676366292$lambda$25$lambda$4$lambda$3((InstrumentTradingInputTypeUI) obj);
                        return lambda_676366292$lambda$25$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447971830, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_676366292$lambda$25$lambda$6$lambda$5;
                        lambda_676366292$lambda$25$lambda$6$lambda$5 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_676366292$lambda$25$lambda$6$lambda$5((BigDecimal) obj);
                        return lambda_676366292$lambda$25$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447973014, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_676366292$lambda$25$lambda$8$lambda$7;
                        lambda_676366292$lambda$25$lambda$8$lambda$7 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_676366292$lambda$25$lambda$8$lambda$7((BigDecimal) obj);
                        return lambda_676366292$lambda$25$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function13 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447974294, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_676366292$lambda$25$lambda$10$lambda$9;
                        lambda_676366292$lambda$25$lambda$10$lambda$9 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_676366292$lambda$25$lambda$10$lambda$9((String) obj);
                        return lambda_676366292$lambda$25$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function14 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447975766, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function02 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447977302, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function03 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447978678, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            Function0 function04 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447980086, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            Function0 function05 = (Function0) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447981398, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_676366292$lambda$25$lambda$20$lambda$19;
                        lambda_676366292$lambda$25$lambda$20$lambda$19 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_676366292$lambda$25$lambda$20$lambda$19((InstrumentAlertErrorTypeUI) obj);
                        return lambda_676366292$lambda$25$lambda$20$lambda$19;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            Function1 function15 = (Function1) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447983606, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            Function0 function06 = (Function0) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1447982486, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen(copy$default, function0, function1, function12, function13, function14, function02, function03, function04, function05, function15, function06, (Function0) rememberedValue12, composer, 920350128, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_676366292$lambda$25$lambda$4$lambda$3(InstrumentTradingInputTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_676366292$lambda$25$lambda$6$lambda$5(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_676366292$lambda$25$lambda$8$lambda$7(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_676366292$lambda$25$lambda$10$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_676366292$lambda$25$lambda$20$lambda$19(InstrumentAlertErrorTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1029873455$lambda$52(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C454@19275L1483:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1029873455, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1029873455.<anonymous> (InstrumentDetailTradingScreen.kt:454)");
            }
            SmithersContextKt.SmithersContext(null, lambda$300789233, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300789233$lambda$51(Composer composer, int i) {
        InstrumentTradingUiState instrumentTradingUiState;
        InstrumentTradingUiState instrumentTradingUiState2;
        InstrumentTradingUiState instrumentTradingUiState3;
        ComposerKt.sourceInformation(composer, "C476@20287L2,477@20325L2,478@20364L2,479@20401L2,480@20441L2,481@20487L2,482@20535L2,483@20578L2,484@20622L2,485@20663L2,487@20732L2,486@20697L2,475@20207L541:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(300789233, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$300789233.<anonymous> (InstrumentDetailTradingScreen.kt:455)");
            }
            instrumentTradingUiState = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("Regular", true);
            instrumentTradingUiState2 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.SegmentTradingMode copy$default = InstrumentTradingUiState.SegmentTradingMode.copy$default(instrumentTradingUiState2.getSegmentTradingMode(), InstrumentTradingInputTypeUI.Amount, null, false, 2, null);
            instrumentTradingUiState3 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState copy$default2 = InstrumentTradingUiState.copy$default(instrumentTradingUiState, toolbarState, null, new MarketAlertModel(AlertStyle.Info.INSTANCE, "Market alert text", "Market alert message"), null, null, copy$default, null, null, null, null, InstrumentTradingUiState.InputField.copy$default(instrumentTradingUiState3.getInputField(), null, null, null, null, new InputNumericField.InputFieldSpec.NumericFractional(0), 15, null), null, null, null, false, null, false, 121818, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1295675955, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda46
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
            ComposerKt.sourceInformationMarkerStart(composer, 1295677171, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_300789233$lambda$51$lambda$30$lambda$29;
                        lambda_300789233$lambda$51$lambda$30$lambda$29 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_300789233$lambda$51$lambda$30$lambda$29((InstrumentTradingInputTypeUI) obj);
                        return lambda_300789233$lambda$51$lambda$30$lambda$29;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295678419, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_300789233$lambda$51$lambda$32$lambda$31;
                        lambda_300789233$lambda$51$lambda$32$lambda$31 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_300789233$lambda$51$lambda$32$lambda$31((BigDecimal) obj);
                        return lambda_300789233$lambda$51$lambda$32$lambda$31;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295679603, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_300789233$lambda$51$lambda$34$lambda$33;
                        lambda_300789233$lambda$51$lambda$34$lambda$33 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_300789233$lambda$51$lambda$34$lambda$33((BigDecimal) obj);
                        return lambda_300789233$lambda$51$lambda$34$lambda$33;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function13 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295680883, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_300789233$lambda$51$lambda$36$lambda$35;
                        lambda_300789233$lambda$51$lambda$36$lambda$35 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_300789233$lambda$51$lambda$36$lambda$35((String) obj);
                        return lambda_300789233$lambda$51$lambda$36$lambda$35;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function14 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295682355, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function02 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295683891, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function03 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295685267, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            Function0 function04 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295686675, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            Function0 function05 = (Function0) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295687987, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_300789233$lambda$51$lambda$46$lambda$45;
                        lambda_300789233$lambda$51$lambda$46$lambda$45 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_300789233$lambda$51$lambda$46$lambda$45((InstrumentAlertErrorTypeUI) obj);
                        return lambda_300789233$lambda$51$lambda$46$lambda$45;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            Function1 function15 = (Function1) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295690195, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            Function0 function06 = (Function0) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1295689075, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen(copy$default2, function0, function1, function12, function13, function14, function02, function03, function04, function05, function15, function06, (Function0) rememberedValue12, composer, 920350128, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300789233$lambda$51$lambda$30$lambda$29(InstrumentTradingInputTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300789233$lambda$51$lambda$32$lambda$31(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300789233$lambda$51$lambda$34$lambda$33(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300789233$lambda$51$lambda$36$lambda$35(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_300789233$lambda$51$lambda$46$lambda$45(InstrumentAlertErrorTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__900510072$lambda$78(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C497@20890L1581:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-900510072, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-900510072.<anonymous> (InstrumentDetailTradingScreen.kt:497)");
            }
            SmithersContextKt.SmithersContext(null, lambda$977093544, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_977093544$lambda$77(Composer composer, int i) {
        InstrumentTradingUiState instrumentTradingUiState;
        InstrumentTradingUiState instrumentTradingUiState2;
        InstrumentTradingUiState instrumentTradingUiState3;
        ComposerKt.sourceInformation(composer, "C521@22000L2,522@22038L2,523@22077L2,524@22114L2,525@22154L2,526@22200L2,527@22248L2,528@22291L2,529@22335L2,530@22376L2,532@22445L2,531@22410L2,520@21920L541:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(977093544, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$977093544.<anonymous> (InstrumentDetailTradingScreen.kt:498)");
            }
            instrumentTradingUiState = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("Regular", false);
            instrumentTradingUiState2 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.SegmentTradingMode copy$default = InstrumentTradingUiState.SegmentTradingMode.copy$default(instrumentTradingUiState2.getSegmentTradingMode(), InstrumentTradingInputTypeUI.Amount, null, false, 2, null);
            instrumentTradingUiState3 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState copy$default2 = InstrumentTradingUiState.copy$default(instrumentTradingUiState, toolbarState, "You already have a recurring plan of 1,000,0000", new MarketAlertModel(AlertStyle.Info.INSTANCE, "Market alert text", "Market alert message"), null, null, copy$default, null, null, null, null, InstrumentTradingUiState.InputField.copy$default(instrumentTradingUiState3.getInputField(), null, null, null, null, new InputNumericField.InputFieldSpec.NumericFractional(0), 15, null), null, null, null, false, null, false, 121816, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1610907030, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda61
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
            ComposerKt.sourceInformationMarkerStart(composer, -1610905814, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda64
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_977093544$lambda$77$lambda$56$lambda$55;
                        lambda_977093544$lambda$77$lambda$56$lambda$55 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_977093544$lambda$77$lambda$56$lambda$55((InstrumentTradingInputTypeUI) obj);
                        return lambda_977093544$lambda$77$lambda$56$lambda$55;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610904566, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda65
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_977093544$lambda$77$lambda$58$lambda$57;
                        lambda_977093544$lambda$77$lambda$58$lambda$57 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_977093544$lambda$77$lambda$58$lambda$57((BigDecimal) obj);
                        return lambda_977093544$lambda$77$lambda$58$lambda$57;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610903382, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_977093544$lambda$77$lambda$60$lambda$59;
                        lambda_977093544$lambda$77$lambda$60$lambda$59 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_977093544$lambda$77$lambda$60$lambda$59((BigDecimal) obj);
                        return lambda_977093544$lambda$77$lambda$60$lambda$59;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function13 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610902102, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda68
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_977093544$lambda$77$lambda$62$lambda$61;
                        lambda_977093544$lambda$77$lambda$62$lambda$61 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_977093544$lambda$77$lambda$62$lambda$61((String) obj);
                        return lambda_977093544$lambda$77$lambda$62$lambda$61;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function14 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610900630, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda69
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function02 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610899094, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda70
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function03 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610897718, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            Function0 function04 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610896310, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda72
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            Function0 function05 = (Function0) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610894998, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda73
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_977093544$lambda$77$lambda$72$lambda$71;
                        lambda_977093544$lambda$77$lambda$72$lambda$71 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_977093544$lambda$77$lambda$72$lambda$71((InstrumentAlertErrorTypeUI) obj);
                        return lambda_977093544$lambda$77$lambda$72$lambda$71;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            Function1 function15 = (Function1) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610892790, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            Function0 function06 = (Function0) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1610893910, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda63
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen(copy$default2, function0, function1, function12, function13, function14, function02, function03, function04, function05, function15, function06, (Function0) rememberedValue12, composer, 920350128, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_977093544$lambda$77$lambda$56$lambda$55(InstrumentTradingInputTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_977093544$lambda$77$lambda$58$lambda$57(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_977093544$lambda$77$lambda$60$lambda$59(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_977093544$lambda$77$lambda$62$lambda$61(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_977093544$lambda$77$lambda$72$lambda$71(InstrumentAlertErrorTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2061191475$lambda$104(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C542@22593L1435:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2061191475, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$2061191475.<anonymous> (InstrumentDetailTradingScreen.kt:542)");
            }
            SmithersContextKt.SmithersContext(null, f662lambda$1214306733, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1214306733$lambda$103(Composer composer, int i) {
        InstrumentTradingUiState instrumentTradingUiState;
        InstrumentTradingUiState instrumentTradingUiState2;
        InstrumentTradingUiState instrumentTradingUiState3;
        ComposerKt.sourceInformation(composer, "C561@23557L2,562@23595L2,563@23634L2,564@23671L2,565@23711L2,566@23757L2,567@23805L2,568@23848L2,569@23892L2,570@23933L2,572@24002L2,571@23967L2,560@23477L541:InstrumentDetailTradingScreen.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1214306733, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1214306733.<anonymous> (InstrumentDetailTradingScreen.kt:543)");
            }
            instrumentTradingUiState = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("Limit", true);
            instrumentTradingUiState2 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState.SegmentTradingMode copy$default = InstrumentTradingUiState.SegmentTradingMode.copy$default(instrumentTradingUiState2.getSegmentTradingMode(), InstrumentTradingInputTypeUI.Unit, null, false, 2, null);
            instrumentTradingUiState3 = InstrumentDetailTradingScreenKt.baseInstrumentTradingUiState;
            InstrumentTradingUiState copy$default2 = InstrumentTradingUiState.copy$default(instrumentTradingUiState, toolbarState, null, null, null, null, copy$default, null, null, null, null, InstrumentTradingUiState.InputField.copy$default(instrumentTradingUiState3.getInputField(), null, null, null, null, new InputNumericField.InputFieldSpec.NumericFractional(0), 15, null), "Limit Price: 100000", "Good until canceled", null, false, null, false, 123354, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1282364437, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda17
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
            ComposerKt.sourceInformationMarkerStart(composer, 1282365653, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1214306733$lambda$103$lambda$82$lambda$81;
                        lambda__1214306733$lambda$103$lambda$82$lambda$81 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1214306733$lambda$103$lambda$82$lambda$81((InstrumentTradingInputTypeUI) obj);
                        return lambda__1214306733$lambda$103$lambda$82$lambda$81;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function1 function1 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282366901, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1214306733$lambda$103$lambda$84$lambda$83;
                        lambda__1214306733$lambda$103$lambda$84$lambda$83 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1214306733$lambda$103$lambda$84$lambda$83((BigDecimal) obj);
                        return lambda__1214306733$lambda$103$lambda$84$lambda$83;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function12 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282368085, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1214306733$lambda$103$lambda$86$lambda$85;
                        lambda__1214306733$lambda$103$lambda$86$lambda$85 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1214306733$lambda$103$lambda$86$lambda$85((BigDecimal) obj);
                        return lambda__1214306733$lambda$103$lambda$86$lambda$85;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function1 function13 = (Function1) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282369365, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1214306733$lambda$103$lambda$88$lambda$87;
                        lambda__1214306733$lambda$103$lambda$88$lambda$87 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1214306733$lambda$103$lambda$88$lambda$87((String) obj);
                        return lambda__1214306733$lambda$103$lambda$88$lambda$87;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function14 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282370837, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function02 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282372373, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue7 = composer.rememberedValue();
            if (rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            Function0 function03 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282373749, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue8 = composer.rememberedValue();
            if (rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue8);
            }
            Function0 function04 = (Function0) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282375157, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue9 = composer.rememberedValue();
            if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue9);
            }
            Function0 function05 = (Function0) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282376469, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue10 = composer.rememberedValue();
            if (rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1214306733$lambda$103$lambda$98$lambda$97;
                        lambda__1214306733$lambda$103$lambda$98$lambda$97 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1214306733$lambda$103$lambda$98$lambda$97((InstrumentAlertErrorTypeUI) obj);
                        return lambda__1214306733$lambda$103$lambda$98$lambda$97;
                    }
                };
                composer.updateRememberedValue(rememberedValue10);
            }
            Function1 function15 = (Function1) rememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282378677, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue11 = composer.rememberedValue();
            if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                rememberedValue11 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue11);
            }
            Function0 function06 = (Function0) rememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1282377557, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue12 = composer.rememberedValue();
            if (rememberedValue12 == Composer.INSTANCE.getEmpty()) {
                rememberedValue12 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InstrumentDetailTradingScreen(copy$default2, function0, function1, function12, function13, function14, function02, function03, function04, function05, function15, function06, (Function0) rememberedValue12, composer, 920350128, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1214306733$lambda$103$lambda$82$lambda$81(InstrumentTradingInputTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1214306733$lambda$103$lambda$84$lambda$83(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1214306733$lambda$103$lambda$86$lambda$85(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1214306733$lambda$103$lambda$88$lambda$87(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1214306733$lambda$103$lambda$98$lambda$97(InstrumentAlertErrorTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__731299065$lambda$108(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C582@24128L255:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-731299065, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-731299065.<anonymous> (InstrumentDetailTradingScreen.kt:582)");
            }
            SmithersContextKt.SmithersContext(null, f668lambda$2005944281, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2005944281$lambda$107(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C587@24370L2,587@24323L50:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2005944281, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-2005944281.<anonymous> (InstrumentDetailTradingScreen.kt:583)");
            }
            InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("TopBar Title", false);
            ComposerKt.sourceInformationMarkerStart(composer, 727869097, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda59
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
            InstrumentDetailTradingScreenKt.TopBar(toolbarState, (Function0) rememberedValue, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__695731123$lambda$112(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C596@24490L254:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-695731123, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-695731123.<anonymous> (InstrumentDetailTradingScreen.kt:596)");
            }
            SmithersContextKt.SmithersContext(null, f666lambda$1788247251, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1788247251$lambda$111(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C601@24731L2,601@24684L50:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1788247251, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1788247251.<anonymous> (InstrumentDetailTradingScreen.kt:597)");
            }
            InstrumentTradingUiState.ToolbarState toolbarState = new InstrumentTradingUiState.ToolbarState("TopBar Title", true);
            ComposerKt.sourceInformationMarkerStart(composer, -518682609, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda16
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
            InstrumentDetailTradingScreenKt.TopBar(toolbarState, (Function0) rememberedValue, composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1054793553$lambda$119(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C610@24852L836:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1054793553, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$1054793553.<anonymous> (InstrumentDetailTradingScreen.kt:610)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1546531953, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1546531953$lambda$118(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C611@24882L796:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1546531953, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$1546531953.<anonymous> (InstrumentDetailTradingScreen.kt:611)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f661lambda$1153310027, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1153310027$lambda$117(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C622@25471L2,623@25512L2,619@25313L351:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1153310027, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1153310027.<anonymous> (InstrumentDetailTradingScreen.kt:612)");
            }
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            BigDecimal TEN = BigDecimal.TEN;
            Intrinsics.checkNotNullExpressionValue(TEN, "TEN");
            InstrumentTradingUiState.InputField inputField = new InstrumentTradingUiState.InputField("Quantity Input", ZERO, TEN, InputNumericField.InputFieldSpec.Amount.INSTANCE, new InputNumericField.InputFieldSpec.NumericFractional(0));
            InstrumentTradingInputTypeUI instrumentTradingInputTypeUI = InstrumentTradingInputTypeUI.Unit;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -229354985, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1153310027$lambda$117$lambda$114$lambda$113;
                        lambda__1153310027$lambda$117$lambda$114$lambda$113 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1153310027$lambda$117$lambda$114$lambda$113((BigDecimal) obj);
                        return lambda__1153310027$lambda$117$lambda$114$lambda$113;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -229353673, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1153310027$lambda$117$lambda$116$lambda$115;
                        lambda__1153310027$lambda$117$lambda$116$lambda$115 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1153310027$lambda$117$lambda$116$lambda$115((BigDecimal) obj);
                        return lambda__1153310027$lambda$117$lambda$116$lambda$115;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InputField(m1221padding3ABfNKs, instrumentTradingInputTypeUI, inputField, function1, (Function1) rememberedValue2, composer, 27696, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1153310027$lambda$117$lambda$114$lambda$113(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1153310027$lambda$117$lambda$116$lambda$115(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1417396867$lambda$126(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C637@25798L848:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1417396867, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1417396867.<anonymous> (InstrumentDetailTradingScreen.kt:637)");
            }
            SmithersContextKt.SmithersContext(null, f663lambda$1303197027, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1303197027$lambda$125(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C638@25828L808:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1303197027, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1303197027.<anonymous> (InstrumentDetailTradingScreen.kt:638)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f665lambda$1691093023, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1691093023$lambda$124(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C649@26429L2,650@26470L2,646@26269L353:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1691093023, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1691093023.<anonymous> (InstrumentDetailTradingScreen.kt:639)");
            }
            BigDecimal valueOf = BigDecimal.valueOf(100.5d);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            InstrumentTradingUiState.InputField inputField = new InstrumentTradingUiState.InputField("Amount Input", valueOf, ZERO, InputNumericField.InputFieldSpec.Amount.INSTANCE, new InputNumericField.InputFieldSpec.NumericFractional(0));
            InstrumentTradingInputTypeUI instrumentTradingInputTypeUI = InstrumentTradingInputTypeUI.Amount;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -1642738237, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1691093023$lambda$124$lambda$121$lambda$120;
                        lambda__1691093023$lambda$124$lambda$121$lambda$120 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1691093023$lambda$124$lambda$121$lambda$120((BigDecimal) obj);
                        return lambda__1691093023$lambda$124$lambda$121$lambda$120;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1642736925, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1691093023$lambda$124$lambda$123$lambda$122;
                        lambda__1691093023$lambda$124$lambda$123$lambda$122 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda__1691093023$lambda$124$lambda$123$lambda$122((BigDecimal) obj);
                        return lambda__1691093023$lambda$124$lambda$123$lambda$122;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.InputField(m1221padding3ABfNKs, instrumentTradingInputTypeUI, inputField, function1, (Function1) rememberedValue2, composer, 27696, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1691093023$lambda$124$lambda$121$lambda$120(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1691093023$lambda$124$lambda$123$lambda$122(BigDecimal it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1874836719$lambda$131(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C664@26750L540:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1874836719, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$-1874836719.<anonymous> (InstrumentDetailTradingScreen.kt:664)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1137125425, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1137125425$lambda$130(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C665@26780L500:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1137125425, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$1137125425.<anonymous> (InstrumentDetailTradingScreen.kt:665)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$55875701, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_55875701$lambda$129(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C672@27114L2,670@27025L241:InstrumentDetailTradingScreen.kt#ktw3la");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(55875701, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt.lambda$55875701.<anonymous> (InstrumentDetailTradingScreen.kt:666)");
            }
            InstrumentTradingUiState.ErrorModel errorModel = new InstrumentTradingUiState.ErrorModel(InstrumentAlertErrorTypeUI.NoFunds.INSTANCE, "You have insufficient funds.");
            ComposerKt.sourceInformationMarkerStart(composer, -2138015753, "CC(remember):InstrumentDetailTradingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.ComposableSingletons$InstrumentDetailTradingScreenKt$$ExternalSyntheticLambda60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_55875701$lambda$129$lambda$128$lambda$127;
                        lambda_55875701$lambda$129$lambda$128$lambda$127 = ComposableSingletons$InstrumentDetailTradingScreenKt.lambda_55875701$lambda$129$lambda$128$lambda$127((InstrumentAlertErrorTypeUI) obj);
                        return lambda_55875701$lambda$129$lambda$128$lambda$127;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InstrumentDetailTradingScreenKt.ErrorAlert(errorModel, (Function1) rememberedValue, PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_55875701$lambda$129$lambda$128$lambda$127(InstrumentAlertErrorTypeUI it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
