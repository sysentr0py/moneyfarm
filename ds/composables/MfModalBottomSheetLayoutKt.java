package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.ModalBottomSheetDefaults;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: MfModalBottomSheetLayout.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u008f\u0001\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"MfModalBottomSheetLayout", "", "sheetContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "sheetState", "Landroidx/compose/material/ModalBottomSheetState;", "sheetGesturesEnabled", "", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetElevation", "Landroidx/compose/ui/unit/Dp;", "sheetBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "scrimColor", "content", "MfModalBottomSheetLayout-o05iCJo", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material/ModalBottomSheetState;ZLandroidx/compose/ui/graphics/Shape;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "MfModalBottomSheetLayoutPreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfModalBottomSheetLayoutKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfModalBottomSheetLayoutPreview$lambda$3(int i, Composer composer, int i2) {
        MfModalBottomSheetLayoutPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfModalBottomSheetLayout_o05iCJo$lambda$2(Function2 function2, Modifier modifier, WindowInsets windowInsets, ModalBottomSheetState modalBottomSheetState, boolean z, Shape shape, float f, long j, long j2, long j3, Function2 function22, int i, int i2, int i3, Composer composer, int i4) {
        m12094MfModalBottomSheetLayouto05iCJo(function2, modifier, windowInsets, modalBottomSheetState, z, shape, f, j, j2, j3, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0165  */
    /* renamed from: MfModalBottomSheetLayout-o05iCJo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12094MfModalBottomSheetLayouto05iCJo(final Function2<? super Composer, ? super Integer, Unit> sheetContent, Modifier modifier, WindowInsets windowInsets, ModalBottomSheetState modalBottomSheetState, boolean z, Shape shape, float f, long j, long j2, long j3, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        WindowInsets windowInsets2;
        int i5;
        boolean z2;
        RoundedCornerShape roundedCornerShape;
        float f2;
        int i6;
        int i7;
        final boolean z3;
        final Shape shape2;
        final Modifier modifier3;
        final WindowInsets windowInsets3;
        final float f3;
        final ModalBottomSheetState modalBottomSheetState2;
        final long j4;
        final long j5;
        final long j6;
        ScopeUpdateScope endRestartGroup;
        WindowInsets windowInsets4;
        Modifier modifier4;
        int i8;
        int i9;
        int i10;
        Composer composer2;
        int i11;
        ModalBottomSheetState modalBottomSheetState3;
        float f4;
        long j7;
        long j8;
        ModalBottomSheetState modalBottomSheetState4;
        WindowInsets windowInsets5;
        long j9;
        long j10;
        long j11;
        Shape shape3;
        Modifier modifier5;
        int i12;
        int i13;
        int i14;
        int i15;
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-837977863);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfModalBottomSheetLayout)N(sheetContent,modifier,windowInsets,sheetState,sheetGesturesEnabled,sheetShape,sheetElevation:c#ui.unit.Dp,sheetBackgroundColor:c#ui.graphics.Color,sheetContentColor:c#ui.graphics.Color,scrimColor:c#ui.graphics.Color,content)70@3146L1116,69@3099L1518:MfModalBottomSheetLayout.kt#o4hur0");
        if ((i & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(sheetContent) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i16 = i3 & 2;
        if (i16 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) != 0) {
                if ((i3 & 4) == 0) {
                    windowInsets2 = windowInsets;
                    if (startRestartGroup.changed(windowInsets2)) {
                        i15 = 256;
                        i4 |= i15;
                    }
                } else {
                    windowInsets2 = windowInsets;
                }
                i15 = 128;
                i4 |= i15;
            } else {
                windowInsets2 = windowInsets;
            }
            if ((i & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    if ((i & 4096) == 0 ? startRestartGroup.changed(modalBottomSheetState) : startRestartGroup.changedInstance(modalBottomSheetState)) {
                        i14 = 2048;
                        i4 |= i14;
                    }
                }
                i14 = 1024;
                i4 |= i14;
            }
            i5 = i3 & 16;
            if (i5 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                z2 = z;
                i4 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    roundedCornerShape = shape;
                    i4 |= ((i3 & 32) == 0 && startRestartGroup.changed(roundedCornerShape)) ? 131072 : 65536;
                } else {
                    roundedCornerShape = shape;
                }
                if ((i & 1572864) == 0) {
                    f2 = f;
                    i4 |= ((i3 & 64) == 0 && startRestartGroup.changed(f2)) ? 1048576 : 524288;
                } else {
                    f2 = f;
                }
                if ((i & 12582912) == 0) {
                    i6 = i16;
                    if ((i3 & 128) == 0 && startRestartGroup.changed(j)) {
                        i13 = 8388608;
                        i4 |= i13;
                    }
                    i13 = 4194304;
                    i4 |= i13;
                } else {
                    i6 = i16;
                }
                if ((i & 100663296) == 0) {
                    if ((i3 & 256) == 0 && startRestartGroup.changed(j2)) {
                        i12 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        i4 |= i12;
                    }
                    i12 = 33554432;
                    i4 |= i12;
                }
                if ((805306368 & i) == 0) {
                    i4 |= ((i3 & 512) == 0 && startRestartGroup.changed(j3)) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                }
                if ((i2 & 6) == 0) {
                    i7 = i2 | (startRestartGroup.changedInstance(content) ? 4 : 2);
                } else {
                    i7 = i2;
                }
                if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 3) != 2, i4 & 1)) {
                    startRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(startRestartGroup, "56@2497L11,58@2558L37,62@2827L6,63@2888L37");
                    if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            i4 &= -29360129;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                        }
                        if ((i3 & 512) != 0) {
                            i4 &= -1879048193;
                        }
                        modalBottomSheetState4 = modalBottomSheetState;
                        j9 = j;
                        j11 = j2;
                        j10 = j3;
                        i9 = 6;
                        i10 = i7;
                        shape3 = roundedCornerShape;
                        modifier5 = modifier2;
                        composer2 = startRestartGroup;
                        i11 = i4;
                        windowInsets5 = windowInsets2;
                    } else {
                        Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            windowInsets4 = WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, startRestartGroup, 6);
                        } else {
                            windowInsets4 = windowInsets2;
                        }
                        if ((i3 & 8) != 0) {
                            int i17 = i4;
                            composer2 = startRestartGroup;
                            modifier4 = companion;
                            i8 = -1879048193;
                            i9 = 6;
                            i10 = i7;
                            modalBottomSheetState3 = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, false, composer2, 6, 14);
                            i11 = i17 & (-7169);
                        } else {
                            modifier4 = companion;
                            i8 = -1879048193;
                            i9 = 6;
                            i10 = i7;
                            composer2 = startRestartGroup;
                            i11 = i4;
                            modalBottomSheetState3 = modalBottomSheetState;
                        }
                        boolean z4 = i5 != 0 ? true : z;
                        if ((i3 & 32) != 0) {
                            float f5 = 16;
                            roundedCornerShape = RoundedCornerShapeKt.m1588RoundedCornerShapea9UjIt4$default(Dp.m8848constructorimpl(f5), Dp.m8848constructorimpl(f5), 0.0f, 0.0f, 12, null);
                            i11 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            f4 = ModalBottomSheetDefaults.INSTANCE.m2444getElevationD9Ej5fM();
                            i11 &= -3670017;
                        } else {
                            f4 = f2;
                        }
                        if ((i3 & 128) != 0) {
                            j7 = MoneyfarmTheme.INSTANCE.getColors(composer2, i9).getSpace().getSurface().m12638getRegular0d7_KjU();
                            i11 &= -29360129;
                        } else {
                            j7 = j;
                        }
                        if ((i3 & 256) != 0) {
                            j8 = ColorsKt.m2355contentColorForek8zF_U(j7, composer2, (i11 >> 21) & 14);
                            i11 &= -234881025;
                        } else {
                            j8 = j2;
                        }
                        if ((i3 & 512) != 0) {
                            MfModalBottomSheetLayoutDefaults mfModalBottomSheetLayoutDefaults = MfModalBottomSheetLayoutDefaults.INSTANCE;
                            int i18 = i11 & i8;
                            boolean z5 = z4;
                            modalBottomSheetState4 = modalBottomSheetState3;
                            windowInsets5 = windowInsets4;
                            j9 = j7;
                            z2 = z5;
                            i11 = i18;
                            j10 = ColorKt.Color(2566914048L);
                        } else {
                            boolean z6 = z4;
                            modalBottomSheetState4 = modalBottomSheetState3;
                            windowInsets5 = windowInsets4;
                            j9 = j7;
                            z2 = z6;
                            j10 = j3;
                        }
                        j11 = j8;
                        f2 = f4;
                        shape3 = roundedCornerShape;
                        modifier5 = modifier4;
                    }
                    composer2.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-837977863, i11, i10, "com.moneyfarm.ds.composables.MfModalBottomSheetLayout (MfModalBottomSheetLayout.kt:66)");
                    }
                    final WindowInsets m1301onlybOOhFvg = WindowInsetsKt.m1301onlybOOhFvg(windowInsets5, WindowInsetsSides.INSTANCE.m1329getTopJoeWqyM());
                    ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-47436021, true, new Function3() { // from class: com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit MfModalBottomSheetLayout_o05iCJo$lambda$1;
                            MfModalBottomSheetLayout_o05iCJo$lambda$1 = MfModalBottomSheetLayoutKt.MfModalBottomSheetLayout_o05iCJo$lambda$1(WindowInsets.this, sheetContent, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return MfModalBottomSheetLayout_o05iCJo$lambda$1;
                        }
                    }, composer2, 54);
                    int i19 = i11 >> 3;
                    int i20 = (i11 & b.p) | 6 | (ModalBottomSheetState.$stable << 6) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (i19 & 234881024) | ((i10 << 27) & 1879048192);
                    startRestartGroup = composer2;
                    j4 = j9;
                    Modifier modifier6 = modifier5;
                    WindowInsets windowInsets6 = windowInsets5;
                    modalBottomSheetState2 = modalBottomSheetState4;
                    shape2 = shape3;
                    z3 = z2;
                    f3 = f2;
                    j5 = j11;
                    j6 = j10;
                    ModalBottomSheetKt.m2450ModalBottomSheetLayoutGs3lGvM(rememberComposableLambda, modifier6, modalBottomSheetState2, z3, shape2, f3, j4, j5, j6, content, startRestartGroup, i20, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier6;
                    windowInsets3 = windowInsets6;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    z3 = z;
                    shape2 = roundedCornerShape;
                    modifier3 = modifier2;
                    windowInsets3 = windowInsets2;
                    f3 = f2;
                    modalBottomSheetState2 = modalBottomSheetState;
                    j4 = j;
                    j5 = j2;
                    j6 = j3;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit MfModalBottomSheetLayout_o05iCJo$lambda$2;
                            MfModalBottomSheetLayout_o05iCJo$lambda$2 = MfModalBottomSheetLayoutKt.MfModalBottomSheetLayout_o05iCJo$lambda$2(Function2.this, modifier3, windowInsets3, modalBottomSheetState2, z3, shape2, f3, j4, j5, j6, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return MfModalBottomSheetLayout_o05iCJo$lambda$2;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i & 1572864) == 0) {
            }
            if ((i & 12582912) == 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if ((805306368 & i) == 0) {
            }
            if ((i2 & 6) == 0) {
            }
            if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 3) != 2, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) == 0) {
        }
        i5 = i3 & 16;
        if (i5 == 0) {
        }
        z2 = z;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if ((i2 & 6) == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 306783379) == 306783378 || (i7 & 3) != 2, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfModalBottomSheetLayout_o05iCJo$lambda$1(WindowInsets windowInsets, Function2 function2, ColumnScope ModalBottomSheetLayout, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ModalBottomSheetLayout, "$this$ModalBottomSheetLayout");
        ComposerKt.sourceInformation(composer, "C74@3286L966,71@3160L1092:MfModalBottomSheetLayout.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-47436021, i, -1, "com.moneyfarm.ds.composables.MfModalBottomSheetLayout.<anonymous> (MfModalBottomSheetLayout.kt:71)");
            }
            Modifier consumeWindowInsets = WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, windowInsets);
            ComposerKt.sourceInformationMarkerStart(composer, 1658629521, "CC(remember):MfModalBottomSheetLayout.kt#9igjgp");
            boolean changed = composer.changed(windowInsets);
            MfModalBottomSheetLayoutKt$MfModalBottomSheetLayout$1$1$1 rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new MfModalBottomSheetLayoutKt$MfModalBottomSheetLayout$1$1$1(windowInsets);
                composer.updateRememberedValue(rememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, consumeWindowInsets);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            function2.invoke(composer, 0);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void MfModalBottomSheetLayoutPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(42502884);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfModalBottomSheetLayoutPreview)114@4800L799:MfModalBottomSheetLayout.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(42502884, i, -1, "com.moneyfarm.ds.composables.MfModalBottomSheetLayoutPreview (MfModalBottomSheetLayout.kt:114)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MfModalBottomSheetLayoutKt.INSTANCE.getLambda$252393448$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfModalBottomSheetLayoutPreview$lambda$3;
                    MfModalBottomSheetLayoutPreview$lambda$3 = MfModalBottomSheetLayoutKt.MfModalBottomSheetLayoutPreview$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfModalBottomSheetLayoutPreview$lambda$3;
                }
            });
        }
    }
}
