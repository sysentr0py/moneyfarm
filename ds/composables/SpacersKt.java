package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Spacers.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u0012\u0010\n\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Spacer2", "", "(Landroidx/compose/runtime/Composer;I)V", "Spacer4", "Spacer8", "Spacer12", "Spacer16", "Spacer24", "Spacer32", "Spacer64", "paddingIfNotEmpty", "Landroidx/compose/ui/Modifier;", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SpacersKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer12$lambda$3(int i, Composer composer, int i2) {
        Spacer12(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer16$lambda$4(int i, Composer composer, int i2) {
        Spacer16(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer2$lambda$0(int i, Composer composer, int i2) {
        Spacer2(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer24$lambda$5(int i, Composer composer, int i2) {
        Spacer24(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer32$lambda$6(int i, Composer composer, int i2) {
        Spacer32(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer4$lambda$1(int i, Composer composer, int i2) {
        Spacer4(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer64$lambda$7(int i, Composer composer, int i2) {
        Spacer64(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spacer8$lambda$2(int i, Composer composer, int i2) {
        Spacer8(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Spacer2(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-835906351);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer2)12@380L53:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-835906351, i, -1, "com.moneyfarm.ds.composables.Spacer2 (Spacers.kt:11)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer2$lambda$0;
                    Spacer2$lambda$0 = SpacersKt.Spacer2$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer2$lambda$0;
                }
            });
        }
    }

    public static final void Spacer4(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-795231601);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer4)17@469L52:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-795231601, i, -1, "com.moneyfarm.ds.composables.Spacer4 (Spacers.kt:16)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer4$lambda$1;
                    Spacer4$lambda$1 = SpacersKt.Spacer4$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer4$lambda$1;
                }
            });
        }
    }

    public static final void Spacer8(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-713882101);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer8)22@557L51:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-713882101, i, -1, "com.moneyfarm.ds.composables.Spacer8 (Spacers.kt:21)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer8$lambda$2;
                    Spacer8$lambda$2 = SpacersKt.Spacer8$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer8$lambda$2;
                }
            });
        }
    }

    public static final void Spacer12(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(798100622);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer12)27@645L50:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(798100622, i, -1, "com.moneyfarm.ds.composables.Spacer12 (Spacers.kt:26)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer12$lambda$3;
                    Spacer12$lambda$3 = SpacersKt.Spacer12$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer12$lambda$3;
                }
            });
        }
    }

    public static final void Spacer16(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(879450122);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer16)32@732L50:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(879450122, i, -1, "com.moneyfarm.ds.composables.Spacer16 (Spacers.kt:31)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer16$lambda$4;
                    Spacer16$lambda$4 = SpacersKt.Spacer16$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer16$lambda$4;
                }
            });
        }
    }

    public static final void Spacer24(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1469233997);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer24)37@819L50:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1469233997, i, -1, "com.moneyfarm.ds.composables.Spacer24 (Spacers.kt:36)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer24$lambda$5;
                    Spacer24$lambda$5 = SpacersKt.Spacer24$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer24$lambda$5;
                }
            });
        }
    }

    public static final void Spacer32(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2059017872);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer32)42@906L51:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2059017872, i, -1, "com.moneyfarm.ds.composables.Spacer32 (Spacers.kt:41)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer32$lambda$6;
                    Spacer32$lambda$6 = SpacersKt.Spacer32$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer32$lambda$6;
                }
            });
        }
    }

    public static final void Spacer64(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-303898799);
        ComposerKt.sourceInformation(startRestartGroup, "C(Spacer64)47@994L54:Spacers.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-303898799, i, -1, "com.moneyfarm.ds.composables.Spacer64 (Spacers.kt:46)");
            }
            SpacerKt.Spacer(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12351getXxxxlD9Ej5fM()), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spacer64$lambda$7;
                    Spacer64$lambda$7 = SpacersKt.Spacer64$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Spacer64$lambda$7;
                }
            });
        }
    }

    public static final Modifier paddingIfNotEmpty(Modifier modifier, final PaddingValues padding) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(padding, "padding");
        return LayoutModifierKt.layout(modifier, new Function3() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                MeasureResult paddingIfNotEmpty$lambda$9;
                paddingIfNotEmpty$lambda$9 = SpacersKt.paddingIfNotEmpty$lambda$9(PaddingValues.this, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                return paddingIfNotEmpty$lambda$9;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult paddingIfNotEmpty$lambda$9(PaddingValues paddingValues, MeasureScope layout, Measurable measurable, Constraints constraints) {
        final int i;
        int i2;
        int i3;
        final int i4;
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final Placeable mo7522measureBRTryo0 = measurable.mo7522measureBRTryo0(constraints.getValue());
        if (mo7522measureBRTryo0.getHeight() > 0) {
            i = layout.mo802roundToPx0680j_4(paddingValues.getTop());
            i3 = layout.mo802roundToPx0680j_4(paddingValues.getBottom());
            i4 = layout.mo802roundToPx0680j_4(paddingValues.mo1165calculateLeftPaddingu2uoSUM(layout.getLayoutDirection()));
            i2 = layout.mo802roundToPx0680j_4(paddingValues.mo1166calculateRightPaddingu2uoSUM(layout.getLayoutDirection()));
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        return MeasureScope.layout$default(layout, mo7522measureBRTryo0.getWidth() + i4 + i2, mo7522measureBRTryo0.getHeight() + i + i3, null, new Function1() { // from class: com.moneyfarm.ds.composables.SpacersKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit paddingIfNotEmpty$lambda$9$lambda$8;
                paddingIfNotEmpty$lambda$9$lambda$8 = SpacersKt.paddingIfNotEmpty$lambda$9$lambda$8(Placeable.this, i4, i, (Placeable.PlacementScope) obj);
                return paddingIfNotEmpty$lambda$9$lambda$8;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit paddingIfNotEmpty$lambda$9$lambda$8(Placeable placeable, int i, int i2, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, placeable, i, i2, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
