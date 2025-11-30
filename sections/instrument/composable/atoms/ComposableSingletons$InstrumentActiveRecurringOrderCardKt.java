package com.moneyfarm.sections.instrument.composable.atoms;

import android.icu.util.Calendar;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentActiveRecurringOrderCard.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$InstrumentActiveRecurringOrderCardKt {
    public static final ComposableSingletons$InstrumentActiveRecurringOrderCardKt INSTANCE = new ComposableSingletons$InstrumentActiveRecurringOrderCardKt();

    /* renamed from: lambda$-1857922886, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f589lambda$1857922886 = ComposableLambdaKt.composableLambdaInstance(-1857922886, false, new Function3() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1857922886$lambda$0;
            lambda__1857922886$lambda$0 = ComposableSingletons$InstrumentActiveRecurringOrderCardKt.lambda__1857922886$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1857922886$lambda$0;
        }
    });

    /* renamed from: lambda$-753042113, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f590lambda$753042113 = ComposableLambdaKt.composableLambdaInstance(-753042113, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__753042113$lambda$2;
            lambda__753042113$lambda$2 = ComposableSingletons$InstrumentActiveRecurringOrderCardKt.lambda__753042113$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__753042113$lambda$2;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1084100639 = ComposableLambdaKt.composableLambdaInstance(1084100639, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1084100639$lambda$3;
            lambda_1084100639$lambda$3 = ComposableSingletons$InstrumentActiveRecurringOrderCardKt.lambda_1084100639$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1084100639$lambda$3;
        }
    });

    /* renamed from: getLambda$-1857922886$app_playStoreRelease, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m18999getLambda$1857922886$app_playStoreRelease() {
        return f589lambda$1857922886;
    }

    /* renamed from: getLambda$-753042113$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19000getLambda$753042113$app_playStoreRelease() {
        return f590lambda$753042113;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1084100639$app_playStoreRelease() {
        return lambda$1084100639;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1857922886$lambda$0(BoxScope ListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListItem, "$this$ListItem");
        ComposerKt.sourceInformation(composer, "C42@1720L6,43@1805L6,39@1564L327:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1857922886, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardKt.lambda$-1857922886.<anonymous> (InstrumentActiveRecurringOrderCard.kt:39)");
            }
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("calendar-03"), null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), true, 0, composer, HugeIcons.$stable | 1572912, 148);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1084100639$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2427L305:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1084100639, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardKt.lambda$1084100639.<anonymous> (InstrumentActiveRecurringOrderCard.kt:64)");
            }
            SmithersContextKt.SmithersContext(null, f590lambda$753042113, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__753042113$lambda$2(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@2453L273:InstrumentActiveRecurringOrderCard.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-753042113, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.ComposableSingletons$InstrumentActiveRecurringOrderCardKt.lambda$-753042113.<anonymous> (InstrumentActiveRecurringOrderCard.kt:65)");
            }
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, 2024);
            calendar.set(2, 10);
            calendar.set(5, 14);
            Unit unit = Unit.INSTANCE;
            InstrumentActiveRecurringOrderCardKt.InstrumentActiveRecurringOrderCard(69.0d, calendar.getTime(), null, composer, 6, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
