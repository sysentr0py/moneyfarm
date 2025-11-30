package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TickerCheckbox.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0006\u001a\r\u0010\b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\t"}, d2 = {"TickerCheckbox", "", "state", "Lcom/moneyfarm/ds/composables/models/CheckboxState;", "(Lcom/moneyfarm/ds/composables/models/CheckboxState;Landroidx/compose/runtime/Composer;I)V", "TickerCheckboxFilledPreview", "(Landroidx/compose/runtime/Composer;I)V", "TickerCheckboxPartialPreview", "TickerCheckboxEmptyPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TickerCheckboxKt {

    /* compiled from: TickerCheckbox.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CheckboxState.values().length];
            try {
                iArr[CheckboxState.Empty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CheckboxState.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CheckboxState.Filled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCheckbox$lambda$0(CheckboxState checkboxState, int i, Composer composer, int i2) {
        TickerCheckbox(checkboxState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCheckboxEmptyPreview$lambda$3(int i, Composer composer, int i2) {
        TickerCheckboxEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCheckboxFilledPreview$lambda$1(int i, Composer composer, int i2) {
        TickerCheckboxFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCheckboxPartialPreview$lambda$2(int i, Composer composer, int i2) {
        TickerCheckboxPartialPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TickerCheckbox(final CheckboxState state, Composer composer, final int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(1249315736);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerCheckbox)N(state)23@707L282,21@641L389:TickerCheckbox.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(state.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1249315736, i2, -1, "com.moneyfarm.ds.composables.TickerCheckbox (TickerCheckbox.kt:20)");
            }
            Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(24));
            int i4 = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
            if (i4 == 1) {
                i3 = R.drawable.ic_checkbox_empty;
            } else if (i4 == 2) {
                i3 = R.drawable.ic_checkbox_partial;
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = R.drawable.ic_checkbox_filled;
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(i3, startRestartGroup, 0), (String) null, m1273size3ABfNKs, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 432, MenuKt.InTransitionDuration);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerCheckboxKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerCheckbox$lambda$0;
                    TickerCheckbox$lambda$0 = TickerCheckboxKt.TickerCheckbox$lambda$0(CheckboxState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerCheckbox$lambda$0;
                }
            });
        }
    }

    public static final void TickerCheckboxFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1725792092);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerCheckboxFilledPreview)38@1193L75:TickerCheckbox.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1725792092, i, -1, "com.moneyfarm.ds.composables.TickerCheckboxFilledPreview (TickerCheckbox.kt:37)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TickerCheckboxKt.INSTANCE.m11909getLambda$884374688$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerCheckboxKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerCheckboxFilledPreview$lambda$1;
                    TickerCheckboxFilledPreview$lambda$1 = TickerCheckboxKt.TickerCheckboxFilledPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerCheckboxFilledPreview$lambda$1;
                }
            });
        }
    }

    public static final void TickerCheckboxPartialPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2068705139);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerCheckboxPartialPreview)47@1432L76:TickerCheckbox.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2068705139, i, -1, "com.moneyfarm.ds.composables.TickerCheckboxPartialPreview (TickerCheckbox.kt:46)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TickerCheckboxKt.INSTANCE.m11907getLambda$1537053713$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerCheckboxKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerCheckboxPartialPreview$lambda$2;
                    TickerCheckboxPartialPreview$lambda$2 = TickerCheckboxKt.TickerCheckboxPartialPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerCheckboxPartialPreview$lambda$2;
                }
            });
        }
    }

    public static final void TickerCheckboxEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-488405529);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerCheckboxEmptyPreview)56@1670L74:TickerCheckbox.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-488405529, i, -1, "com.moneyfarm.ds.composables.TickerCheckboxEmptyPreview (TickerCheckbox.kt:55)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TickerCheckboxKt.INSTANCE.m11908getLambda$156962461$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerCheckboxKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerCheckboxEmptyPreview$lambda$3;
                    TickerCheckboxEmptyPreview$lambda$3 = TickerCheckboxKt.TickerCheckboxEmptyPreview$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerCheckboxEmptyPreview$lambda$3;
                }
            });
        }
    }
}
