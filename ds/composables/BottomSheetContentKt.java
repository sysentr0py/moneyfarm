package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BottomSheetContent.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\u001ag\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001aÎ\u0001\u0010\u0012\u001a\u00020\u00012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b2\u0092\u0001\u0010\f\u001a\u008d\u0001\u0012N\u0012L\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u000f¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012.\u0012,\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\r¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00012\b\b\u0001\u0010\u001e\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\u001f¨\u0006 ²\u0006\u0015\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\u000fX\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002"}, d2 = {"BottomSheetContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "bottomSheetStyle", "Lcom/moneyfarm/ds/composables/BottomSheetStyle;", "onClosed", "Lkotlin/Function0;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Lcom/moneyfarm/ds/composables/BottomSheetStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomSheetContainer", "canDismiss", "", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "showBottomSheet", "hideBottomSheet", "(Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/ds/composables/BottomSheetStyle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "ForeignTaxFormUserInfoPreviewLight", "style", "(Lcom/moneyfarm/ds/composables/BottomSheetStyle;Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease", "bottomSheetContent", "currentSheetId"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BottomSheetContentKt {

    /* compiled from: BottomSheetContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BottomSheetStyle.values().length];
            try {
                iArr[BottomSheetStyle.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BottomSheetStyle.Modal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BottomSheetStyle.Custom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContainer$lambda$25(Function0 function0, BottomSheetStyle bottomSheetStyle, Function0 function02, Function4 function4, int i, int i2, Composer composer, int i3) {
        BottomSheetContainer(function0, bottomSheetStyle, function02, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BottomSheetContainer$lambda$7$lambda$6() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContent$lambda$5(Modifier modifier, PaddingValues paddingValues, WindowInsets windowInsets, BottomSheetStyle bottomSheetStyle, Function0 function0, Function3 function3, int i, int i2, Composer composer, int i3) {
        BottomSheetContent(modifier, paddingValues, windowInsets, bottomSheetStyle, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLight$lambda$27(BottomSheetStyle bottomSheetStyle, int i, Composer composer, int i2) {
        ForeignTaxFormUserInfoPreviewLight(bottomSheetStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BottomSheetContent(Modifier modifier, PaddingValues paddingValues, WindowInsets windowInsets, BottomSheetStyle bottomSheetStyle, Function0<Unit> function0, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        PaddingValues paddingValues2;
        WindowInsets windowInsets2;
        Function0<Unit> function02;
        Composer composer2;
        final Modifier.Companion companion;
        final PaddingValues paddingValues3;
        final WindowInsets windowInsets3;
        final Function0<Unit> function03;
        final BottomSheetStyle bottomSheetStyle2;
        ScopeUpdateScope endRestartGroup;
        int i4;
        boolean z;
        final Function0<Unit> function04;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-298900469);
        ComposerKt.sourceInformation(startRestartGroup, "C(BottomSheetContent)N(modifier,contentPadding,windowInsets,bottomSheetStyle,onClosed,content)60@2597L6,62@2674L1604,59@2561L1717:BottomSheetContent.kt#o4hur0");
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                paddingValues2 = paddingValues;
                if (startRestartGroup.changed(paddingValues2)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                paddingValues2 = paddingValues;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            paddingValues2 = paddingValues;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                windowInsets2 = windowInsets;
                if (startRestartGroup.changed(windowInsets2)) {
                    i5 = 256;
                    i3 |= i5;
                }
            } else {
                windowInsets2 = windowInsets;
            }
            i5 = 128;
            i3 |= i5;
        } else {
            windowInsets2 = windowInsets;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(bottomSheetStyle == null ? -1 : bottomSheetStyle.ordinal()) ? 2048 : 1024;
        }
        int i9 = i2 & 16;
        if (i9 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(content) ? 131072 : 65536;
            }
            if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "55@2393L11");
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    WindowInsets windowInsets4 = windowInsets2;
                    i4 = i3;
                    windowInsets3 = windowInsets4;
                    companion = modifier2;
                    paddingValues3 = paddingValues2;
                    z = true;
                    function04 = function02;
                    bottomSheetStyle2 = bottomSheetStyle;
                } else {
                    companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 2) != 0) {
                        paddingValues3 = PaddingKt.m1218PaddingValuesa9UjIt4$default(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 2, null);
                        i3 &= -113;
                    } else {
                        paddingValues3 = paddingValues2;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        windowInsets2 = WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, startRestartGroup, 6);
                    }
                    bottomSheetStyle2 = i8 != 0 ? BottomSheetStyle.Default : bottomSheetStyle;
                    if (i9 != 0) {
                        WindowInsets windowInsets5 = windowInsets2;
                        i4 = i3;
                        windowInsets3 = windowInsets5;
                        z = true;
                        function04 = null;
                    } else {
                        WindowInsets windowInsets6 = windowInsets2;
                        i4 = i3;
                        windowInsets3 = windowInsets6;
                        z = true;
                        function04 = function02;
                    }
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-298900469, i4, -1, "com.moneyfarm.ds.composables.BottomSheetContent (BottomSheetContent.kt:59)");
                }
                float f = 16;
                composer2 = startRestartGroup;
                SurfaceKt.m2553SurfaceFjzlyU(null, RoundedCornerShapeKt.m1588RoundedCornerShapea9UjIt4$default(Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f), 0.0f, 0.0f, 12, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-717376689, z, new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottomSheetContent$lambda$4;
                        BottomSheetContent$lambda$4 = BottomSheetContentKt.BottomSheetContent$lambda$4(Modifier.this, paddingValues3, windowInsets3, bottomSheetStyle2, content, function04, (Composer) obj, ((Integer) obj2).intValue());
                        return BottomSheetContent$lambda$4;
                    }
                }, startRestartGroup, 54), composer2, 1572864, 57);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function03 = function04;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                companion = modifier2;
                paddingValues3 = paddingValues2;
                windowInsets3 = windowInsets2;
                function03 = function02;
                bottomSheetStyle2 = bottomSheetStyle;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottomSheetContent$lambda$5;
                        BottomSheetContent$lambda$5 = BottomSheetContentKt.BottomSheetContent$lambda$5(Modifier.this, paddingValues3, windowInsets3, bottomSheetStyle2, function03, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BottomSheetContent$lambda$5;
                    }
                });
                return;
            }
            return;
        }
        function02 = function0;
        if ((196608 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContent$lambda$4(Modifier modifier, PaddingValues paddingValues, WindowInsets windowInsets, BottomSheetStyle bottomSheetStyle, Function3 function3, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@2680L1596:BottomSheetContent.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-717376689, i, -1, "com.moneyfarm.ds.composables.BottomSheetContent.<anonymous> (BottomSheetContent.kt:63)");
            }
            Modifier then = PaddingKt.padding(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), paddingValues).then(windowInsets != null ? WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, windowInsets) : Modifier.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, then);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1511695005, "C101@4261L9:BottomSheetContent.kt#o4hur0");
            int i2 = WhenMappings.$EnumSwitchMapping$0[bottomSheetStyle.ordinal()];
            if (i2 == 1) {
                composer.startReplaceGroup(-1018594435);
                ComposerKt.sourceInformation(composer, "79@3341L6,70@2965L504");
                BoxKt.Box(BackgroundKt.m645backgroundbw27NRU(SizeKt.m1275sizeVpY3zN4(PaddingKt.m1225paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 5, null), Dp.m8848constructorimpl(48), Dp.m8848constructorimpl(4)), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12587getRegular0d7_KjU(), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(2))), composer, 0);
                composer.endReplaceGroup();
            } else if (i2 == 2) {
                composer.startReplaceGroup(-1018576873);
                ComposerKt.sourceInformation(composer, "83@3508L690");
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(end, Alignment.INSTANCE.getTop(), composer, 6);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1313988011, "C93@3972L22,96@4132L6,87@3722L462:BottomSheetContent.kt#o4hur0");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null);
                ComposerKt.sourceInformationMarkerStart(composer, -2035815712, "CC(remember):BottomSheetContent.kt#9igjgp");
                boolean changed = composer.changed(function0);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BottomSheetContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                            BottomSheetContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = BottomSheetContentKt.BottomSheetContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Function0.this);
                            return BottomSheetContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, ClickableKt.m687clickableoSLSa3U$default(m1225paddingqDBjuR0$default, false, null, null, null, (Function0) rememberedValue, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer, 48, 48);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                if (i2 != 3) {
                    composer.startReplaceGroup(-1018595698);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-1018554199);
                composer.endReplaceGroup();
            }
            function3.invoke(columnScopeInstance, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContent$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BottomSheetContainer(Function0<Boolean> function0, BottomSheetStyle bottomSheetStyle, Function0<Unit> function02, final Function4<? super Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit>, ? super Function1<? super String, Unit>, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Function0<Boolean> function03;
        int i3;
        Function0<Unit> function04;
        Composer composer2;
        final BottomSheetStyle bottomSheetStyle2;
        final Function0<Boolean> function05;
        final Function0<Unit> function06;
        ScopeUpdateScope endRestartGroup;
        Function0<Boolean> function07;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(30333718);
        ComposerKt.sourceInformation(startRestartGroup, "C(BottomSheetContainer)N(canDismiss,bottomSheetStyle,onClosed,content)108@4389L8,113@4676L24,114@4731L55,115@4809L58,116@4894L42,117@4968L7,139@5814L1945,181@7811L68,137@5725L2154,186@7999L63,186@7962L100:BottomSheetContent.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            function03 = function0;
        } else if ((i & 6) == 0) {
            function03 = function0;
            i3 = (startRestartGroup.changedInstance(function03) ? 4 : 2) | i;
        } else {
            function03 = function0;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(bottomSheetStyle == null ? -1 : bottomSheetStyle.ordinal()) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function04 = function02;
            i3 |= startRestartGroup.changedInstance(function04) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                bottomSheetStyle2 = bottomSheetStyle;
                function05 = function03;
                function06 = function04;
            } else {
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -914064578, "CC(remember):BottomSheetContent.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                boolean BottomSheetContainer$lambda$7$lambda$6;
                                BottomSheetContainer$lambda$7$lambda$6 = BottomSheetContentKt.BottomSheetContainer$lambda$7$lambda$6();
                                return Boolean.valueOf(BottomSheetContainer$lambda$7$lambda$6);
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    function07 = (Function0) rememberedValue;
                } else {
                    function07 = function03;
                }
                final BottomSheetStyle bottomSheetStyle3 = i5 != 0 ? BottomSheetStyle.Default : bottomSheetStyle;
                final Function0<Unit> function08 = i6 != 0 ? null : function04;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(30333718, i3, -1, "com.moneyfarm.ds.composables.BottomSheetContainer (BottomSheetContent.kt:112)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 683737348, "CC(remember):Effects.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -914053587, "CC(remember):BottomSheetContent.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ComposableSingletons$BottomSheetContentKt.INSTANCE.m11502getLambda$953890083$designSystem_playStoreRelease(), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                final MutableState mutableState = (MutableState) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -914051088, "CC(remember):BottomSheetContent.kt#9igjgp");
                LinkedHashMap rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new LinkedHashMap();
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                final Map map = (Map) rememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -914048384, "CC(remember):BottomSheetContent.kt#9igjgp");
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue5);
                }
                final MutableState mutableState2 = (MutableState) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume;
                ModalBottomSheetState modalBottomSheetState = (ModalBottomSheetState) map.get(BottomSheetContainer$lambda$13(mutableState2));
                ModalBottomSheetState modalBottomSheetState2 = modalBottomSheetState == null ? new ModalBottomSheetState(ModalBottomSheetValue.Hidden, AndroidDensity_androidKt.Density(context), null, null, true, 12, null) : modalBottomSheetState;
                Function0<Unit> function09 = function08;
                BottomSheetStyle bottomSheetStyle4 = bottomSheetStyle3;
                MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-1270342113, true, new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottomSheetContainer$lambda$19;
                        BottomSheetContainer$lambda$19 = BottomSheetContentKt.BottomSheetContainer$lambda$19(BottomSheetStyle.this, function08, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        return BottomSheetContainer$lambda$19;
                    }
                }, startRestartGroup, 54), null, null, modalBottomSheetState2, function07.invoke().booleanValue(), null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1143668056, true, new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottomSheetContainer$lambda$22;
                        BottomSheetContainer$lambda$22 = BottomSheetContentKt.BottomSheetContainer$lambda$22(Function4.this, coroutineScope, map, context, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        return BottomSheetContainer$lambda$22;
                    }
                }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, DescriptorProtos.Edition.EDITION_PROTO2_VALUE);
                composer2 = startRestartGroup;
                boolean booleanValue = true ^ function07.invoke().booleanValue();
                ComposerKt.sourceInformationMarkerStart(composer2, -913949003, "CC(remember):BottomSheetContent.kt#9igjgp");
                Object rememberedValue6 = composer2.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new Function0() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                BackHandlerKt.BackHandler(booleanValue, (Function0) rememberedValue6, composer2, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function06 = function09;
                bottomSheetStyle2 = bottomSheetStyle4;
                function05 = function07;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottomSheetContainer$lambda$25;
                        BottomSheetContainer$lambda$25 = BottomSheetContentKt.BottomSheetContainer$lambda$25(Function0.this, bottomSheetStyle2, function06, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BottomSheetContainer$lambda$25;
                    }
                });
                return;
            }
            return;
        }
        function04 = function02;
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final Function2<Composer, Integer, Unit> BottomSheetContainer$lambda$9(MutableState<Function2<Composer, Integer, Unit>> mutableState) {
        return mutableState.getValue();
    }

    private static final String BottomSheetContainer$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BottomSheetContainer$showBottomSheet(CoroutineScope coroutineScope, Map<String, ModalBottomSheetState> map, Context context, MutableState<Function2<Composer, Integer, Unit>> mutableState, MutableState<String> mutableState2, String str, Function2<? super Composer, ? super Integer, Unit> function2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1(map, str, function2, context, mutableState, mutableState2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BottomSheetContainer$hideBottomSheet(CoroutineScope coroutineScope, Map<String, ModalBottomSheetState> map, MutableState<Function2<Composer, Integer, Unit>> mutableState, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new BottomSheetContentKt$BottomSheetContainer$hideBottomSheet$1(map, str, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContainer$lambda$19(BottomSheetStyle bottomSheetStyle, final Function0 function0, MutableState mutableState, Composer composer, int i) {
        int i2;
        ComposerKt.sourceInformation(composer, "C143@6009L11,143@6021L17,140@5828L1921:BottomSheetContent.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1270342113, i, -1, "com.moneyfarm.ds.composables.BottomSheetContainer.<anonymous> (BottomSheetContent.kt:140)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getSafeDrawing(WindowInsets.INSTANCE, composer, 6), composer, 0).getBottom(), 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1049384300, "C177@7715L20:BottomSheetContent.kt#o4hur0");
            int i3 = WhenMappings.$EnumSwitchMapping$0[bottomSheetStyle.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    composer.startReplaceGroup(1628739123);
                    ComposerKt.sourceInformation(composer, "159@6818L810");
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                    Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(end, Alignment.INSTANCE.getTop(), composer, 6);
                    ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor2);
                    } else {
                        composer.useNode();
                    }
                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                    Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer, 466302433, "C169@7362L22,172@7546L6,163@7064L542:BottomSheetContent.kt#o4hur0");
                    Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 153598362, "CC(remember):BottomSheetContent.kt#9igjgp");
                    boolean changed = composer.changed(function0);
                    Object rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit BottomSheetContainer$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                                BottomSheetContainer$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15 = BottomSheetContentKt.BottomSheetContainer$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Function0.this);
                                return BottomSheetContainer$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("cancel-01"), null, ClickableKt.m687clickableoSLSa3U$default(m1225paddingqDBjuR0$default2, false, null, null, null, (Function0) rememberedValue, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer, 48, 48);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer.endReplaceGroup();
                } else {
                    if (i3 != 3) {
                        composer.startReplaceGroup(1628716842);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(1628765773);
                    composer.endReplaceGroup();
                }
                i2 = 0;
            } else {
                composer.startReplaceGroup(1628718209);
                ComposerKt.sourceInformation(composer, "155@6619L6,146@6171L600");
                i2 = 0;
                BoxKt.Box(BackgroundKt.m645backgroundbw27NRU(SizeKt.m1275sizeVpY3zN4(PaddingKt.m1225paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 5, null), Dp.m8848constructorimpl(48), Dp.m8848constructorimpl(4)), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12587getRegular0d7_KjU(), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dp.m8848constructorimpl(2))), composer, 0);
                composer.endReplaceGroup();
            }
            BottomSheetContainer$lambda$9(mutableState).invoke(composer, Integer.valueOf(i2));
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContainer$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottomSheetContainer$lambda$22(Function4 function4, CoroutineScope coroutineScope, Map map, Context context, MutableState mutableState, MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C182@7836L17,182@7855L17,182@7829L44:BottomSheetContent.kt#o4hur0");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1143668056, i, -1, "com.moneyfarm.ds.composables.BottomSheetContainer.<anonymous> (BottomSheetContent.kt:182)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 446626777, "CC(remember):BottomSheetContent.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(map) | composer.changedInstance(context);
            BottomSheetContentKt$BottomSheetContainer$3$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetContentKt$BottomSheetContainer$3$1$1(coroutineScope, map, context, mutableState, mutableState2);
                composer.updateRememberedValue(rememberedValue);
            }
            KFunction kFunction = (KFunction) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 446627385, "CC(remember):BottomSheetContent.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(map);
            BottomSheetContentKt$BottomSheetContainer$3$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new BottomSheetContentKt$BottomSheetContainer$3$2$1(coroutineScope, map, mutableState);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            function4.invoke(kFunction, (KFunction) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void ForeignTaxFormUserInfoPreviewLight(@PreviewParameter(provider = BottomSheetProvider.class) final BottomSheetStyle style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(-1194399444);
        ComposerKt.sourceInformation(startRestartGroup, "C(ForeignTaxFormUserInfoPreviewLight)N(style)195@8275L768,195@8260L783:BottomSheetContent.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1194399444, i2, -1, "com.moneyfarm.ds.composables.ForeignTaxFormUserInfoPreviewLight (BottomSheetContent.kt:194)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-129727832, true, new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewLight$lambda$26;
                    ForeignTaxFormUserInfoPreviewLight$lambda$26 = BottomSheetContentKt.ForeignTaxFormUserInfoPreviewLight$lambda$26(BottomSheetStyle.this, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewLight$lambda$26;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.BottomSheetContentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ForeignTaxFormUserInfoPreviewLight$lambda$27;
                    ForeignTaxFormUserInfoPreviewLight$lambda$27 = BottomSheetContentKt.ForeignTaxFormUserInfoPreviewLight$lambda$27(BottomSheetStyle.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ForeignTaxFormUserInfoPreviewLight$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ForeignTaxFormUserInfoPreviewLight$lambda$26(BottomSheetStyle bottomSheetStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C196@8285L752:BottomSheetContent.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-129727832, i, -1, "com.moneyfarm.ds.composables.ForeignTaxFormUserInfoPreviewLight.<anonymous> (BottomSheetContent.kt:196)");
            }
            BottomSheetContent(null, null, null, bottomSheetStyle, null, ComposableSingletons$BottomSheetContentKt.INSTANCE.m11501getLambda$508579455$designSystem_playStoreRelease(), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 23);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
