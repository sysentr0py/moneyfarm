package com.moneyfarm.sections.instrument.trading.recurring;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleFragment;
import com.moneyfarm.sections.instrument.trading.recurring.InstrumentTradingRecurringScheduleScreenState;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingRecurringScheduleFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt {
    public static final ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt INSTANCE = new ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt();
    private static Function2<Composer, Integer, Unit> lambda$157641076 = ComposableLambdaKt.composableLambdaInstance(157641076, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_157641076$lambda$0;
            lambda_157641076$lambda$0 = ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda_157641076$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_157641076$lambda$0;
        }
    });

    /* renamed from: lambda$-1359723857, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f682lambda$1359723857 = ComposableLambdaKt.composableLambdaInstance(-1359723857, false, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1359723857$lambda$7;
            lambda__1359723857$lambda$7 = ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda__1359723857$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1359723857$lambda$7;
        }
    });

    /* renamed from: getLambda$-1359723857$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19764getLambda$1359723857$app_playStoreRelease() {
        return f682lambda$1359723857;
    }

    public final Function2<Composer, Integer, Unit> getLambda$157641076$app_playStoreRelease() {
        return lambda$157641076;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_157641076$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@5014L15:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(157641076, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda$157641076.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:110)");
            }
            NavBackButtonKt.NavBackButton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1359723857$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C176@7787L1053,201@8862L132,201@8846L148:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1359723857, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda$-1359723857.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:176)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1024566804, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                Instant instant = LocalDate.of(2025, 5, 1).atStartOfDay().toInstant(ZoneOffset.UTC);
                Instant instant2 = LocalDate.of(2025, 5, 15).atStartOfDay().toInstant(ZoneOffset.UTC);
                String m15504x9ae5c70a = MfSSmithersKey.INSTANCE.m15504x9ae5c70a();
                String m15504x9ae5c70a2 = MfSSmithersKey.INSTANCE.m15504x9ae5c70a();
                Intrinsics.checkNotNull(instant);
                String m15506x10590610 = MfSSmithersKey.INSTANCE.m15506x10590610();
                String m15505xd6a8e96c = MfSSmithersKey.INSTANCE.m15505xd6a8e96c();
                Intrinsics.checkNotNull(instant2);
                InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState = new InstrumentTradingRecurringScheduleScreenState(CollectionsKt.listOf((Object[]) new InstrumentTradingRecurringScheduleScreenState.DateOption[]{new InstrumentTradingRecurringScheduleScreenState.DateOption(m15504x9ae5c70a, m15504x9ae5c70a2, instant, null), new InstrumentTradingRecurringScheduleScreenState.DateOption(m15506x10590610, m15505xd6a8e96c, instant2, null)}), instant);
                composer.updateRememberedValue(instrumentTradingRecurringScheduleScreenState);
                rememberedValue = instrumentTradingRecurringScheduleScreenState;
            }
            final InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState2 = (InstrumentTradingRecurringScheduleScreenState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1958326321, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda__1359723857$lambda$7$lambda$6;
                    lambda__1359723857$lambda$7$lambda$6 = ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda__1359723857$lambda$7$lambda$6(InstrumentTradingRecurringScheduleScreenState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda__1359723857$lambda$7$lambda$6;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1359723857$lambda$7$lambda$6(InstrumentTradingRecurringScheduleScreenState instrumentTradingRecurringScheduleScreenState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C203@8936L2,204@8952L2,202@8915L73:InstrumentTradingRecurringScheduleFragment.kt#76cu58");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1958326321, i, -1, "com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda$-1359723857.<anonymous>.<anonymous> (InstrumentTradingRecurringScheduleFragment.kt:202)");
            }
            InstrumentTradingRecurringScheduleFragment.Companion companion = InstrumentTradingRecurringScheduleFragment.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -755916463, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda__1359723857$lambda$7$lambda$6$lambda$3$lambda$2;
                        lambda__1359723857$lambda$7$lambda$6$lambda$3$lambda$2 = ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt.lambda__1359723857$lambda$7$lambda$6$lambda$3$lambda$2((Instant) obj);
                        return lambda__1359723857$lambda$7$lambda$6$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function1<? super Instant, Unit> function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -755915951, "CC(remember):InstrumentTradingRecurringScheduleFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.recurring.ComposableSingletons$InstrumentTradingRecurringScheduleFragmentKt$$ExternalSyntheticLambda1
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
            companion.Content(function1, (Function0) rememberedValue2, instrumentTradingRecurringScheduleScreenState, null, composer, 24630, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1359723857$lambda$7$lambda$6$lambda$3$lambda$2(Instant it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
