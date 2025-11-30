package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.ColorsKt;
import androidx.compose.material.DrawerDefaults;
import androidx.compose.material.FabPosition;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.ScaffoldState;
import androidx.compose.material.SnackbarHostState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: MfScaffold.kt */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¦\u0002\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0013\b\u0002\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\n2\u0013\b\u0002\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\n2\u0019\b\u0002\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\n2\u0013\b\u0002\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132 \b\u0002\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r¢\u0006\u0002\b\n¢\u0006\u0002\b\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010!\u001a\u00020\u001d2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"MfScaffold", "", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material/ScaffoldState;", "topBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "bottomBar", "snackbarHost", "Lkotlin/Function1;", "Landroidx/compose/material/SnackbarHostState;", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "isFloatingActionButtonDocked", "", "drawerContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "drawerGesturesEnabled", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerElevation", "Landroidx/compose/ui/unit/Dp;", "drawerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "drawerScrimColor", "backgroundColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "MfScaffold-u4IkXBM", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfScaffoldKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfScaffold_u4IkXBM$lambda$0(WindowInsets windowInsets, Modifier modifier, ScaffoldState scaffoldState, Function2 function2, Function2 function22, Function3 function3, Function2 function23, int i, boolean z, Function3 function32, boolean z2, Shape shape, float f, long j, long j2, long j3, long j4, long j5, Function3 function33, int i2, int i3, int i4, Composer composer, int i5) {
        m12096MfScaffoldu4IkXBM(windowInsets, modifier, scaffoldState, function2, function22, function3, function23, i, z, function32, z2, shape, f, j, j2, j3, j4, j5, function33, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d2, code lost:
    
        if (r4.changed(r53) == false) goto L159;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ff  */
    /* renamed from: MfScaffold-u4IkXBM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12096MfScaffoldu4IkXBM(WindowInsets windowInsets, Modifier modifier, ScaffoldState scaffoldState, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function23, int i, boolean z, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, boolean z2, Shape shape, float f, long j, long j2, long j3, long j4, long j5, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        ScaffoldState scaffoldState2;
        int i6;
        int i7;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i8;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function33;
        int i9;
        Function2<? super Composer, ? super Integer, Unit> function25;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j6;
        Composer composer2;
        final WindowInsets windowInsets2;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        final boolean z3;
        final long j7;
        final long j8;
        final long j9;
        final long j10;
        final Modifier modifier3;
        final ScaffoldState scaffoldState3;
        final int i17;
        final Shape shape2;
        final float f2;
        final long j11;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function34;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function35;
        final boolean z4;
        ScopeUpdateScope endRestartGroup;
        int i18;
        WindowInsets windowInsets3;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function36;
        CornerBasedShape cornerBasedShape;
        float f3;
        long j12;
        Function2<? super Composer, ? super Integer, Unit> function29;
        long j13;
        long j14;
        boolean z5;
        int i19;
        long j15;
        long j16;
        Function2<? super Composer, ? super Integer, Unit> function210;
        long j17;
        Function2<? super Composer, ? super Integer, Unit> function211;
        int i20;
        ScaffoldState scaffoldState4;
        int i21;
        boolean z6;
        long j18;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function37;
        Function2<? super Composer, ? super Integer, Unit> function212;
        boolean z7;
        Shape shape3;
        long j19;
        Modifier modifier4;
        float f4;
        Function2<? super Composer, ? super Integer, Unit> function213;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-426817893);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfScaffold)N(contentWindowInsets,modifier,scaffoldState,topBar,bottomBar,snackbarHost,floatingActionButton,floatingActionButtonPosition:c#material.FabPosition,isFloatingActionButtonDocked,drawerContent,drawerGesturesEnabled,drawerShape,drawerElevation:c#ui.unit.Dp,drawerBackgroundColor:c#ui.graphics.Color,drawerContentColor:c#ui.graphics.Color,drawerScrimColor:c#ui.graphics.Color,backgroundColor:c#ui.graphics.Color,contentColor:c#ui.graphics.Color,content)119@6732L416:MfScaffold.kt#o4hur0");
        if ((i2 & 6) == 0) {
            if ((i4 & 1) == 0 && startRestartGroup.changed(windowInsets)) {
                i26 = 4;
                i5 = i26 | i2;
            }
            i26 = 2;
            i5 = i26 | i2;
        } else {
            i5 = i2;
        }
        int i27 = i4 & 2;
        if (i27 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i5 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i2 & 384) != 0) {
                if ((i4 & 4) == 0) {
                    scaffoldState2 = scaffoldState;
                    if (startRestartGroup.changed(scaffoldState2)) {
                        i25 = 256;
                        i5 |= i25;
                    }
                } else {
                    scaffoldState2 = scaffoldState;
                }
                i25 = 128;
                i5 |= i25;
            } else {
                scaffoldState2 = scaffoldState;
            }
            i6 = i4 & 8;
            int i28 = 1024;
            if (i6 == 0) {
                i5 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i5 |= startRestartGroup.changedInstance(function2) ? 2048 : 1024;
                i7 = i4 & 16;
                int i29 = 16384;
                if (i7 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    function24 = function22;
                    i5 |= startRestartGroup.changedInstance(function24) ? 16384 : 8192;
                    i8 = i4 & 32;
                    if (i8 == 0) {
                        i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        function33 = function3;
                    } else {
                        function33 = function3;
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i5 |= startRestartGroup.changedInstance(function33) ? 131072 : 65536;
                        }
                    }
                    i9 = i4 & 64;
                    if (i9 == 0) {
                        i5 |= 1572864;
                        function25 = function23;
                    } else {
                        function25 = function23;
                        if ((i2 & 1572864) == 0) {
                            i5 |= startRestartGroup.changedInstance(function25) ? 1048576 : 524288;
                        }
                    }
                    if ((i2 & 12582912) != 0) {
                        if ((i4 & 128) == 0) {
                            i10 = i;
                            if (startRestartGroup.changed(i10)) {
                                i24 = 8388608;
                                i5 |= i24;
                            }
                        } else {
                            i10 = i;
                        }
                        i24 = 4194304;
                        i5 |= i24;
                    } else {
                        i10 = i;
                    }
                    i11 = i4 & 256;
                    if (i11 == 0) {
                        i5 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        i5 |= startRestartGroup.changed(z) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    i12 = i4 & 512;
                    if (i12 == 0) {
                        i5 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        i13 = i12;
                        i5 |= startRestartGroup.changedInstance(function32) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                        i14 = i4 & 1024;
                        if (i14 != 0) {
                            i16 = i3 | 6;
                            i15 = i14;
                        } else if ((i3 & 6) == 0) {
                            i15 = i14;
                            i16 = i3 | (startRestartGroup.changed(z2) ? 4 : 2);
                        } else {
                            i15 = i14;
                            i16 = i3;
                        }
                        if ((i3 & 48) == 0) {
                            if ((i4 & 2048) == 0 && startRestartGroup.changed(shape)) {
                                i23 = 32;
                                i16 |= i23;
                            }
                            i23 = 16;
                            i16 |= i23;
                        }
                        if ((i3 & 384) == 0) {
                            if ((i4 & 4096) == 0 && startRestartGroup.changed(f)) {
                                i22 = 256;
                                i16 |= i22;
                            }
                            i22 = 128;
                            i16 |= i22;
                        }
                        if ((i3 & 3072) == 0) {
                            j6 = j;
                            if ((i4 & 8192) == 0 && startRestartGroup.changed(j6)) {
                                i28 = 2048;
                            }
                            i16 |= i28;
                        } else {
                            j6 = j;
                        }
                        if ((i3 & 24576) == 0) {
                            if ((i4 & 16384) != 0) {
                            }
                            i29 = 8192;
                            i16 |= i29;
                        }
                        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i16 |= ((i4 & 32768) == 0 && startRestartGroup.changed(j3)) ? 131072 : 65536;
                        }
                        if ((i3 & 1572864) == 0) {
                            i16 |= ((i4 & 65536) == 0 && startRestartGroup.changed(j4)) ? 1048576 : 524288;
                        }
                        if ((i3 & 12582912) == 0) {
                            i16 |= ((i4 & 131072) == 0 && startRestartGroup.changed(j5)) ? 8388608 : 4194304;
                        }
                        if ((i3 & 100663296) == 0) {
                            i16 |= startRestartGroup.changedInstance(content) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                        }
                        if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i16 & 38347923) != 38347922, i5 & 1)) {
                            startRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(startRestartGroup, "100@5704L11,102@5787L23,111@6297L6,113@6412L6,114@6460L38,115@6545L10,116@6600L6,117@6645L32");
                            if ((i2 & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                                if ((i4 & 1) != 0) {
                                    i18 = -29360129;
                                    windowInsets3 = WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, startRestartGroup, 6);
                                    i5 &= -15;
                                } else {
                                    i18 = -29360129;
                                    windowInsets3 = windowInsets;
                                }
                                if (i27 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                    scaffoldState2 = ScaffoldKt.rememberScaffoldState(null, null, startRestartGroup, 0, 3);
                                }
                                Function2<? super Composer, ? super Integer, Unit> m11693getLambda$1204421105$designSystem_playStoreRelease = i6 != 0 ? ComposableSingletons$MfScaffoldKt.INSTANCE.m11693getLambda$1204421105$designSystem_playStoreRelease() : function2;
                                if (i7 != 0) {
                                    function24 = ComposableSingletons$MfScaffoldKt.INSTANCE.getLambda$523516671$designSystem_playStoreRelease();
                                }
                                if (i8 != 0) {
                                    function33 = ComposableSingletons$MfScaffoldKt.INSTANCE.m11694getLambda$1341532910$designSystem_playStoreRelease();
                                }
                                if (i9 != 0) {
                                    function25 = ComposableSingletons$MfScaffoldKt.INSTANCE.getLambda$1435867423$designSystem_playStoreRelease();
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= i18;
                                    i10 = FabPosition.INSTANCE.m2417getEnd5ygKITE();
                                }
                                boolean z8 = i11 != 0 ? false : z;
                                function36 = i13 != 0 ? null : function32;
                                boolean z9 = i15 != 0 ? true : z2;
                                if ((i4 & 2048) != 0) {
                                    windowInsets = windowInsets3;
                                    cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, MaterialTheme.$stable).getLarge();
                                    i16 &= -113;
                                } else {
                                    windowInsets = windowInsets3;
                                    cornerBasedShape = shape;
                                }
                                int i30 = i16;
                                Shape shape4 = cornerBasedShape;
                                if ((i4 & 4096) != 0) {
                                    f3 = DrawerDefaults.INSTANCE.m2376getElevationD9Ej5fM();
                                    i30 &= -897;
                                } else {
                                    f3 = f;
                                }
                                float f5 = f3;
                                if ((i4 & 8192) != 0) {
                                    j6 = MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable).m2341getSurface0d7_KjU();
                                    i30 &= -7169;
                                }
                                if ((i4 & 16384) != 0) {
                                    j12 = ColorsKt.m2355contentColorForek8zF_U(j6, startRestartGroup, (i30 >> 9) & 14);
                                    i30 &= -57345;
                                } else {
                                    j12 = j2;
                                }
                                if ((32768 & i4) != 0) {
                                    function29 = m11693getLambda$1204421105$designSystem_playStoreRelease;
                                    j13 = DrawerDefaults.INSTANCE.getScrimColor(startRestartGroup, DrawerDefaults.$stable);
                                    i30 &= -458753;
                                } else {
                                    function29 = m11693getLambda$1204421105$designSystem_playStoreRelease;
                                    j13 = j3;
                                }
                                long j20 = j13;
                                if ((i4 & 65536) != 0) {
                                    j14 = MaterialTheme.INSTANCE.getColors(startRestartGroup, MaterialTheme.$stable).m2330getBackground0d7_KjU();
                                    i30 &= -3670017;
                                } else {
                                    j14 = j4;
                                }
                                if ((i4 & 131072) != 0) {
                                    z5 = z8;
                                    long m2355contentColorForek8zF_U = ColorsKt.m2355contentColorForek8zF_U(j14, startRestartGroup, (i30 >> 18) & 14);
                                    int i31 = i30 & i18;
                                    function210 = function29;
                                    composer2 = startRestartGroup;
                                    function211 = function24;
                                    i21 = i10;
                                    j15 = j12;
                                    j17 = m2355contentColorForek8zF_U;
                                    j16 = j14;
                                    i19 = i31;
                                    i20 = i5;
                                    scaffoldState4 = scaffoldState2;
                                } else {
                                    z5 = z8;
                                    long j21 = j14;
                                    i19 = i30;
                                    j15 = j12;
                                    j16 = j21;
                                    function210 = function29;
                                    j17 = j5;
                                    composer2 = startRestartGroup;
                                    function211 = function24;
                                    i20 = i5;
                                    scaffoldState4 = scaffoldState2;
                                    i21 = i10;
                                }
                                z6 = z5;
                                j18 = j6;
                                function37 = function33;
                                function212 = function25;
                                z7 = z9;
                                shape3 = shape4;
                                j19 = j20;
                                modifier4 = modifier2;
                                f4 = f5;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                if ((i4 & 1) != 0) {
                                    i5 &= -15;
                                }
                                if ((i4 & 4) != 0) {
                                    i5 &= -897;
                                }
                                if ((i4 & 128) != 0) {
                                    i5 &= -29360129;
                                }
                                if ((i4 & 2048) != 0) {
                                    i16 &= -113;
                                }
                                i19 = i16;
                                if ((i4 & 4096) != 0) {
                                    i19 &= -897;
                                }
                                if ((i4 & 8192) != 0) {
                                    i19 &= -7169;
                                }
                                if ((i4 & 16384) != 0) {
                                    i19 &= -57345;
                                }
                                if ((32768 & i4) != 0) {
                                    i19 &= -458753;
                                }
                                if ((i4 & 65536) != 0) {
                                    i19 &= -3670017;
                                }
                                if ((i4 & 131072) != 0) {
                                    i19 &= -29360129;
                                }
                                function210 = function2;
                                function36 = function32;
                                j15 = j2;
                                j19 = j3;
                                j16 = j4;
                                j17 = j5;
                                composer2 = startRestartGroup;
                                function211 = function24;
                                i20 = i5;
                                modifier4 = modifier2;
                                scaffoldState4 = scaffoldState2;
                                i21 = i10;
                                z6 = z;
                                f4 = f;
                                j18 = j6;
                                function37 = function33;
                                function212 = function25;
                                z7 = z2;
                                shape3 = shape;
                            }
                            composer2.endDefaults();
                            ScaffoldState scaffoldState5 = scaffoldState4;
                            if (ComposerKt.isTraceInProgress()) {
                                function213 = function210;
                                ComposerKt.traceEventStart(-426817893, i20, i19, "com.moneyfarm.ds.composables.MfScaffold (MfScaffold.kt:119)");
                            } else {
                                function213 = function210;
                            }
                            int i32 = i20 & 2147483646;
                            int i33 = i19 & 268435454;
                            WindowInsets windowInsets4 = windowInsets;
                            Modifier modifier5 = modifier4;
                            Function2<? super Composer, ? super Integer, Unit> function214 = function213;
                            ScaffoldKt.m2510Scaffoldu4IkXBM(windowInsets4, modifier5, scaffoldState5, function214, function211, function37, function212, i21, z6, function36, z7, shape3, f4, j18, j15, j19, j16, j17, content, composer2, i32, i33, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            j10 = j17;
                            j9 = j16;
                            j8 = j19;
                            j7 = j15;
                            j11 = j18;
                            f2 = f4;
                            shape2 = shape3;
                            z4 = z7;
                            function35 = function36;
                            z3 = z6;
                            i17 = i21;
                            function28 = function212;
                            function34 = function37;
                            function27 = function211;
                            function26 = function214;
                            scaffoldState3 = scaffoldState5;
                            modifier3 = modifier5;
                            windowInsets2 = windowInsets4;
                        } else {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            windowInsets2 = windowInsets;
                            function26 = function2;
                            z3 = z;
                            j7 = j2;
                            j8 = j3;
                            j9 = j4;
                            j10 = j5;
                            modifier3 = modifier2;
                            scaffoldState3 = scaffoldState2;
                            i17 = i10;
                            shape2 = shape;
                            f2 = f;
                            j11 = j6;
                            function27 = function24;
                            function34 = function33;
                            function28 = function25;
                            function35 = function32;
                            z4 = z2;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfScaffoldKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MfScaffold_u4IkXBM$lambda$0;
                                    MfScaffold_u4IkXBM$lambda$0 = MfScaffoldKt.MfScaffold_u4IkXBM$lambda$0(WindowInsets.this, modifier3, scaffoldState3, function26, function27, function34, function28, i17, z3, function35, z4, shape2, f2, j11, j7, j8, j9, j10, content, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                    return MfScaffold_u4IkXBM$lambda$0;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 = i12;
                    i14 = i4 & 1024;
                    if (i14 != 0) {
                    }
                    if ((i3 & 48) == 0) {
                    }
                    if ((i3 & 384) == 0) {
                    }
                    if ((i3 & 3072) == 0) {
                    }
                    if ((i3 & 24576) == 0) {
                    }
                    if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    }
                    if ((i3 & 1572864) == 0) {
                    }
                    if ((i3 & 12582912) == 0) {
                    }
                    if ((i3 & 100663296) == 0) {
                    }
                    if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i16 & 38347923) != 38347922, i5 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                function24 = function22;
                i8 = i4 & 32;
                if (i8 == 0) {
                }
                i9 = i4 & 64;
                if (i9 == 0) {
                }
                if ((i2 & 12582912) != 0) {
                }
                i11 = i4 & 256;
                if (i11 == 0) {
                }
                i12 = i4 & 512;
                if (i12 == 0) {
                }
                i13 = i12;
                i14 = i4 & 1024;
                if (i14 != 0) {
                }
                if ((i3 & 48) == 0) {
                }
                if ((i3 & 384) == 0) {
                }
                if ((i3 & 3072) == 0) {
                }
                if ((i3 & 24576) == 0) {
                }
                if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i3 & 1572864) == 0) {
                }
                if ((i3 & 12582912) == 0) {
                }
                if ((i3 & 100663296) == 0) {
                }
                if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i16 & 38347923) != 38347922, i5 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i7 = i4 & 16;
            int i292 = 16384;
            if (i7 != 0) {
            }
            function24 = function22;
            i8 = i4 & 32;
            if (i8 == 0) {
            }
            i9 = i4 & 64;
            if (i9 == 0) {
            }
            if ((i2 & 12582912) != 0) {
            }
            i11 = i4 & 256;
            if (i11 == 0) {
            }
            i12 = i4 & 512;
            if (i12 == 0) {
            }
            i13 = i12;
            i14 = i4 & 1024;
            if (i14 != 0) {
            }
            if ((i3 & 48) == 0) {
            }
            if ((i3 & 384) == 0) {
            }
            if ((i3 & 3072) == 0) {
            }
            if ((i3 & 24576) == 0) {
            }
            if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i3 & 1572864) == 0) {
            }
            if ((i3 & 12582912) == 0) {
            }
            if ((i3 & 100663296) == 0) {
            }
            if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i16 & 38347923) != 38347922, i5 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i2 & 384) != 0) {
        }
        i6 = i4 & 8;
        int i282 = 1024;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        int i2922 = 16384;
        if (i7 != 0) {
        }
        function24 = function22;
        i8 = i4 & 32;
        if (i8 == 0) {
        }
        i9 = i4 & 64;
        if (i9 == 0) {
        }
        if ((i2 & 12582912) != 0) {
        }
        i11 = i4 & 256;
        if (i11 == 0) {
        }
        i12 = i4 & 512;
        if (i12 == 0) {
        }
        i13 = i12;
        i14 = i4 & 1024;
        if (i14 != 0) {
        }
        if ((i3 & 48) == 0) {
        }
        if ((i3 & 384) == 0) {
        }
        if ((i3 & 3072) == 0) {
        }
        if ((i3 & 24576) == 0) {
        }
        if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i3 & 1572864) == 0) {
        }
        if ((i3 & 12582912) == 0) {
        }
        if ((i3 & 100663296) == 0) {
        }
        if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i16 & 38347923) != 38347922, i5 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }
}
