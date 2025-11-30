package com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: FilterPageContent.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0094\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0014H\u0001¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"FilterPageContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "toolbarIcon", "Lcom/moneyfarm/ds/HugeIcons;", "resetMessage", "", "applyMessage", "resetEnabled", "", "applyEnabled", "title", "onToolbarActionClick", "Lkotlin/Function0;", "onResetClick", "onApplyClick", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/HugeIcons;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "FilterPageContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FilterPageContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterPageContent$lambda$5(Modifier modifier, HugeIcons hugeIcons, String str, String str2, boolean z, boolean z2, String str3, Function0 function0, Function0 function02, Function0 function03, Function3 function3, int i, int i2, int i3, Composer composer, int i4) {
        FilterPageContent(modifier, hugeIcons, str, str2, z, z2, str3, function0, function02, function03, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterPageContentPreview$lambda$6(int i, Composer composer, int i2) {
        FilterPageContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FilterPageContent(Modifier modifier, HugeIcons hugeIcons, String str, String str2, boolean z, boolean z2, final String title, final Function0<Unit> onToolbarActionClick, final Function0<Unit> onResetClick, final Function0<Unit> onApplyClick, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        String str3;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        boolean z5;
        Composer composer2;
        Modifier modifier2;
        final HugeIcons hugeIcons2;
        final boolean z6;
        final String str4;
        final boolean z7;
        final String str5;
        ScopeUpdateScope endRestartGroup;
        final HugeIcons hugeIcons3;
        int i8;
        Modifier modifier3;
        String str6;
        int i9;
        int i10;
        boolean z8;
        String str7;
        final Modifier modifier4;
        int i11;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onToolbarActionClick, "onToolbarActionClick");
        Intrinsics.checkNotNullParameter(onResetClick, "onResetClick");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1941177156);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterPageContent)N(modifier,toolbarIcon,resetMessage,applyMessage,resetEnabled,applyEnabled,title,onToolbarActionClick,onResetClick,onApplyClick,content)39@1683L990:FilterPageContent.kt#yoj6jn");
        int i14 = i3 & 1;
        if (i14 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            if ((i3 & 2) == 0) {
                if ((i & 64) == 0 ? startRestartGroup.changed(hugeIcons) : startRestartGroup.changedInstance(hugeIcons)) {
                    i13 = 32;
                    i4 |= i13;
                }
            }
            i13 = 16;
            i4 |= i13;
        }
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0) {
                str3 = str;
                if (startRestartGroup.changed(str3)) {
                    i12 = 256;
                    i4 |= i12;
                }
            } else {
                str3 = str;
            }
            i12 = 128;
            i4 |= i12;
        } else {
            str3 = str;
        }
        if ((i & 3072) == 0) {
            if ((i3 & 8) == 0 && startRestartGroup.changed(str2)) {
                i11 = 2048;
                i4 |= i11;
            }
            i11 = 1024;
            i4 |= i11;
        }
        int i15 = i3 & 16;
        if (i15 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            z3 = z;
            i4 |= startRestartGroup.changed(z3) ? 16384 : 8192;
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z4 = z2;
            } else {
                z4 = z2;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= startRestartGroup.changed(z4) ? 131072 : 65536;
                }
            }
            if ((i & 1572864) == 0) {
                i4 |= startRestartGroup.changed(title) ? 1048576 : 524288;
            }
            if ((i & 12582912) == 0) {
                i4 |= startRestartGroup.changedInstance(onToolbarActionClick) ? 8388608 : 4194304;
            }
            if ((i & 100663296) == 0) {
                i4 |= startRestartGroup.changedInstance(onResetClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if ((i & 805306368) == 0) {
                i4 |= startRestartGroup.changedInstance(onApplyClick) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
            }
            if ((i2 & 6) != 0) {
                i6 = i2 | (startRestartGroup.changedInstance(content) ? 4 : 2);
            } else {
                i6 = i2;
            }
            i7 = i4;
            if ((i4 & 306783379) == 306783378 && (i6 & 3) == 2) {
                z5 = false;
                if (!startRestartGroup.shouldExecute(z5, i7 & 1)) {
                    startRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(startRestartGroup, "29@1256L7,30@1370L7");
                    if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        int i16 = (i3 & 2) != 0 ? i7 & (-113) : i7;
                        if ((i3 & 4) != 0) {
                            i16 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            i16 &= -7169;
                        }
                        hugeIcons3 = hugeIcons;
                        i10 = i16;
                        z8 = z4;
                        str7 = str3;
                        modifier4 = modifier;
                        str5 = str2;
                    } else {
                        Modifier.Companion companion = i14 != 0 ? Modifier.INSTANCE : modifier;
                        if ((i3 & 2) != 0) {
                            hugeIcons3 = HugeIcons.INSTANCE.getIcon("cancel-01");
                            i8 = i7 & (-113);
                        } else {
                            hugeIcons3 = hugeIcons;
                            i8 = i7;
                        }
                        if ((i3 & 4) != 0) {
                            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localSmithers);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            modifier3 = companion;
                            i8 &= -897;
                            str3 = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13597getDiscoverExecutionOnlySearchFilterResetJxLJQgU(), new MfSParam[0]);
                        } else {
                            modifier3 = companion;
                        }
                        if ((i3 & 8) != 0) {
                            ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume2 = startRestartGroup.consume(localSmithers2);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            str6 = ((SmithersContext) consume2).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13550getDiscoverExecutionOnlySearchFilterApplyJxLJQgU(), new MfSParam[0]);
                            i9 = i8 & (-7169);
                        } else {
                            str6 = str2;
                            i9 = i8;
                        }
                        if (i15 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            str5 = str6;
                            i10 = i9;
                            str7 = str3;
                            modifier4 = modifier3;
                            z8 = true;
                        } else {
                            i10 = i9;
                            z8 = z4;
                            str7 = str3;
                            str5 = str6;
                            modifier4 = modifier3;
                        }
                    }
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1941177156, i10, i6, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContent (FilterPageContent.kt:38)");
                    }
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    String str8 = str7;
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    int i17 = i6;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1161819225, "C41@1766L43,45@1877L276,40@1735L428,55@2172L65,59@2247L401,72@2657L10:FilterPageContent.kt#yoj6jn");
                    modifier2 = modifier4;
                    MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1555245585, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit FilterPageContent$lambda$4$lambda$0;
                            FilterPageContent$lambda$4$lambda$0 = FilterPageContentKt.FilterPageContent$lambda$4$lambda$0(title, (Composer) obj, ((Integer) obj2).intValue());
                            return FilterPageContent$lambda$4$lambda$0;
                        }
                    }, startRestartGroup, 54), null, null, true, ComposableLambdaKt.rememberComposableLambda(172294643, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit FilterPageContent$lambda$4$lambda$2;
                            FilterPageContent$lambda$4$lambda$2 = FilterPageContentKt.FilterPageContent$lambda$4$lambda$2(Function0.this, hugeIcons3, modifier4, (Composer) obj, ((Integer) obj2).intValue());
                            return FilterPageContent$lambda$4$lambda$2;
                        }
                    }, startRestartGroup, 54), null, null, startRestartGroup, 27654, 102);
                    Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
                    Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -727676794, "C56@2214L13:FilterPageContent.kt#yoj6jn");
                    content.invoke(columnScopeInstance2, startRestartGroup, Integer.valueOf(((i17 << 3) & b.p) | 6));
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    boolean z9 = z3;
                    composer2 = startRestartGroup;
                    boolean z10 = z8;
                    StickyButtonKt.StickyButton(new ButtonSimpleModel[]{new ButtonSimpleModel(str8, z9, false, null, null, ButtonSimpleStyle.Secondary.INSTANCE, onResetClick, 28, null), new ButtonSimpleModel(str5, z10, false, null, null, null, onApplyClick, 60, null)}, null, null, null, composer2, 0, 14);
                    SpacersKt.Spacer16(composer2, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    hugeIcons2 = hugeIcons3;
                    str4 = str8;
                    z6 = z9;
                    z7 = z10;
                } else {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    hugeIcons2 = hugeIcons;
                    z6 = z3;
                    str4 = str3;
                    z7 = z4;
                    str5 = str2;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    final Modifier modifier5 = modifier2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit FilterPageContent$lambda$5;
                            FilterPageContent$lambda$5 = FilterPageContentKt.FilterPageContent$lambda$5(Modifier.this, hugeIcons2, str4, str5, z6, z7, title, onToolbarActionClick, onResetClick, onApplyClick, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return FilterPageContent$lambda$5;
                        }
                    });
                    return;
                }
                return;
            }
            z5 = true;
            if (!startRestartGroup.shouldExecute(z5, i7 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        z3 = z;
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        if ((i & 1572864) == 0) {
        }
        if ((i & 12582912) == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if ((i2 & 6) != 0) {
        }
        i7 = i4;
        if ((i4 & 306783379) == 306783378) {
            z5 = false;
            if (!startRestartGroup.shouldExecute(z5, i7 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        z5 = true;
        if (!startRestartGroup.shouldExecute(z5, i7 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterPageContent$lambda$4$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@1784L11:FilterPageContent.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1555245585, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContent.<anonymous>.<anonymous> (FilterPageContent.kt:42)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterPageContent$lambda$4$lambda$2(Function0 function0, final HugeIcons hugeIcons, final Modifier modifier, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@1938L201,46@1895L244:FilterPageContent.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(172294643, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContent.<anonymous>.<anonymous> (FilterPageContent.kt:46)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(-319536753, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FilterPageContent$lambda$4$lambda$2$lambda$1;
                    FilterPageContent$lambda$4$lambda$2$lambda$1 = FilterPageContentKt.FilterPageContent$lambda$4$lambda$2$lambda$1(HugeIcons.this, modifier, (Composer) obj, ((Integer) obj2).intValue());
                    return FilterPageContent$lambda$4$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterPageContent$lambda$4$lambda$2$lambda$1(HugeIcons hugeIcons, Modifier modifier, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C47@1960L161:FilterPageContent.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-319536753, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContent.<anonymous>.<anonymous>.<anonymous> (FilterPageContent.kt:47)");
            }
            UniconKt.m12227UniconfWhpE4E(hugeIcons, null, modifier, 0L, false, 0, composer, HugeIcons.$stable | 48, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void FilterPageContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(74209667);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterPageContentPreview)80@2840L554:FilterPageContent.kt#yoj6jn");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(74209667, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentPreview (FilterPageContent.kt:79)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$FilterPageContentKt.INSTANCE.getLambda$54347775$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FilterPageContentPreview$lambda$6;
                    FilterPageContentPreview$lambda$6 = FilterPageContentKt.FilterPageContentPreview$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FilterPageContentPreview$lambda$6;
                }
            });
        }
    }
}
