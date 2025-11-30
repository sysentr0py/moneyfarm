package com.moneyfarm.ds.theme;

import android.content.Context;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.Colors;
import androidx.compose.material.ContentAlphaKt;
import androidx.compose.material.MaterialThemeKt;
import androidx.compose.material.RippleConfiguration;
import androidx.compose.material.RippleKt;
import androidx.compose.material.ripple.RippleAlpha;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.Iconics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoneyfarmTheme.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aH\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0014\u0010\u0018\u001a\u00020\u0019*\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0003H\u0000\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u001b"}, d2 = {"MoneyfarmTheme", "", "darkTheme", "", "moneyfarmColors", "Lcom/moneyfarm/ds/theme/MoneyfarmColors;", "moneyfarmShapes", "Lcom/moneyfarm/ds/theme/MoneyfarmShapes;", "moneyfarmTypography", "Lcom/moneyfarm/ds/theme/MoneyfarmTypography;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLcom/moneyfarm/ds/theme/MoneyfarmColors;Lcom/moneyfarm/ds/theme/MoneyfarmShapes;Lcom/moneyfarm/ds/theme/MoneyfarmTypography;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "LocalMoneyfarmTypography", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalMoneyfarmTypography", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalMoneyfarmColors", "getLocalMoneyfarmColors", "LocalMoneyfarmShapes", "getLocalMoneyfarmShapes", "mfRippleConfig", "Landroidx/compose/material/RippleConfiguration;", "toMaterialColors", "Landroidx/compose/material/Colors;", "isLight", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MoneyfarmThemeKt {
    private static final ProvidableCompositionLocal<MoneyfarmTypography> LocalMoneyfarmTypography = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.moneyfarm.ds.theme.MoneyfarmThemeKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MoneyfarmTypography LocalMoneyfarmTypography$lambda$2;
            LocalMoneyfarmTypography$lambda$2 = MoneyfarmThemeKt.LocalMoneyfarmTypography$lambda$2();
            return LocalMoneyfarmTypography$lambda$2;
        }
    });
    private static final ProvidableCompositionLocal<MoneyfarmColors> LocalMoneyfarmColors = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.moneyfarm.ds.theme.MoneyfarmThemeKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MoneyfarmColors LocalMoneyfarmColors$lambda$3;
            LocalMoneyfarmColors$lambda$3 = MoneyfarmThemeKt.LocalMoneyfarmColors$lambda$3();
            return LocalMoneyfarmColors$lambda$3;
        }
    });
    private static final ProvidableCompositionLocal<MoneyfarmShapes> LocalMoneyfarmShapes = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.moneyfarm.ds.theme.MoneyfarmThemeKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MoneyfarmShapes LocalMoneyfarmShapes$lambda$4;
            LocalMoneyfarmShapes$lambda$4 = MoneyfarmThemeKt.LocalMoneyfarmShapes$lambda$4();
            return LocalMoneyfarmShapes$lambda$4;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoneyfarmTheme$lambda$1(boolean z, MoneyfarmColors moneyfarmColors, MoneyfarmShapes moneyfarmShapes, MoneyfarmTypography moneyfarmTypography, Function2 function2, int i, int i2, Composer composer, int i3) {
        MoneyfarmTheme(z, moneyfarmColors, moneyfarmShapes, moneyfarmTypography, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MoneyfarmTheme(boolean z, MoneyfarmColors moneyfarmColors, MoneyfarmShapes moneyfarmShapes, MoneyfarmTypography moneyfarmTypography, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        final boolean z2;
        int i3;
        final MoneyfarmColors moneyfarmColors2;
        MoneyfarmShapes moneyfarmShapes2;
        int i4;
        MoneyfarmTypography moneyfarmTypography2;
        final MoneyfarmColors moneyfarmColors3;
        final MoneyfarmShapes moneyfarmShapes3;
        final MoneyfarmTypography moneyfarmTypography3;
        ScopeUpdateScope endRestartGroup;
        int i5;
        final MoneyfarmTypography moneyfarmTypography4;
        final MoneyfarmShapes moneyfarmShapes4;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1133147359);
        ComposerKt.sourceInformation(startRestartGroup, "C(MoneyfarmTheme)N(darkTheme,moneyfarmColors,moneyfarmShapes,moneyfarmTypography,content)37@1776L1240,33@1568L1450:MoneyfarmTheme.kt#vuipf3");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                z2 = z;
                if (startRestartGroup.changed(z2)) {
                    i7 = 4;
                    i3 = i7 | i;
                }
            } else {
                z2 = z;
            }
            i7 = 2;
            i3 = i7 | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                moneyfarmColors2 = moneyfarmColors;
                if (startRestartGroup.changed(moneyfarmColors2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                moneyfarmColors2 = moneyfarmColors;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            moneyfarmColors2 = moneyfarmColors;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            moneyfarmShapes2 = moneyfarmShapes;
            i3 |= startRestartGroup.changed(moneyfarmShapes2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                moneyfarmTypography2 = moneyfarmTypography;
                i3 |= startRestartGroup.changed(moneyfarmTypography2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(content) ? 16384 : 8192;
                }
                if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(startRestartGroup, "28@1276L21");
                    if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 1) != 0) {
                            i3 &= -15;
                        }
                        if ((i2 & 2) != 0) {
                            i3 &= -113;
                        }
                        moneyfarmShapes4 = moneyfarmShapes2;
                        i5 = i3;
                        moneyfarmTypography4 = moneyfarmTypography2;
                    } else {
                        if ((i2 & 1) != 0) {
                            z2 = DarkThemeKt.isSystemInDarkTheme(startRestartGroup, 0);
                            i3 &= -15;
                        }
                        if ((i2 & 2) != 0) {
                            moneyfarmColors2 = z2 ? MoneyfarmColorsKt.getMoneyfarmColorsDark() : MoneyfarmColorsKt.getMoneyfarmColorsLight();
                            i3 &= -113;
                        }
                        MoneyfarmShapes moneyfarmShapes5 = i8 != 0 ? new MoneyfarmShapes(null, null, null, null, 15, null) : moneyfarmShapes2;
                        if (i4 != 0) {
                            i5 = i3;
                            moneyfarmShapes4 = moneyfarmShapes5;
                            moneyfarmTypography4 = new MoneyfarmTypography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
                        } else {
                            i5 = i3;
                            moneyfarmTypography4 = moneyfarmTypography2;
                            moneyfarmShapes4 = moneyfarmShapes5;
                        }
                    }
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1133147359, i5, -1, "com.moneyfarm.ds.theme.MoneyfarmTheme (MoneyfarmTheme.kt:33)");
                    }
                    MaterialThemeKt.MaterialTheme(toMaterialColors(moneyfarmColors2, !z2), MoneyfarmTypographyKt.toMaterialTypography(moneyfarmTypography4), MoneyfarmShapesKt.toMaterialShapes(moneyfarmShapes4), ComposableLambdaKt.rememberComposableLambda(2065190901, true, new Function2() { // from class: com.moneyfarm.ds.theme.MoneyfarmThemeKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit MoneyfarmTheme$lambda$0;
                            MoneyfarmTheme$lambda$0 = MoneyfarmThemeKt.MoneyfarmTheme$lambda$0(z2, moneyfarmTypography4, moneyfarmColors2, moneyfarmShapes4, content, (Composer) obj, ((Integer) obj2).intValue());
                            return MoneyfarmTheme$lambda$0;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 3072, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    MoneyfarmShapes moneyfarmShapes6 = moneyfarmShapes4;
                    moneyfarmTypography3 = moneyfarmTypography4;
                    moneyfarmColors3 = moneyfarmColors2;
                    moneyfarmShapes3 = moneyfarmShapes6;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    moneyfarmColors3 = moneyfarmColors2;
                    moneyfarmShapes3 = moneyfarmShapes2;
                    moneyfarmTypography3 = moneyfarmTypography2;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.theme.MoneyfarmThemeKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit MoneyfarmTheme$lambda$1;
                            MoneyfarmTheme$lambda$1 = MoneyfarmThemeKt.MoneyfarmTheme$lambda$1(z2, moneyfarmColors3, moneyfarmShapes3, moneyfarmTypography3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return MoneyfarmTheme$lambda$1;
                        }
                    });
                    return;
                }
                return;
            }
            moneyfarmTypography2 = moneyfarmTypography;
            if ((i & 24576) == 0) {
            }
            if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        moneyfarmShapes2 = moneyfarmShapes;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        moneyfarmTypography2 = moneyfarmTypography;
        if ((i & 24576) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MoneyfarmTheme$lambda$0(boolean z, MoneyfarmTypography moneyfarmTypography, MoneyfarmColors moneyfarmColors, MoneyfarmShapes moneyfarmShapes, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C38@1820L7,41@1921L7,45@1998L1012:MoneyfarmTheme.kt#vuipf3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2065190901, i, -1, "com.moneyfarm.ds.theme.MoneyfarmTheme.<anonymous> (MoneyfarmTheme.kt:38)");
            }
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) consume;
            RippleConfiguration mfRippleConfig = mfRippleConfig(z);
            ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = composer.consume(localInspectionMode);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (!((Boolean) consume2).booleanValue()) {
                composer.startReplaceGroup(-1306146291);
            } else {
                composer.startReplaceGroup(-1304228941);
                ComposerKt.sourceInformation(composer, "42@1970L7");
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume3 = composer.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Iconics.init((Context) consume3);
            }
            composer.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{LocalMoneyfarmTypography.provides(moneyfarmTypography), LocalMoneyfarmColors.provides(moneyfarmColors), LocalMoneyfarmShapes.provides(moneyfarmShapes), CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(density.getDensity(), 1.0f)), TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(moneyfarmColors.getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), Color.m6103copywmQWz5c$default(moneyfarmColors.getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null)), ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(1.0f)), RippleKt.getLocalRippleConfiguration().provides(mfRippleConfig)}, (Function2<? super Composer, ? super Integer, Unit>) function2, composer, ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<MoneyfarmTypography> getLocalMoneyfarmTypography() {
        return LocalMoneyfarmTypography;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MoneyfarmTypography LocalMoneyfarmTypography$lambda$2() {
        throw new IllegalStateException("You must add your composable function inside MoneyfarmTheme {}");
    }

    public static final ProvidableCompositionLocal<MoneyfarmColors> getLocalMoneyfarmColors() {
        return LocalMoneyfarmColors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MoneyfarmColors LocalMoneyfarmColors$lambda$3() {
        throw new IllegalStateException("You must add your composable function inside MoneyfarmTheme {}");
    }

    public static final ProvidableCompositionLocal<MoneyfarmShapes> getLocalMoneyfarmShapes() {
        return LocalMoneyfarmShapes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MoneyfarmShapes LocalMoneyfarmShapes$lambda$4() {
        throw new IllegalStateException("You must add your composable function inside MoneyfarmTheme {}");
    }

    private static final RippleConfiguration mfRippleConfig(boolean z) {
        RippleAlpha rippleAlpha = new RippleAlpha(0.2f, 0.2f, 0.2f, 0.2f);
        if (z) {
            return new RippleConfiguration(Color.INSTANCE.m6141getWhite0d7_KjU(), rippleAlpha, null);
        }
        return new RippleConfiguration(Color.INSTANCE.m6130getBlack0d7_KjU(), rippleAlpha, null);
    }

    public static final Colors toMaterialColors(MoneyfarmColors moneyfarmColors, boolean z) {
        Intrinsics.checkNotNullParameter(moneyfarmColors, "<this>");
        long m12618getRegular0d7_KjU = moneyfarmColors.getSpace().getPrimary().m12618getRegular0d7_KjU();
        long m12679getRegular0d7_KjU = moneyfarmColors.getText().getParagraph().m12679getRegular0d7_KjU();
        long m12618getRegular0d7_KjU2 = moneyfarmColors.getSpace().getPrimary().m12618getRegular0d7_KjU();
        long m12679getRegular0d7_KjU2 = moneyfarmColors.getText().getParagraph().m12679getRegular0d7_KjU();
        long m12391getRegular0d7_KjU = moneyfarmColors.getAccent().getToken().getPrimary().m12391getRegular0d7_KjU();
        long m12375getRegular0d7_KjU = moneyfarmColors.getAccent().getOnToken().getPrimary().m12375getRegular0d7_KjU();
        long m12399getRegular0d7_KjU = moneyfarmColors.getAccent().getToken().getSecondary().m12399getRegular0d7_KjU();
        long m12383getRegular0d7_KjU = moneyfarmColors.getAccent().getOnToken().getSecondary().m12383getRegular0d7_KjU();
        return new Colors(m12391getRegular0d7_KjU, moneyfarmColors.getAccent().getToken().getPrimary().m12391getRegular0d7_KjU(), m12399getRegular0d7_KjU, moneyfarmColors.getAccent().getToken().getSecondary().m12399getRegular0d7_KjU(), m12618getRegular0d7_KjU, m12618getRegular0d7_KjU2, moneyfarmColors.getInterface().getFeedback().getNegative().m12547getRegular0d7_KjU(), m12375getRegular0d7_KjU, m12383getRegular0d7_KjU, m12679getRegular0d7_KjU, m12679getRegular0d7_KjU2, moneyfarmColors.getInterface().getOnFeedback().m12597getRegular0d7_KjU(), z, null);
    }
}
