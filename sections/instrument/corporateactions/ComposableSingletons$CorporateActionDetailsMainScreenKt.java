package com.moneyfarm.sections.instrument.corporateactions;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: CorporateActionDetailsMainScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$CorporateActionDetailsMainScreenKt {
    public static final ComposableSingletons$CorporateActionDetailsMainScreenKt INSTANCE = new ComposableSingletons$CorporateActionDetailsMainScreenKt();

    /* renamed from: lambda$-771281218, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f604lambda$771281218 = ComposableLambdaKt.composableLambdaInstance(-771281218, false, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__771281218$lambda$0;
            lambda__771281218$lambda$0 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda__771281218$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__771281218$lambda$0;
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$592996462 = ComposableLambdaKt.composableLambdaInstance(592996462, false, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_592996462$lambda$1;
            lambda_592996462$lambda$1 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_592996462$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_592996462$lambda$1;
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1680847319 = ComposableLambdaKt.composableLambdaInstance(1680847319, false, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_1680847319$lambda$2;
            lambda_1680847319$lambda$2 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_1680847319$lambda$2((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_1680847319$lambda$2;
        }
    });

    /* renamed from: lambda$-1630878242, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f600lambda$1630878242 = ComposableLambdaKt.composableLambdaInstance(-1630878242, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1630878242$lambda$3;
            lambda__1630878242$lambda$3 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda__1630878242$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1630878242$lambda$3;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$460651295 = ComposableLambdaKt.composableLambdaInstance(460651295, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_460651295$lambda$4;
            lambda_460651295$lambda$4 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_460651295$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda_460651295$lambda$4;
        }
    });
    private static Function4<LazyItemScope, Integer, Composer, Integer, Unit> lambda$1258590085 = ComposableLambdaKt.composableLambdaInstance(1258590085, false, new Function4() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda_1258590085$lambda$5;
            lambda_1258590085$lambda$5 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_1258590085$lambda$5((LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            return lambda_1258590085$lambda$5;
        }
    });

    /* renamed from: lambda$-384622324, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f602lambda$384622324 = ComposableLambdaKt.composableLambdaInstance(-384622324, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__384622324$lambda$8;
            lambda__384622324$lambda$8 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda__384622324$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda__384622324$lambda$8;
        }
    });

    /* renamed from: lambda$-1737514544, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f601lambda$1737514544 = ComposableLambdaKt.composableLambdaInstance(-1737514544, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1737514544$lambda$9;
            lambda__1737514544$lambda$9 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda__1737514544$lambda$9((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1737514544$lambda$9;
        }
    });

    /* renamed from: lambda$-620664080, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f603lambda$620664080 = ComposableLambdaKt.composableLambdaInstance(-620664080, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__620664080$lambda$10;
            lambda__620664080$lambda$10 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda__620664080$lambda$10((Composer) obj, ((Integer) obj2).intValue());
            return lambda__620664080$lambda$10;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1740774531 = ComposableLambdaKt.composableLambdaInstance(1740774531, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1740774531$lambda$11;
            lambda_1740774531$lambda$11 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_1740774531$lambda$11((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1740774531$lambda$11;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1701754175 = ComposableLambdaKt.composableLambdaInstance(1701754175, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1701754175$lambda$12;
            lambda_1701754175$lambda$12 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_1701754175$lambda$12((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1701754175$lambda$12;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$682285087 = ComposableLambdaKt.composableLambdaInstance(682285087, false, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_682285087$lambda$13;
            lambda_682285087$lambda$13 = ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda_682285087$lambda$13((Composer) obj, ((Integer) obj2).intValue());
            return lambda_682285087$lambda$13;
        }
    });

    /* renamed from: getLambda$-1630878242$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19038getLambda$1630878242$app_playStoreRelease() {
        return f600lambda$1630878242;
    }

    /* renamed from: getLambda$-1737514544$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19039getLambda$1737514544$app_playStoreRelease() {
        return f601lambda$1737514544;
    }

    /* renamed from: getLambda$-384622324$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19040getLambda$384622324$app_playStoreRelease() {
        return f602lambda$384622324;
    }

    /* renamed from: getLambda$-620664080$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19041getLambda$620664080$app_playStoreRelease() {
        return f603lambda$620664080;
    }

    /* renamed from: getLambda$-771281218$app_playStoreRelease, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m19042getLambda$771281218$app_playStoreRelease() {
        return f604lambda$771281218;
    }

    public final Function4<LazyItemScope, Integer, Composer, Integer, Unit> getLambda$1258590085$app_playStoreRelease() {
        return lambda$1258590085;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1680847319$app_playStoreRelease() {
        return lambda$1680847319;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1701754175$app_playStoreRelease() {
        return lambda$1701754175;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1740774531$app_playStoreRelease() {
        return lambda$1740774531;
    }

    public final Function2<Composer, Integer, Unit> getLambda$460651295$app_playStoreRelease() {
        return lambda$460651295;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$592996462$app_playStoreRelease() {
        return lambda$592996462;
    }

    public final Function2<Composer, Integer, Unit> getLambda$682285087$app_playStoreRelease() {
        return lambda$682285087;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__771281218$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C164@7402L30:CorporateActionDetailsMainScreen.kt#plyec");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-771281218, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$-771281218.<anonymous> (CorporateActionDetailsMainScreen.kt:164)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_592996462$lambda$1(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C274@12278L26:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(592996462, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$592996462.<anonymous> (CorporateActionDetailsMainScreen.kt:274)");
            }
            InstrumentHeaderKt.InstrumentHeaderSkeleton(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1680847319$lambda$2(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C277@12330L30:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1680847319, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$1680847319.<anonymous> (CorporateActionDetailsMainScreen.kt:277)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSliceDivider(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1258590085$lambda$5(LazyItemScope items, int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(it)280@12390L221:CorporateActionDetailsMainScreen.kt#plyec");
        if ((i2 & 48) == 0) {
            i3 = (composer.changed(i) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1258590085, i3, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$1258590085.<anonymous> (CorporateActionDetailsMainScreen.kt:280)");
            }
            TradingBreakdownSliceKt.TradingBreakdownSlice(f600lambda$1630878242, lambda$460651295, null, null, false, i == 4, null, null, composer, 54, 220);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1630878242$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C281@12476L11,281@12435L53:CorporateActionDetailsMainScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1630878242, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$-1630878242.<anonymous> (CorporateActionDetailsMainScreen.kt:281)");
            }
            TextKt.m2626Text4IGK_g(StringsKt.repeat(StringUtils.SPACE, 30), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, false, 0L, null, 0L, null, null, composer, 6, 63), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_460651295$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C282@12555L11,282@12514L53:CorporateActionDetailsMainScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(460651295, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$460651295.<anonymous> (CorporateActionDetailsMainScreen.kt:282)");
            }
            TextKt.m2626Text4IGK_g(StringsKt.repeat(StringUtils.SPACE, 20), MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, false, 0L, null, 0L, null, null, composer, 6, 63), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__620664080$lambda$10(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C307@13305L105:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-620664080, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$-620664080.<anonymous> (CorporateActionDetailsMainScreen.kt:307)");
            }
            SmithersContextKt.SmithersContext(null, f601lambda$1737514544, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1737514544$lambda$9(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C308@13331L73:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1737514544, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$-1737514544.<anonymous> (CorporateActionDetailsMainScreen.kt:308)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, f602lambda$384622324, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__384622324$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C309@13391L2,309@13353L41:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-384622324, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$-384622324.<anonymous> (CorporateActionDetailsMainScreen.kt:309)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -254864242, "CC(remember):CorporateActionDetailsMainScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt$$ExternalSyntheticLambda3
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
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenError((Function0) rememberedValue, null, null, composer, 6, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_682285087$lambda$13(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C318@13531L106:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(682285087, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$682285087.<anonymous> (CorporateActionDetailsMainScreen.kt:318)");
            }
            SmithersContextKt.SmithersContext(null, lambda$1701754175, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1701754175$lambda$12(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C319@13557L74:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701754175, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$1701754175.<anonymous> (CorporateActionDetailsMainScreen.kt:319)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, lambda$1740774531, composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1740774531$lambda$11(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C320@13579L42:CorporateActionDetailsMainScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1740774531, i, -1, "com.moneyfarm.sections.instrument.corporateactions.ComposableSingletons$CorporateActionDetailsMainScreenKt.lambda$1740774531.<anonymous> (CorporateActionDetailsMainScreen.kt:320)");
            }
            CorporateActionDetailsMainScreenKt.CorporateActionDetailsMainScreenSkeleton(null, null, composer, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
