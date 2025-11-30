package com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterPageContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$FilterPageContentKt {
    public static final ComposableSingletons$FilterPageContentKt INSTANCE = new ComposableSingletons$FilterPageContentKt();

    /* renamed from: lambda$-1670462617, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f638lambda$1670462617 = ComposableLambdaKt.composableLambdaInstance(-1670462617, false, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1670462617$lambda$0;
            lambda__1670462617$lambda$0 = ComposableSingletons$FilterPageContentKt.lambda__1670462617$lambda$0((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1670462617$lambda$0;
        }
    });

    /* renamed from: lambda$-402411809, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f639lambda$402411809 = ComposableLambdaKt.composableLambdaInstance(-402411809, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__402411809$lambda$7;
            lambda__402411809$lambda$7 = ComposableSingletons$FilterPageContentKt.lambda__402411809$lambda$7((Composer) obj, ((Integer) obj2).intValue());
            return lambda__402411809$lambda$7;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$54347775 = ComposableLambdaKt.composableLambdaInstance(54347775, false, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_54347775$lambda$8;
            lambda_54347775$lambda$8 = ComposableSingletons$FilterPageContentKt.lambda_54347775$lambda$8((Composer) obj, ((Integer) obj2).intValue());
            return lambda_54347775$lambda$8;
        }
    });

    /* renamed from: getLambda$-1670462617$app_playStoreRelease, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m19428getLambda$1670462617$app_playStoreRelease() {
        return f638lambda$1670462617;
    }

    /* renamed from: getLambda$-402411809$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m19429getLambda$402411809$app_playStoreRelease() {
        return f639lambda$402411809;
    }

    public final Function2<Composer, Integer, Unit> getLambda$54347775$app_playStoreRelease() {
        return lambda$54347775;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_54347775$lambda$8(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@2865L523:FilterPageContent.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(54347775, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt.lambda$54347775.<anonymous> (FilterPageContent.kt:81)");
            }
            SmithersContextKt.SmithersContext(null, f639lambda$402411809, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__402411809$lambda$7(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3119L2,88@3154L2,89@3189L2,82@2895L483:FilterPageContent.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-402411809, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt.lambda$-402411809.<anonymous> (FilterPageContent.kt:82)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("cancel-01");
            ComposerKt.sourceInformationMarkerStart(composer, -170684191, "CC(remember):FilterPageContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt$$ExternalSyntheticLambda0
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
            ComposerKt.sourceInformationMarkerStart(composer, -170683071, "CC(remember):FilterPageContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -170681951, "CC(remember):FilterPageContent.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt$$ExternalSyntheticLambda2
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
            FilterPageContentKt.FilterPageContent(null, icon, null, null, true, true, "Filter Options", function0, function02, (Function0) rememberedValue3, f638lambda$1670462617, composer, (HugeIcons.$stable << 3) | 920346624, 6, 13);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1670462617$lambda$0(ColumnScope it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)91@3224L140:FilterPageContent.kt#yoj6jn");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1670462617, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ComposableSingletons$FilterPageContentKt.lambda$-1670462617.<anonymous> (FilterPageContent.kt:91)");
            }
            TextKt.m2626Text4IGK_g("Sample filter content goes here", PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(16)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 54, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
