package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListItem.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aÈ\u0001\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010\t\u001a\u00020\n2 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0002\b\b¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0002\b\b¢\u0006\u0002\b\u000e2 \b\u0002\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f¢\u0006\u0002\b\b¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0018\"\u0015\u0010\u0000\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0019"}, d2 = {"IconSize", "Landroidx/compose/ui/unit/Dp;", "getIconSize", "()F", "ListItem", "", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Lkotlin/ExtensionFunctionType;", "value", "tags", "Landroidx/compose/foundation/layout/RowScope;", "description", "valueFooter", "chevron", "", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/Composer;II)V", "ListItemPreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ListItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListItem$lambda$12(Function2 function2, Modifier modifier, Function3 function3, Function2 function22, Function3 function32, Function3 function33, Function2 function23, boolean z, int i, int i2, Composer composer, int i3) {
        ListItem(function2, modifier, function3, function22, function32, function33, function23, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListItemPreview$lambda$13(int i, Composer composer, int i2) {
        ListItemPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ListItem(final Function2<? super Composer, ? super Integer, Unit> title, Modifier modifier, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function32, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function33, Function2<? super Composer, ? super Integer, Unit> function22, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function34;
        int i5;
        Function2<? super Composer, ? super Integer, Unit> function23;
        int i6;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function35;
        int i7;
        int i8;
        int i9;
        int i10;
        Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function36;
        final Function2<? super Composer, ? super Integer, Unit> function24;
        final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function37;
        final boolean z2;
        ScopeUpdateScope endRestartGroup;
        int i11;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer startRestartGroup = composer.startRestartGroup(-1349861286);
        ComposerKt.sourceInformation(startRestartGroup, "C(ListItem)N(title,modifier,icon,value,tags,description,valueFooter,chevron)51@2058L2919:ListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(title) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function34 = function3;
                i3 |= startRestartGroup.changedInstance(function34) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function23 = function2;
                    i3 |= startRestartGroup.changedInstance(function23) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        function35 = function32;
                        i3 |= startRestartGroup.changedInstance(function35) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            i3 |= startRestartGroup.changedInstance(function33) ? 131072 : 65536;
                        }
                        i8 = i2 & 64;
                        if (i8 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            i3 |= startRestartGroup.changedInstance(function22) ? 1048576 : 524288;
                        }
                        i9 = i2 & 128;
                        if (i9 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            i10 = i9;
                            i3 |= startRestartGroup.changed(z) ? 8388608 : 4194304;
                            if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                                startRestartGroup.skipToGroupEnd();
                                function36 = function33;
                                function24 = function22;
                                function37 = function34;
                                z2 = z;
                            } else {
                                if (i12 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function34 = null;
                                }
                                if (i5 != 0) {
                                    function23 = null;
                                }
                                if (i6 != 0) {
                                    function35 = null;
                                }
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function38 = i7 != 0 ? null : function33;
                                Function2<? super Composer, ? super Integer, Unit> function25 = i8 == 0 ? function22 : null;
                                boolean z3 = i10 != 0 ? false : z;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1349861286, i3, -1, "com.moneyfarm.ds.composables.ListItem (ListItem.kt:51)");
                                }
                                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(modifier2, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                int i13 = i3;
                                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN4);
                                Modifier modifier3 = modifier2;
                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                boolean z4 = z3;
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
                                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                                }
                                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -859848293, "C121@4726L44,84@3323L1493:ListItem.kt#o4hur0");
                                if (function34 == null) {
                                    startRestartGroup.startReplaceGroup(-859027074);
                                    startRestartGroup.endReplaceGroup();
                                    i11 = 6;
                                } else {
                                    startRestartGroup.startReplaceGroup(-859027073);
                                    ComposerKt.sourceInformation(startRestartGroup, "*77@3159L153");
                                    Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), Dp.m8848constructorimpl(32));
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1273size3ABfNKs);
                                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                    i11 = 6;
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
                                    Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    function34.invoke(BoxScopeInstance.INSTANCE, startRestartGroup, 6);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    startRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    Unit unit = Unit.INSTANCE;
                                    startRestartGroup.endReplaceGroup();
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1912002562, "CC(remember):ListItem.kt#9igjgp");
                                Object rememberedValue = startRestartGroup.rememberedValue();
                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue = new ListItemTextColumnsMeasurePolicy();
                                    startRestartGroup.updateRememberedValue(rememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ListItemTextColumnsMeasurePolicy listItemTextColumnsMeasurePolicy = (ListItemTextColumnsMeasurePolicy) rememberedValue;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                startRestartGroup.startReusableNode();
                                if (startRestartGroup.getInserting()) {
                                    startRestartGroup.createNode(constructor3);
                                } else {
                                    startRestartGroup.useNode();
                                }
                                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
                                Updater.m5404setimpl(m5397constructorimpl3, listItemTextColumnsMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                                }
                                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2006451509, "C86@3363L734:ListItem.kt#o4hur0");
                                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, i11);
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                startRestartGroup.startReusableNode();
                                if (startRestartGroup.getInserting()) {
                                    startRestartGroup.createNode(constructor4);
                                } else {
                                    startRestartGroup.useNode();
                                }
                                Composer m5397constructorimpl4 = Updater.m5397constructorimpl(startRestartGroup);
                                Updater.m5404setimpl(m5397constructorimpl4, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                                }
                                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2020128065, "C94@3615L36:ListItem.kt#o4hur0");
                                if (function35 != null) {
                                    startRestartGroup.startReplaceGroup(2020130327);
                                    ComposerKt.sourceInformation(startRestartGroup, "90@3522L58");
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Modifier.Companion companion2 = Modifier.INSTANCE;
                                    MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap5 = startRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
                                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    startRestartGroup.startReusableNode();
                                    if (startRestartGroup.getInserting()) {
                                        startRestartGroup.createNode(constructor5);
                                    } else {
                                        startRestartGroup.useNode();
                                    }
                                    Composer m5397constructorimpl5 = Updater.m5397constructorimpl(startRestartGroup);
                                    Updater.m5404setimpl(m5397constructorimpl5, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl5.getInserting() || !Intrinsics.areEqual(m5397constructorimpl5.rememberedValue(), Integer.valueOf(hashCode5))) {
                                        m5397constructorimpl5.updateRememberedValue(Integer.valueOf(hashCode5));
                                        m5397constructorimpl5.apply(Integer.valueOf(hashCode5), setCompositeKeyHash5);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1205752205, "C91@3552L6:ListItem.kt#o4hur0");
                                    function35.invoke(rowScopeInstance2, startRestartGroup, Integer.valueOf(((i13 >> 9) & b.p) | 6));
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    startRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                } else {
                                    startRestartGroup.startReplaceGroup(2016654297);
                                }
                                startRestartGroup.endReplaceGroup();
                                ListItem$lambda$11$PrimaryContentStyle(0, title, startRestartGroup, (i13 << 3) & b.p, 1);
                                if (function38 != null) {
                                    startRestartGroup.startReplaceGroup(2020330835);
                                    ComposerKt.sourceInformation(startRestartGroup, "96@3747L317,96@3715L350");
                                    ListItem$lambda$11$SecondaryContentStyle(0, ComposableLambdaKt.rememberComposableLambda(60127127, true, new Function2() { // from class: com.moneyfarm.ds.composables.ListItemKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit ListItem$lambda$11$lambda$10$lambda$6$lambda$5;
                                            ListItem$lambda$11$lambda$10$lambda$6$lambda$5 = ListItemKt.ListItem$lambda$11$lambda$10$lambda$6$lambda$5(Function3.this, (Composer) obj, ((Integer) obj2).intValue());
                                            return ListItem$lambda$11$lambda$10$lambda$6$lambda$5;
                                        }
                                    }, startRestartGroup, 54), startRestartGroup, 48, 1);
                                } else {
                                    startRestartGroup.startReplaceGroup(2016654297);
                                }
                                startRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                startRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                if (function23 == null && function25 == null) {
                                    startRestartGroup.startReplaceGroup(2003073283);
                                } else {
                                    startRestartGroup.startReplaceGroup(2007210698);
                                    ComposerKt.sourceInformation(startRestartGroup, "108@4171L505");
                                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null);
                                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                                    Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, end, startRestartGroup, 54);
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int hashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                                    CompositionLocalMap currentCompositionLocalMap6 = startRestartGroup.getCurrentCompositionLocalMap();
                                    Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    startRestartGroup.startReusableNode();
                                    if (startRestartGroup.getInserting()) {
                                        startRestartGroup.createNode(constructor6);
                                    } else {
                                        startRestartGroup.useNode();
                                    }
                                    Composer m5397constructorimpl6 = Updater.m5397constructorimpl(startRestartGroup);
                                    Updater.m5404setimpl(m5397constructorimpl6, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m5404setimpl(m5397constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (m5397constructorimpl6.getInserting() || !Intrinsics.areEqual(m5397constructorimpl6.rememberedValue(), Integer.valueOf(hashCode6))) {
                                        m5397constructorimpl6.updateRememberedValue(Integer.valueOf(hashCode6));
                                        m5397constructorimpl6.apply(Integer.valueOf(hashCode6), setCompositeKeyHash6);
                                    }
                                    Updater.m5404setimpl(m5397constructorimpl6, materializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1658673426, "C:ListItem.kt#o4hur0");
                                    if (function23 == null) {
                                        startRestartGroup.startReplaceGroup(-1658670917);
                                        startRestartGroup.endReplaceGroup();
                                    } else {
                                        startRestartGroup.startReplaceGroup(-1658670916);
                                        ComposerKt.sourceInformation(startRestartGroup, "*114@4472L48");
                                        ListItem$lambda$11$PrimaryContentStyle(TextAlign.INSTANCE.m8705getEnde0LSkKk(), function23, startRestartGroup, 0, 0);
                                        Unit unit3 = Unit.INSTANCE;
                                        startRestartGroup.endReplaceGroup();
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                    if (function25 == null) {
                                        startRestartGroup.startReplaceGroup(-1658580211);
                                        startRestartGroup.endReplaceGroup();
                                    } else {
                                        startRestartGroup.startReplaceGroup(-1658580210);
                                        ComposerKt.sourceInformation(startRestartGroup, "*116@4586L50");
                                        ListItem$lambda$11$SecondaryContentStyle(TextAlign.INSTANCE.m8705getEnde0LSkKk(), function25, startRestartGroup, 0, 0);
                                        Unit unit5 = Unit.INSTANCE;
                                        startRestartGroup.endReplaceGroup();
                                        Unit unit6 = Unit.INSTANCE;
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    startRestartGroup.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                }
                                startRestartGroup.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                startRestartGroup.endNode();
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                if (z4) {
                                    startRestartGroup.startReplaceGroup(-857352577);
                                    ComposerKt.sourceInformation(startRestartGroup, "125@4844L125");
                                    ChevronKt.m11403ChevronFNF3uiM(null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 0L, startRestartGroup, 54, 4);
                                } else {
                                    startRestartGroup.startReplaceGroup(-862153268);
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
                                function24 = function25;
                                function36 = function38;
                                function37 = function34;
                                z2 = z4;
                                modifier2 = modifier3;
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function26 = function23;
                            final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function39 = function35;
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup == null) {
                                final Modifier modifier4 = modifier2;
                                final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function310 = function36;
                                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListItemKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit ListItem$lambda$12;
                                        ListItem$lambda$12 = ListItemKt.ListItem$lambda$12(Function2.this, modifier4, function37, function26, function39, function310, function24, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                        return ListItem$lambda$12;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i10 = i9;
                        if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                        }
                        final Function2 function262 = function23;
                        final Function3 function392 = function35;
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    function35 = function32;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                    }
                    i9 = i2 & 128;
                    if (i9 != 0) {
                    }
                    i10 = i9;
                    if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                    }
                    final Function2 function2622 = function23;
                    final Function3 function3922 = function35;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                function23 = function2;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                function35 = function32;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                }
                i9 = i2 & 128;
                if (i9 != 0) {
                }
                i10 = i9;
                if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
                }
                final Function2 function26222 = function23;
                final Function3 function39222 = function35;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            function34 = function3;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function23 = function2;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            function35 = function32;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            i8 = i2 & 64;
            if (i8 != 0) {
            }
            i9 = i2 & 128;
            if (i9 != 0) {
            }
            i10 = i9;
            if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
            }
            final Function2 function262222 = function23;
            final Function3 function392222 = function35;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function34 = function3;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function23 = function2;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        function35 = function32;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        i8 = i2 & 64;
        if (i8 != 0) {
        }
        i9 = i2 & 128;
        if (i9 != 0) {
        }
        i10 = i9;
        if (startRestartGroup.shouldExecute((i3 & 4793491) == 4793490, i3 & 1)) {
        }
        final Function2 function2622222 = function23;
        final Function3 function3922222 = function35;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final void ListItem$lambda$11$PrimaryContentStyle(int i, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i2, int i3) {
        char c;
        int i4;
        ProvidableCompositionLocal<TextStyle> providableCompositionLocal;
        ComposerKt.sourceInformationMarkerStart(composer, -122919821, "C(PrimaryContentStyle)N(textAlign:c#ui.text.style.TextAlign,content)60@2431L10,63@2621L6,59@2358L321:ListItem.kt#o4hur0");
        int m8710getUnspecifiede0LSkKk = (i3 & 1) != 0 ? TextAlign.INSTANCE.m8710getUnspecifiede0LSkKk() : i;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-122919821, i2, -1, "com.moneyfarm.ds.composables.ListItem.<anonymous>.PrimaryContentStyle (ListItem.kt:59)");
        }
        ProvidedValue[] providedValueArr = new ProvidedValue[2];
        ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
        TextStyle body1 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1();
        if (TextAlign.m8700equalsimpl0(m8710getUnspecifiede0LSkKk, TextAlign.INSTANCE.m8710getUnspecifiede0LSkKk())) {
            c = 1;
            providableCompositionLocal = localTextStyle;
            i4 = 6;
        } else {
            c = 1;
            i4 = 6;
            int i5 = m8710getUnspecifiede0LSkKk;
            providableCompositionLocal = localTextStyle;
            body1 = TextStyle.m8295copyp1EtxEg$default(body1, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i5, 0, 0L, null, null, null, 0, 0, null, 16744447, null);
        }
        providedValueArr[0] = providableCompositionLocal.provides(body1);
        providedValueArr[c] = ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, i4).getText().getLabel().m12666getRegular0d7_KjU()));
        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, function2, composer, (i2 & b.p) | ProvidedValue.$stable);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    private static final void ListItem$lambda$11$SecondaryContentStyle(int i, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i2, int i3) {
        char c;
        int i4;
        ProvidableCompositionLocal<TextStyle> providableCompositionLocal;
        ComposerKt.sourceInformationMarkerStart(composer, -96166683, "C(SecondaryContentStyle)N(textAlign:c#ui.text.style.TextAlign,content)69@2881L10,72@3073L6,68@2808L325:ListItem.kt#o4hur0");
        int m8710getUnspecifiede0LSkKk = (i3 & 1) != 0 ? TextAlign.INSTANCE.m8710getUnspecifiede0LSkKk() : i;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-96166683, i2, -1, "com.moneyfarm.ds.composables.ListItem.<anonymous>.SecondaryContentStyle (ListItem.kt:68)");
        }
        ProvidedValue[] providedValueArr = new ProvidedValue[2];
        ProvidableCompositionLocal<TextStyle> localTextStyle = TextKt.getLocalTextStyle();
        TextStyle footer1 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getFooter1();
        if (TextAlign.m8700equalsimpl0(m8710getUnspecifiede0LSkKk, TextAlign.INSTANCE.m8710getUnspecifiede0LSkKk())) {
            c = 1;
            providableCompositionLocal = localTextStyle;
            i4 = 6;
        } else {
            c = 1;
            i4 = 6;
            int i5 = m8710getUnspecifiede0LSkKk;
            providableCompositionLocal = localTextStyle;
            footer1 = TextStyle.m8295copyp1EtxEg$default(footer1, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, i5, 0, 0L, null, null, null, 0, 0, null, 16744447, null);
        }
        providedValueArr[0] = providableCompositionLocal.provides(footer1);
        providedValueArr[c] = ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, i4).getText().getParagraph().m12677getLight0d7_KjU()));
        CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, function2, composer, (i2 & b.p) | ProvidedValue.$stable);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListItem$lambda$11$lambda$10$lambda$6$lambda$5(Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@3773L269:ListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(60127127, i, -1, "com.moneyfarm.ds.composables.ListItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ListItem.kt:97)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1443647483, "C101@4003L13:ListItem.kt#o4hur0");
            function3.invoke(rowScopeInstance, composer, 6);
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

    public static final void ListItemPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1616129302);
        ComposerKt.sourceInformation(startRestartGroup, "C(ListItemPreview)219@9099L4607:ListItem.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616129302, i, -1, "com.moneyfarm.ds.composables.ListItemPreview (ListItem.kt:219)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ListItemKt.INSTANCE.getLambda$1269557786$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ListItemKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ListItemPreview$lambda$13;
                    ListItemPreview$lambda$13 = ListItemKt.ListItemPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ListItemPreview$lambda$13;
                }
            });
        }
    }

    private static final float getIconSize() {
        return Dp.m8848constructorimpl(32);
    }
}
