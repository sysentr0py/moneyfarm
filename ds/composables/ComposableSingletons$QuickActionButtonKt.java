package com.moneyfarm.ds.composables;

import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ShoppingCartKt;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: QuickActionButton.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$QuickActionButtonKt {
    public static final ComposableSingletons$QuickActionButtonKt INSTANCE = new ComposableSingletons$QuickActionButtonKt();

    /* renamed from: lambda$-1692902803, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f284lambda$1692902803 = ComposableLambdaKt.composableLambdaInstance(-1692902803, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$QuickActionButtonKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1692902803$lambda$0;
            lambda__1692902803$lambda$0 = ComposableSingletons$QuickActionButtonKt.lambda__1692902803$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1692902803$lambda$0;
        }
    });

    /* renamed from: lambda$-570623604, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f285lambda$570623604 = ComposableLambdaKt.composableLambdaInstance(-570623604, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$QuickActionButtonKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__570623604$lambda$1;
            lambda__570623604$lambda$1 = ComposableSingletons$QuickActionButtonKt.lambda__570623604$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__570623604$lambda$1;
        }
    });

    /* renamed from: getLambda$-1692902803$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11744getLambda$1692902803$designSystem_playStoreRelease() {
        return f284lambda$1692902803;
    }

    /* renamed from: getLambda$-570623604$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11745getLambda$570623604$designSystem_playStoreRelease() {
        return f285lambda$570623604;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1692902803$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C158@5607L105:QuickActionButton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1692902803, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$QuickActionButtonKt.lambda$-1692902803.<anonymous> (QuickActionButton.kt:158)");
            }
            IconKt.m2431Iconww6aTOc(ShoppingCartKt.getShoppingCart(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__570623604$lambda$1(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C163@5742L20:QuickActionButton.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-570623604, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$QuickActionButtonKt.lambda$-570623604.<anonymous> (QuickActionButton.kt:163)");
            }
            TextKt.m2626Text4IGK_g("Quick action", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
