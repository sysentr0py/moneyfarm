package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$BottomSheetContentKt {
    public static final ComposableSingletons$BottomSheetContentKt INSTANCE = new ComposableSingletons$BottomSheetContentKt();

    /* renamed from: lambda$-953890083, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f149lambda$953890083 = ComposableLambdaKt.composableLambdaInstance(-953890083, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__953890083$lambda$0;
            lambda__953890083$lambda$0 = ComposableSingletons$BottomSheetContentKt.lambda__953890083$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__953890083$lambda$0;
        }
    });

    /* renamed from: lambda$-1436367906, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f147lambda$1436367906 = ComposableLambdaKt.composableLambdaInstance(-1436367906, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1436367906$lambda$1;
            lambda__1436367906$lambda$1 = ComposableSingletons$BottomSheetContentKt.lambda__1436367906$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1436367906$lambda$1;
        }
    });

    /* renamed from: lambda$-508579455, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f148lambda$508579455 = ComposableLambdaKt.composableLambdaInstance(-508579455, false, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__508579455$lambda$4;
            lambda__508579455$lambda$4 = ComposableSingletons$BottomSheetContentKt.lambda__508579455$lambda$4((ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__508579455$lambda$4;
        }
    });

    /* renamed from: getLambda$-1436367906$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11500getLambda$1436367906$designSystem_playStoreRelease() {
        return f147lambda$1436367906;
    }

    /* renamed from: getLambda$-508579455$designSystem_playStoreRelease, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m11501getLambda$508579455$designSystem_playStoreRelease() {
        return f148lambda$508579455;
    }

    /* renamed from: getLambda$-953890083$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11502getLambda$953890083$designSystem_playStoreRelease() {
        return f149lambda$953890083;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__953890083$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:BottomSheetContent.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-953890083, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt.lambda$-953890083.<anonymous> (BottomSheetContent.kt:114)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1436367906$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:BottomSheetContent.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1436367906, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt.lambda$-1436367906.<anonymous> (BottomSheetContent.kt:131)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__508579455$lambda$4(ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C200@8486L10,201@8540L6,197@8344L235,205@8671L10,206@8728L6,203@8592L179,214@9025L2,208@8784L243:BottomSheetContent.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-508579455, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt.lambda$-508579455.<anonymous> (BottomSheetContent.kt:197)");
            }
            TextKt.m2626Text4IGK_g("Title", PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getH6(), composer, 54, 0, 65528);
            TextKt.m2626Text4IGK_g(DSExtensionsKt.LOREM_IPSUM_LONG, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), composer, 6, 0, 65530);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 881437731, "CC(remember):BottomSheetContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$BottomSheetContentKt$$ExternalSyntheticLambda0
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Dismiss", m1225paddingqDBjuR0$default, secondary, null, null, null, false, false, (Function0) rememberedValue, composer, 100663734, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
