package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.AppBarKt;
import androidx.compose.material.ButtonDefaults;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.ContentAlphaKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: MfToolbar.kt */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\u001a \u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b¢\u0006\u0002\b\u00122 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\u0097\u0001\u0010\u0017\u001a\u00020\u00042\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u00122\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b¢\u0006\u0002\b\u00122\u001e\b\u0002\u0010\u001e\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u00152 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010 \u001a\r\u0010!\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010\"\u001a\r\u0010#\u001a\u00020\u0004H\u0003¢\u0006\u0002\u0010\"\u001a\r\u0010$\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010\"\u001a\r\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010\"\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006&²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002"}, d2 = {"SearchAppBarHeight", "Landroidx/compose/ui/unit/Dp;", "F", "MfSearchToolbar", "", "value", "", "onValueChange", "Lkotlin/Function1;", "cancelLabel", "onCancelClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "onSubmit", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "placeholderText", "Landroidx/compose/runtime/Composable;", "footer", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MfToolbar", "title", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "showBottomBorder", "", "navigationIcon", "actions", "Landroidx/compose/foundation/layout/RowScope;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/WindowInsets;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "MfToolbarPreview", "(Landroidx/compose/runtime/Composer;I)V", "PreviewFooter", "MfToolbarWithFooterPreview", "MfSearchToolbarWithFooterPreview", "designSystem_playStoreRelease", "selected", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfToolbarKt {
    private static final float SearchAppBarHeight = Dp.m8848constructorimpl(56);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfSearchToolbar$lambda$4(String str, Function1 function1, String str2, Function0 function0, Modifier modifier, Function0 function02, FocusRequester focusRequester, Function2 function2, Function3 function3, int i, int i2, Composer composer, int i3) {
        MfSearchToolbar(str, function1, str2, function0, modifier, function02, focusRequester, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfSearchToolbarWithFooterPreview$lambda$23(int i, Composer composer, int i2) {
        MfSearchToolbarWithFooterPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbar$lambda$11(Function2 function2, Modifier modifier, WindowInsets windowInsets, boolean z, Function2 function22, Function3 function3, Function3 function32, int i, int i2, Composer composer, int i3) {
        MfToolbar(function2, modifier, windowInsets, z, function22, function3, function32, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbarPreview$lambda$12(int i, Composer composer, int i2) {
        MfToolbarPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbarWithFooterPreview$lambda$22(int i, Composer composer, int i2) {
        MfToolbarWithFooterPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFooter$lambda$21(int i, Composer composer, int i2) {
        PreviewFooter(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x041a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MfSearchToolbar(final String value, final Function1<? super String, Unit> onValueChange, final String cancelLabel, final Function0<Unit> onCancelClick, Modifier modifier, Function0<Unit> function0, FocusRequester focusRequester, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        int i4;
        Function0<Unit> function02;
        int i5;
        FocusRequester focusRequester2;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int i7;
        int i8;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32;
        Composer composer2;
        final Function0<Unit> function03;
        final FocusRequester focusRequester3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(cancelLabel, "cancelLabel");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Composer startRestartGroup = composer.startRestartGroup(-2060974475);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfSearchToolbar)N(value,onValueChange,cancelLabel,onCancelClick,modifier,onSubmit,focusRequester,placeholderText,footer)60@2498L12,60@2466L45,61@2551L6,62@2596L21,58@2417L1395:MfToolbar.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(value) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onValueChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(cancelLabel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onCancelClick) ? 2048 : 1024;
        }
        int i9 = i2 & 16;
        if (i9 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((196608 & i) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 131072 : 65536;
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else if ((1572864 & i) == 0) {
                    focusRequester2 = focusRequester;
                    i3 |= startRestartGroup.changed(focusRequester2) ? 1048576 : 524288;
                    i6 = i2 & 128;
                    if (i6 == 0) {
                        i3 |= 12582912;
                        function22 = function2;
                    } else {
                        function22 = function2;
                        if ((i & 12582912) == 0) {
                            i3 |= startRestartGroup.changedInstance(function22) ? 8388608 : 4194304;
                        }
                    }
                    i7 = i2 & 256;
                    if (i7 == 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i8 = i7;
                        i3 |= startRestartGroup.changedInstance(function3) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                        if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                            startRestartGroup.skipToGroupEnd();
                            function32 = function3;
                            composer2 = startRestartGroup;
                            function03 = function02;
                            focusRequester3 = focusRequester2;
                            function23 = function22;
                        } else {
                            Modifier.Companion companion = i9 != 0 ? Modifier.INSTANCE : modifier2;
                            Function0<Unit> function04 = i4 != 0 ? null : function02;
                            if (i5 != 0) {
                                focusRequester2 = null;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function24 = i6 != 0 ? null : function22;
                            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33 = i8 != 0 ? null : function3;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2060974475, i3, -1, "com.moneyfarm.ds.composables.MfSearchToolbar (MfToolbar.kt:57)");
                            }
                            Modifier modifier3 = EdgeToEdgeInsets.INSTANCE.topBarInsetsPadding(BackgroundKt.m646backgroundbw27NRU$default(DSExtensionsKt.bottomBorder(companion, CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6), startRestartGroup, (i3 >> 12) & 14), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null), startRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, modifier3);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            Modifier modifier4 = companion;
                            int i10 = i3;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor);
                            } else {
                                startRestartGroup.useNode();
                            }
                            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                            }
                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1627075740, "C64@2634L1142:MfToolbar.kt#o4hur0");
                            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, SearchAppBarHeight);
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1259height3ABfNKs);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor2);
                            } else {
                                startRestartGroup.useNode();
                            }
                            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                            }
                            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -486612420, "C68@2782L574,88@3607L6,87@3539L122,90@3676L90,84@3369L397:MfToolbar.kt#o4hur0");
                            Modifier weight$default = RowScope.weight$default(rowScopeInstance, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null);
                            if (focusRequester2 != null) {
                                weight$default = FocusRequesterModifierKt.focusRequester(weight$default, focusRequester2);
                            }
                            TextFieldKt.SearchTextField(value, onValueChange, weight$default, false, function04, function24, startRestartGroup, (i10 & WebSocketProtocol.PAYLOAD_SHORT) | ((i10 >> 3) & 57344) | ((i10 >> 6) & 458752), 8);
                            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function34 = function33;
                            FocusRequester focusRequester4 = focusRequester2;
                            ButtonKt.TextButton(onCancelClick, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 2, null), false, null, null, null, null, ButtonDefaults.INSTANCE.m2311textButtonColorsRGew2ao(0L, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getSecondary().m12367getRegular0d7_KjU(), 0L, startRestartGroup, ButtonDefaults.$stable << 9, 5), null, ComposableLambdaKt.rememberComposableLambda(-274394228, true, new Function3() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    Unit MfSearchToolbar$lambda$3$lambda$2$lambda$1;
                                    MfSearchToolbar$lambda$3$lambda$2$lambda$1 = MfToolbarKt.MfSearchToolbar$lambda$3$lambda$2$lambda$1(cancelLabel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                    return MfSearchToolbar$lambda$3$lambda$2$lambda$1;
                                }
                            }, startRestartGroup, 54), startRestartGroup, ((i10 >> 9) & 14) | 805306416, 380);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (function34 == null) {
                                startRestartGroup.startReplaceGroup(-1625960982);
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(1333022967);
                                ComposerKt.sourceInformation(startRestartGroup, "95@3794L12");
                                function34.invoke(columnScopeInstance, startRestartGroup, Integer.valueOf(((i10 >> 21) & b.p) | 6));
                                startRestartGroup.endReplaceGroup();
                                Unit unit = Unit.INSTANCE;
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function32 = function34;
                            focusRequester3 = focusRequester4;
                            function23 = function24;
                            composer2 = startRestartGroup;
                            modifier2 = modifier4;
                            function03 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit MfSearchToolbar$lambda$4;
                                    MfSearchToolbar$lambda$4 = MfToolbarKt.MfSearchToolbar$lambda$4(value, onValueChange, cancelLabel, onCancelClick, modifier2, function03, focusRequester3, function23, function32, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return MfSearchToolbar$lambda$4;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i8 = i7;
                    if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                focusRequester2 = focusRequester;
                i6 = i2 & 128;
                if (i6 == 0) {
                }
                i7 = i2 & 256;
                if (i7 == 0) {
                }
                i8 = i7;
                if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            function02 = function0;
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            focusRequester2 = focusRequester;
            i6 = i2 & 128;
            if (i6 == 0) {
            }
            i7 = i2 & 256;
            if (i7 == 0) {
            }
            i8 = i7;
            if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        function02 = function0;
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        focusRequester2 = focusRequester;
        i6 = i2 & 128;
        if (i6 == 0) {
        }
        i7 = i2 & 256;
        if (i7 == 0) {
        }
        i8 = i7;
        if (!startRestartGroup.shouldExecute((i3 & 38347923) != 38347922, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfSearchToolbar$lambda$3$lambda$2$lambda$1(String str, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C91@3735L10,91@3694L58:MfToolbar.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-274394228, i, -1, "com.moneyfarm.ds.composables.MfSearchToolbar.<anonymous>.<anonymous>.<anonymous> (MfToolbar.kt:91)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MfToolbar(final Function2<? super Composer, ? super Integer, Unit> title, Modifier modifier, WindowInsets windowInsets, boolean z, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, Composer composer, final int i, final int i2) {
        int i3;
        WindowInsets windowInsets2;
        int i4;
        boolean z2;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function22;
        int i6;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function33;
        int i7;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function34;
        Modifier modifier2;
        final WindowInsets windowInsets3;
        final boolean z3;
        final Function2<? super Composer, ? super Integer, Unit> function23;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function35;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function36;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion companion;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> lambda$706726464$designSystem_playStoreRelease;
        int i8;
        boolean z4;
        WindowInsets windowInsets4;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        Modifier.Companion companion2;
        ComposableLambda composableLambda;
        int i9;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer startRestartGroup = composer.startRestartGroup(1241023783);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfToolbar)N(title,modifier,windowInsets,showBottomBorder,navigationIcon,actions,footer)118@4592L6,116@4517L1023:MfToolbar.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
            if ((i & 384) != 0) {
                if ((i2 & 4) == 0) {
                    windowInsets2 = windowInsets;
                    if (startRestartGroup.changed(windowInsets2)) {
                        i9 = 256;
                        i3 |= i9;
                    }
                } else {
                    windowInsets2 = windowInsets;
                }
                i9 = 128;
                i3 |= i9;
            } else {
                windowInsets2 = windowInsets;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function22 = function2;
                    i3 |= startRestartGroup.changedInstance(function22) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((196608 & i) == 0) {
                        function33 = function3;
                        i3 |= startRestartGroup.changedInstance(function33) ? 131072 : 65536;
                        i7 = i2 & 64;
                        if (i7 != 0) {
                            i3 |= 1572864;
                        } else if ((1572864 & i) == 0) {
                            function34 = function32;
                            i3 |= startRestartGroup.changedInstance(function34) ? 1048576 : 524288;
                            if (!startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                                startRestartGroup.startDefaults();
                                ComposerKt.sourceInformation(startRestartGroup, "104@4105L14");
                                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                                    startRestartGroup.skipToGroupEnd();
                                    if ((i2 & 4) != 0) {
                                        i3 &= -897;
                                    }
                                    boolean z5 = z2;
                                    i8 = i3;
                                    z4 = z5;
                                    companion = modifier;
                                    windowInsets4 = windowInsets2;
                                    function24 = function22;
                                    lambda$706726464$designSystem_playStoreRelease = function33;
                                } else {
                                    companion = i10 != 0 ? Modifier.INSTANCE : modifier;
                                    if ((i2 & 4) != 0) {
                                        windowInsets2 = EdgeToEdgeInsets.INSTANCE.topBarInsets(startRestartGroup, 6);
                                        i3 &= -897;
                                    }
                                    if (i4 != 0) {
                                        z2 = true;
                                    }
                                    if (i5 != 0) {
                                        function22 = null;
                                    }
                                    lambda$706726464$designSystem_playStoreRelease = i6 != 0 ? ComposableSingletons$MfToolbarKt.INSTANCE.getLambda$706726464$designSystem_playStoreRelease() : function33;
                                    boolean z6 = z2;
                                    i8 = i3;
                                    z4 = z6;
                                    windowInsets4 = windowInsets2;
                                    function24 = function22;
                                    if (i7 != 0) {
                                        function34 = null;
                                    }
                                }
                                startRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1241023783, i8, -1, "com.moneyfarm.ds.composables.MfToolbar (MfToolbar.kt:109)");
                                }
                                Modifier modifier3 = companion;
                                Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(modifier3, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null);
                                modifier2 = modifier3;
                                if (z4) {
                                    startRestartGroup.startReplaceGroup(-1377025356);
                                    ComposerKt.sourceInformation(startRestartGroup, "119@4705L12,119@4673L45");
                                    companion2 = DSExtensionsKt.bottomBorder(Modifier.INSTANCE, CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6), startRestartGroup, 6);
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    startRestartGroup.startReplaceGroup(-1377023761);
                                    startRestartGroup.endReplaceGroup();
                                    companion2 = Modifier.INSTANCE;
                                }
                                Modifier then = m646backgroundbw27NRU$default.then(companion2);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, then);
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                startRestartGroup.startReusableNode();
                                if (startRestartGroup.getInserting()) {
                                    startRestartGroup.createNode(constructor);
                                } else {
                                    startRestartGroup.useNode();
                                }
                                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                }
                                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -235242122, "C140@5439L6,123@4822L185,134@5216L130,121@4750L754:MfToolbar.kt#o4hur0");
                                if (function24 == null) {
                                    startRestartGroup.startReplaceGroup(-234960582);
                                    startRestartGroup.endReplaceGroup();
                                    composableLambda = null;
                                } else {
                                    startRestartGroup.startReplaceGroup(-234960581);
                                    ComposerKt.sourceInformation(startRestartGroup, "*130@5076L102");
                                    ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-122729822, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit MfToolbar$lambda$10$lambda$6$lambda$5;
                                            MfToolbar$lambda$10$lambda$6$lambda$5 = MfToolbarKt.MfToolbar$lambda$10$lambda$6$lambda$5(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                                            return MfToolbar$lambda$10$lambda$6$lambda$5;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                    composableLambda = rememberComposableLambda;
                                }
                                boolean z7 = z4;
                                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37 = function34;
                                int i11 = i8;
                                AppBarKt.m2253TopAppBarRx1qByU(ComposableLambdaKt.rememberComposableLambda(-120200487, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit MfToolbar$lambda$10$lambda$7;
                                        MfToolbar$lambda$10$lambda$7 = MfToolbarKt.MfToolbar$lambda$10$lambda$7(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                                        return MfToolbar$lambda$10$lambda$7;
                                    }
                                }, startRestartGroup, 54), windowInsets4, null, composableLambda, ComposableLambdaKt.rememberComposableLambda(1347229101, true, new Function3() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        Unit MfToolbar$lambda$10$lambda$9;
                                        MfToolbar$lambda$10$lambda$9 = MfToolbarKt.MfToolbar$lambda$10$lambda$9(Function3.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        return MfToolbar$lambda$10$lambda$9;
                                    }
                                }, startRestartGroup, 54), Color.INSTANCE.m6139getTransparent0d7_KjU(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), Dp.m8848constructorimpl(0), startRestartGroup, ((i8 >> 3) & b.p) | 12804102, 4);
                                if (function37 == null) {
                                    startRestartGroup.startReplaceGroup(-234500232);
                                } else {
                                    startRestartGroup.startReplaceGroup(685172137);
                                    ComposerKt.sourceInformation(startRestartGroup, "144@5522L12");
                                    function37.invoke(columnScopeInstance, startRestartGroup, Integer.valueOf(((i11 >> 15) & b.p) | 6));
                                }
                                startRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                startRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                z3 = z7;
                                function23 = function24;
                                function35 = lambda$706726464$designSystem_playStoreRelease;
                                windowInsets3 = windowInsets4;
                                function36 = function37;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                modifier2 = modifier;
                                windowInsets3 = windowInsets2;
                                z3 = z2;
                                function23 = function22;
                                function35 = function33;
                                function36 = function34;
                            }
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup == null) {
                                final Modifier modifier4 = modifier2;
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit MfToolbar$lambda$11;
                                        MfToolbar$lambda$11 = MfToolbarKt.MfToolbar$lambda$11(Function2.this, modifier4, windowInsets3, z3, function23, function35, function36, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return MfToolbar$lambda$11;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        function34 = function32;
                        if (!startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    function33 = function3;
                    i7 = i2 & 64;
                    if (i7 != 0) {
                    }
                    function34 = function32;
                    if (!startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                function22 = function2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                function33 = function3;
                i7 = i2 & 64;
                if (i7 != 0) {
                }
                function34 = function32;
                if (!startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            z2 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function22 = function2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            function33 = function3;
            i7 = i2 & 64;
            if (i7 != 0) {
            }
            function34 = function32;
            if (!startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i & 384) != 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z2 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function22 = function2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        function33 = function3;
        i7 = i2 & 64;
        if (i7 != 0) {
        }
        function34 = function32;
        if (!startRestartGroup.shouldExecute((i3 & 599187) == 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final ProvidedValue<? extends Object>[] MfToolbar$iconButtonProviders(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 643899975, "C(iconButtonProviders)112@4432L6:MfToolbar.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(643899975, i, -1, "com.moneyfarm.ds.composables.MfToolbar.iconButtonProviders (MfToolbar.kt:111)");
        }
        ProvidedValue<? extends Object>[] providedValueArr = {ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU())), ContentAlphaKt.getLocalContentAlpha().provides(Float.valueOf(1.0f))};
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return providedValueArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbar$lambda$10$lambda$7(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@4925L10,124@4840L153:MfToolbar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-120200487, i, -1, "com.moneyfarm.ds.composables.MfToolbar.<anonymous>.<anonymous> (MfToolbar.kt:124)");
            }
            CompositionLocalKt.CompositionLocalProvider(TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getH6()), (Function2<? super Composer, ? super Integer, Unit>) function2, composer, ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbar$lambda$10$lambda$6$lambda$5(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C131@5124L21,131@5098L62:MfToolbar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-122729822, i, -1, "com.moneyfarm.ds.composables.MfToolbar.<anonymous>.<anonymous>.<anonymous> (MfToolbar.kt:131)");
            }
            ProvidedValue<? extends Object>[] MfToolbar$iconButtonProviders = MfToolbar$iconButtonProviders(composer, 0);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) Arrays.copyOf(MfToolbar$iconButtonProviders, MfToolbar$iconButtonProviders.length), (Function2<? super Composer, ? super Integer, Unit>) function2, composer, ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbar$lambda$10$lambda$9(final Function3 function3, final RowScope TopAppBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation(composer, "C135@5260L21,135@5283L49,135@5234L98:MfToolbar.kt#o4hur0");
        if ((i & 6) == 0) {
            i |= composer.changed(TopAppBar) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1347229101, i, -1, "com.moneyfarm.ds.composables.MfToolbar.<anonymous>.<anonymous> (MfToolbar.kt:135)");
            }
            ProvidedValue<? extends Object>[] MfToolbar$iconButtonProviders = MfToolbar$iconButtonProviders(composer, 0);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) Arrays.copyOf(MfToolbar$iconButtonProviders, MfToolbar$iconButtonProviders.length), ComposableLambdaKt.rememberComposableLambda(-1446716819, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfToolbar$lambda$10$lambda$9$lambda$8;
                    MfToolbar$lambda$10$lambda$9$lambda$8 = MfToolbarKt.MfToolbar$lambda$10$lambda$9$lambda$8(Function3.this, TopAppBar, (Composer) obj, ((Integer) obj2).intValue());
                    return MfToolbar$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfToolbar$lambda$10$lambda$9$lambda$8(Function3 function3, RowScope rowScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@5305L9:MfToolbar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1446716819, i, -1, "com.moneyfarm.ds.composables.MfToolbar.<anonymous>.<anonymous>.<anonymous> (MfToolbar.kt:136)");
            }
            function3.invoke(rowScope, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void MfToolbarPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-192071942);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfToolbarPreview)150@5620L406:MfToolbar.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-192071942, i, -1, "com.moneyfarm.ds.composables.MfToolbarPreview (MfToolbar.kt:150)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MfToolbarKt.INSTANCE.getLambda$1760150270$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfToolbarPreview$lambda$12;
                    MfToolbarPreview$lambda$12 = MfToolbarKt.MfToolbarPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfToolbarPreview$lambda$12;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PreviewFooter(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1997513465);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewFooter)168@6090L33,173@6282L148,170@6129L301:MfToolbar.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1997513465, i, -1, "com.moneyfarm.ds.composables.PreviewFooter (MfToolbar.kt:167)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -239939430, "CC(remember):MfToolbar.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(2);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null);
            PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -239933171, "CC(remember):MfToolbar.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PreviewFooter$lambda$20$lambda$19;
                        PreviewFooter$lambda$20$lambda$19 = MfToolbarKt.PreviewFooter$lambda$20$lambda$19(MutableIntState.this, (LazyListScope) obj);
                        return PreviewFooter$lambda$20$lambda$19;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MfChipGroupKt.MfChipGroup(m1225paddingqDBjuR0$default, m1216PaddingValuesYgX7TsA$default, (Function1) rememberedValue2, startRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFooter$lambda$21;
                    PreviewFooter$lambda$21 = MfToolbarKt.PreviewFooter$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFooter$lambda$21;
                }
            });
        }
    }

    private static final int PreviewFooter$lambda$14(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFooter$lambda$20$lambda$19(final MutableIntState mutableIntState, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        LazyListScope.items$default(MfChipGroup, 8, null, null, ComposableLambdaKt.composableLambdaInstance(-2015574806, true, new Function4() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PreviewFooter$lambda$20$lambda$19$lambda$18;
                PreviewFooter$lambda$20$lambda$19$lambda$18 = MfToolbarKt.PreviewFooter$lambda$20$lambda$19$lambda$18(MutableIntState.this, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return PreviewFooter$lambda$20$lambda$19$lambda$18;
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFooter$lambda$20$lambda$19$lambda$18(final MutableIntState mutableIntState, LazyItemScope items, final int i, Composer composer, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(it)175@6369L45,175@6315L99:MfToolbar.kt#o4hur0");
        if ((i2 & 48) == 0) {
            i3 = (composer.changed(i) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 145) != 144, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2015574806, i3, -1, "com.moneyfarm.ds.composables.PreviewFooter.<anonymous>.<anonymous>.<anonymous> (MfToolbar.kt:175)");
            }
            boolean z = i == PreviewFooter$lambda$14(mutableIntState);
            String str = "Item " + i;
            ComposerKt.sourceInformationMarkerStart(composer, 62864151, "CC(remember):MfToolbar.kt#9igjgp");
            boolean z2 = (i3 & b.p) == 32;
            Object rememberedValue = composer.rememberedValue();
            if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PreviewFooter$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                        PreviewFooter$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16 = MfToolbarKt.PreviewFooter$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(i, mutableIntState);
                        return PreviewFooter$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChip(z, str, null, false, null, (Function0) rememberedValue, composer, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFooter$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    public static final void MfToolbarWithFooterPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2044157979);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfToolbarWithFooterPreview)184@6520L464:MfToolbar.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2044157979, i, -1, "com.moneyfarm.ds.composables.MfToolbarWithFooterPreview (MfToolbar.kt:184)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MfToolbarKt.INSTANCE.m11710getLambda$1870153953$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfToolbarWithFooterPreview$lambda$22;
                    MfToolbarWithFooterPreview$lambda$22 = MfToolbarKt.MfToolbarWithFooterPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfToolbarWithFooterPreview$lambda$22;
                }
            });
        }
    }

    public static final void MfSearchToolbarWithFooterPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(549216403);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfSearchToolbarWithFooterPreview)205@7078L323:MfToolbar.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(549216403, i, -1, "com.moneyfarm.ds.composables.MfSearchToolbarWithFooterPreview (MfToolbar.kt:205)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MfToolbarKt.INSTANCE.m11712getLambda$2060950377$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfToolbarKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfSearchToolbarWithFooterPreview$lambda$23;
                    MfSearchToolbarWithFooterPreview$lambda$23 = MfToolbarKt.MfSearchToolbarWithFooterPreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfSearchToolbarWithFooterPreview$lambda$23;
                }
            });
        }
    }
}
