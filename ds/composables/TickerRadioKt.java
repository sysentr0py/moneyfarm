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
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TickerRadio.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"TickerRadio", "", "checked", "", "(ZLandroidx/compose/runtime/Composer;I)V", "TickerRadioCheckedPreview", "(Landroidx/compose/runtime/Composer;I)V", "TickerRadioEmptyPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TickerRadioKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerRadio$lambda$0(boolean z, int i, Composer composer, int i2) {
        TickerRadio(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerRadioCheckedPreview$lambda$1(int i, Composer composer, int i2) {
        TickerRadioCheckedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerRadioEmptyPreview$lambda$2(int i, Composer composer, int i2) {
        TickerRadioEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TickerRadio(final boolean z, Composer composer, final int i) {
        int i2;
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1824911238);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerRadio)N(checked)22@642L182,20@576L289:TickerRadio.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1824911238, i2, -1, "com.moneyfarm.ds.composables.TickerRadio (TickerRadio.kt:19)");
            }
            Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(24));
            if (z) {
                i3 = R.drawable.ic_radio_button_filled;
            } else {
                i3 = R.drawable.ic_radio_button_empty;
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(i3, startRestartGroup, 0), (String) null, m1273size3ABfNKs, (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, startRestartGroup, 432, MenuKt.InTransitionDuration);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerRadioKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerRadio$lambda$0;
                    TickerRadio$lambda$0 = TickerRadioKt.TickerRadio$lambda$0(z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerRadio$lambda$0;
                }
            });
        }
    }

    public static final void TickerRadioCheckedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(473283003);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerRadioCheckedPreview)36@1020L58:TickerRadio.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(473283003, i, -1, "com.moneyfarm.ds.composables.TickerRadioCheckedPreview (TickerRadio.kt:35)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TickerRadioKt.INSTANCE.m11917getLambda$611302601$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerRadioKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerRadioCheckedPreview$lambda$1;
                    TickerRadioCheckedPreview$lambda$1 = TickerRadioKt.TickerRadioCheckedPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerRadioCheckedPreview$lambda$1;
                }
            });
        }
    }

    public static final void TickerRadioEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-216551135);
        ComposerKt.sourceInformation(startRestartGroup, "C(TickerRadioEmptyPreview)45@1231L59:TickerRadio.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-216551135, i, -1, "com.moneyfarm.ds.composables.TickerRadioEmptyPreview (TickerRadio.kt:44)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TickerRadioKt.INSTANCE.m11916getLambda$1589745251$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TickerRadioKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TickerRadioEmptyPreview$lambda$2;
                    TickerRadioEmptyPreview$lambda$2 = TickerRadioKt.TickerRadioEmptyPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TickerRadioEmptyPreview$lambda$2;
                }
            });
        }
    }
}
