package com.moneyfarm.ds.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.rudderstack.android.sdk.core.ReportManager;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuickActionListItem.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0091\u0001\u0010\u0006\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\n2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2 \b\u0002\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012¢\u0006\u0002\b\n¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0002\u0010\u001a\"\u0015\u0010\u0000\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0012\u0010\u0004\u001a\u00020\u00018Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u001e"}, d2 = {"IconSize", "Landroidx/compose/ui/unit/Dp;", "getIconSize", "()F", "QuickActionListVerticalSpacing", "getQuickActionListVerticalSpacing", "QuickActionListItem", "", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "description", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lcom/mikepenz/iconics/typeface/IIcon;", "onClick", "tags", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "chevron", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lcom/mikepenz/iconics/typeface/IIcon;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZZLandroidx/compose/runtime/Composer;II)V", "QuickActionListItemCompleteContent", "(ZLandroidx/compose/runtime/Composer;I)V", "QuickActionListItemCompletePreview", "QuickActionListItemBaseContent", "QuickActionListItemBasePreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class QuickActionListItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItem$lambda$5(Function2 function2, Function2 function22, Modifier modifier, IIcon iIcon, Function0 function0, Function3 function3, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        QuickActionListItem(function2, function22, modifier, iIcon, function0, function3, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemBaseContent$lambda$12(boolean z, int i, Composer composer, int i2) {
        QuickActionListItemBaseContent(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemBasePreview$lambda$15(boolean z, int i, Composer composer, int i2) {
        QuickActionListItemBasePreview(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemCompleteContent$lambda$8(boolean z, int i, Composer composer, int i2) {
        QuickActionListItemCompleteContent(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemCompletePreview$lambda$11(boolean z, int i, Composer composer, int i2) {
        QuickActionListItemCompletePreview(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final float getQuickActionListVerticalSpacing() {
        return Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QuickActionListItem(final Function2<? super Composer, ? super Integer, Unit> label, final Function2<? super Composer, ? super Integer, Unit> description, Modifier modifier, IIcon iIcon, Function0<Unit> function0, Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, boolean z, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        Function0<Unit> function02;
        int i6;
        int i7;
        final boolean z3;
        int i8;
        int i9;
        Composer composer2;
        final IIcon iIcon2;
        final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function32;
        final Modifier modifier3;
        final Function0<Unit> function03;
        final boolean z4;
        ScopeUpdateScope endRestartGroup;
        int i10;
        String str;
        IIcon iIcon3;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(description, "description");
        Composer startRestartGroup = composer.startRestartGroup(-694261687);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionListItem)N(label,description,modifier,icon,onClick,tags,chevron,enabled)47@1865L1573:QuickActionListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(label) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(description) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(iIcon) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    function02 = function0;
                    i3 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= startRestartGroup.changedInstance(function3) ? 131072 : 65536;
                    }
                    i7 = i2 & 64;
                    if (i7 == 0) {
                        i3 |= 1572864;
                        z3 = z;
                    } else {
                        z3 = z;
                        if ((i & 1572864) == 0) {
                            i3 |= startRestartGroup.changed(z3) ? 1048576 : 524288;
                        }
                    }
                    i8 = i2 & 128;
                    if (i8 == 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i9 = i8;
                        i3 |= startRestartGroup.changed(z2) ? 8388608 : 4194304;
                        if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            iIcon2 = iIcon;
                            function32 = function3;
                            modifier3 = modifier2;
                            function03 = function02;
                            z4 = z2;
                        } else {
                            Modifier modifier4 = i11 != 0 ? Modifier.INSTANCE : modifier2;
                            IIcon iIcon4 = i4 != 0 ? null : iIcon;
                            Function0<Unit> function04 = i5 != 0 ? null : function02;
                            Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function33 = i6 == 0 ? function3 : null;
                            if (i7 != 0) {
                                z3 = true;
                            }
                            boolean z5 = i9 != 0 ? true : z2;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-694261687, i3, -1, "com.moneyfarm.ds.composables.QuickActionListItem (QuickActionListItem.kt:47)");
                            }
                            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(AlphaKt.alpha(function04 == null ? modifier4 : ClickableKt.m687clickableoSLSa3U$default(modifier4, z5, null, null, null, function04, 14, null), z5 ? 1.0f : 0.5f), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int i12 = i3;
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
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -679990756, "C65@2519L810:QuickActionListItem.kt#o4hur0");
                            if (iIcon4 == null) {
                                startRestartGroup.startReplaceGroup(-680013605);
                                startRestartGroup.endReplaceGroup();
                                iIcon3 = iIcon4;
                                i10 = 0;
                                composer2 = startRestartGroup;
                                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                            } else {
                                startRestartGroup.startReplaceGroup(-680013604);
                                ComposerKt.sourceInformation(startRestartGroup, "*60@2382L6,61@2463L6,56@2206L301");
                                i10 = 0;
                                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                UniconKt.m12228UniconWithRoundBGlqbfp2Q(iIcon4, null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(32)), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, startRestartGroup, ((i12 >> 9) & 14) | 48, 208);
                                iIcon3 = iIcon4;
                                composer2 = startRestartGroup;
                                Unit unit = Unit.INSTANCE;
                                composer2.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer2, 6);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i10));
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, weight$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                            }
                            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -750780361, "C69@2654L437,81@3177L10,82@3251L6,80@3100L223:QuickActionListItem.kt#o4hur0");
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_43, centerVertically2, composer2, 54);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                            }
                            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 727603635, "C74@2901L10,75@2978L6,73@2820L230:QuickActionListItem.kt#o4hur0");
                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getLabel2()), ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12666getRegular0d7_KjU()))}, label, composer2, ProvidedValue.$stable | ((i12 << 3) & b.p));
                            if (function33 == null) {
                                composer2.startReplaceGroup(727842922);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-946352521);
                                ComposerKt.sourceInformation(composer2, "78@3069L12");
                                function33.invoke(rowScopeInstance2, composer2, Integer.valueOf(((i12 >> 12) & b.p) | 6));
                                composer2.endReplaceGroup();
                                Unit unit3 = Unit.INSTANCE;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getFooter1()), ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getParagraph().m12677getLight0d7_KjU()))}, description, composer2, ProvidedValue.$stable | (i12 & b.p));
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (z3) {
                                composer2.startReplaceGroup(809384798);
                                ComposerKt.sourceInformation(composer2, "86@3347L89");
                                ChevronKt.m11403ChevronFNF3uiM(null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM()), 0L, composer2, 54, 4);
                            } else {
                                composer2.startReplaceGroup(-682199011);
                            }
                            composer2.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function32 = function33;
                            iIcon2 = iIcon3;
                            modifier3 = modifier4;
                            z4 = z5;
                            function03 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit QuickActionListItem$lambda$5;
                                    QuickActionListItem$lambda$5 = QuickActionListItemKt.QuickActionListItem$lambda$5(Function2.this, description, modifier3, iIcon2, function03, function32, z3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return QuickActionListItem$lambda$5;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i9 = i8;
                    if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                function02 = function0;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                i7 = i2 & 64;
                if (i7 == 0) {
                }
                i8 = i2 & 128;
                if (i8 == 0) {
                }
                i9 = i8;
                if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            function02 = function0;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            i7 = i2 & 64;
            if (i7 == 0) {
            }
            i8 = i2 & 128;
            if (i8 == 0) {
            }
            i9 = i8;
            if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        function02 = function0;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        i7 = i2 & 64;
        if (i7 == 0) {
        }
        i8 = i2 & 128;
        if (i8 == 0) {
        }
        i9 = i8;
        if (!startRestartGroup.shouldExecute((i3 & 4793491) != 4793490, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void QuickActionListItemCompleteContent(@PreviewParameter(provider = BooleanPreviewParamProvider.class) boolean z, Composer composer, final int i) {
        int i2;
        final boolean z2;
        Composer startRestartGroup = composer.startRestartGroup(-2105804562);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionListItemCompleteContent)N(enabled)102@3968L2,97@3723L582:QuickActionListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            z2 = z;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2105804562, i2, -1, "com.moneyfarm.ds.composables.QuickActionListItemCompleteContent (QuickActionListItem.kt:96)");
            }
            Function2<Composer, Integer, Unit> m11748getLambda$1623958331$designSystem_playStoreRelease = ComposableSingletons$QuickActionListItemKt.INSTANCE.m11748getLambda$1623958331$designSystem_playStoreRelease();
            Function2<Composer, Integer, Unit> lambda$1777074054$designSystem_playStoreRelease = ComposableSingletons$QuickActionListItemKt.INSTANCE.getLambda$1777074054$designSystem_playStoreRelease();
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("bitcoin-circle");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -748575088, "CC(remember):QuickActionListItem.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            z2 = z;
            QuickActionListItem(m11748getLambda$1623958331$designSystem_playStoreRelease, lambda$1777074054$designSystem_playStoreRelease, m1223paddingVpY3zN4$default, icon, (Function0) rememberedValue, ComposableSingletons$QuickActionListItemKt.INSTANCE.m11749getLambda$739257294$designSystem_playStoreRelease(), true, z2, startRestartGroup, ((i2 << 21) & 29360128) | 1794486, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemCompleteContent$lambda$8;
                    QuickActionListItemCompleteContent$lambda$8 = QuickActionListItemKt.QuickActionListItemCompleteContent$lambda$8(z2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemCompleteContent$lambda$8;
                }
            });
        }
    }

    public static final void QuickActionListItemCompletePreview(@PreviewParameter(provider = BooleanPreviewParamProvider.class) final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1081730691);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionListItemCompletePreview)N(enabled)121@4562L91,121@4547L106:QuickActionListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1081730691, i2, -1, "com.moneyfarm.ds.composables.QuickActionListItemCompletePreview (QuickActionListItem.kt:120)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1903881977, true, new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemCompletePreview$lambda$10;
                    QuickActionListItemCompletePreview$lambda$10 = QuickActionListItemKt.QuickActionListItemCompletePreview$lambda$10(z, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemCompletePreview$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemCompletePreview$lambda$11;
                    QuickActionListItemCompletePreview$lambda$11 = QuickActionListItemKt.QuickActionListItemCompletePreview$lambda$11(z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemCompletePreview$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemCompletePreview$lambda$10(final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C122@4580L67,122@4572L75:QuickActionListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1903881977, i, -1, "com.moneyfarm.ds.composables.QuickActionListItemCompletePreview.<anonymous> (QuickActionListItem.kt:122)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-70057155, true, new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemCompletePreview$lambda$10$lambda$9;
                    QuickActionListItemCompletePreview$lambda$10$lambda$9 = QuickActionListItemKt.QuickActionListItemCompletePreview$lambda$10$lambda$9(z, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemCompletePreview$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemCompletePreview$lambda$10$lambda$9(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@4594L43:QuickActionListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-70057155, i, -1, "com.moneyfarm.ds.composables.QuickActionListItemCompletePreview.<anonymous>.<anonymous> (QuickActionListItem.kt:123)");
            }
            QuickActionListItemCompleteContent(z, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void QuickActionListItemBaseContent(@PreviewParameter(provider = BooleanPreviewParamProvider.class) boolean z, Composer composer, final int i) {
        int i2;
        final boolean z2;
        Composer startRestartGroup = composer.startRestartGroup(2123801430);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionListItemBaseContent)N(enabled)131@4801L243:QuickActionListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            z2 = z;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2123801430, i2, -1, "com.moneyfarm.ds.composables.QuickActionListItemBaseContent (QuickActionListItem.kt:130)");
            }
            z2 = z;
            QuickActionListItem(ComposableSingletons$QuickActionListItemKt.INSTANCE.getLambda$600869549$designSystem_playStoreRelease(), ComposableSingletons$QuickActionListItemKt.INSTANCE.m11750getLambda$847137298$designSystem_playStoreRelease(), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), null, null, null, false, z2, startRestartGroup, ((i2 << 21) & 29360128) | 1573302, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemBaseContent$lambda$12;
                    QuickActionListItemBaseContent$lambda$12 = QuickActionListItemKt.QuickActionListItemBaseContent$lambda$12(z2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemBaseContent$lambda$12;
                }
            });
        }
    }

    public static final void QuickActionListItemBasePreview(@PreviewParameter(provider = BooleanPreviewParamProvider.class) final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1147091995);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionListItemBasePreview)N(enabled)144@5297L87,144@5282L102:QuickActionListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1147091995, i2, -1, "com.moneyfarm.ds.composables.QuickActionListItemBasePreview (QuickActionListItem.kt:143)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1064548193, true, new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemBasePreview$lambda$14;
                    QuickActionListItemBasePreview$lambda$14 = QuickActionListItemKt.QuickActionListItemBasePreview$lambda$14(z, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemBasePreview$lambda$14;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemBasePreview$lambda$15;
                    QuickActionListItemBasePreview$lambda$15 = QuickActionListItemKt.QuickActionListItemBasePreview$lambda$15(z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemBasePreview$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemBasePreview$lambda$14(final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C145@5315L63,145@5307L71:QuickActionListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1064548193, i, -1, "com.moneyfarm.ds.composables.QuickActionListItemBasePreview.<anonymous> (QuickActionListItem.kt:145)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1737978459, true, new Function2() { // from class: com.moneyfarm.ds.composables.QuickActionListItemKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionListItemBasePreview$lambda$14$lambda$13;
                    QuickActionListItemBasePreview$lambda$14$lambda$13 = QuickActionListItemKt.QuickActionListItemBasePreview$lambda$14$lambda$13(z, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionListItemBasePreview$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionListItemBasePreview$lambda$14$lambda$13(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@5329L39:QuickActionListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1737978459, i, -1, "com.moneyfarm.ds.composables.QuickActionListItemBasePreview.<anonymous>.<anonymous> (QuickActionListItem.kt:146)");
            }
            QuickActionListItemBaseContent(z, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final float getIconSize() {
        return Dp.m8848constructorimpl(32);
    }
}
