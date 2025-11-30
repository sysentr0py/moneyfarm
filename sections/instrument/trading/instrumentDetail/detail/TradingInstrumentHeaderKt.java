package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.InstrumentHeaderKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TradingInstrumentHeader.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001am\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0001¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"TradingInstrumentHeader", "", "title", "", "description", "logo", "sector", "logoPlaceHolder", "", "textToCopy", "modifier", "Landroidx/compose/ui/Modifier;", "fxRate", "onInfoClick", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewTradingInstrumentHeader", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TradingInstrumentHeaderKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewTradingInstrumentHeader$lambda$12(int i, Composer composer, int i2) {
        PreviewTradingInstrumentHeader(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingInstrumentHeader$lambda$11(String str, String str2, String str3, String str4, int i, String str5, Modifier modifier, String str6, Function0 function0, int i2, int i3, Composer composer, int i4) {
        TradingInstrumentHeader(str, str2, str3, str4, i, str5, modifier, str6, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TradingInstrumentHeader(final String title, final String description, final String str, final String str2, final int i, final String str3, Modifier modifier, String str4, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        String str5;
        int i6;
        Composer composer2;
        final Function0<Unit> function02;
        final Modifier modifier3;
        final String str6;
        ScopeUpdateScope endRestartGroup;
        int i7;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Composer startRestartGroup = composer.startRestartGroup(1591370554);
        ComposerKt.sourceInformation(startRestartGroup, "C(TradingInstrumentHeader)N(title,description,logo,sector,logoPlaceHolder,textToCopy,modifier,fxRate,onInfoClick)45@1580L124,51@1717L15,52@1752L1735,44@1551L1963:TradingInstrumentHeader.kt#ktw3la");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(title) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(description) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= startRestartGroup.changed(i) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= startRestartGroup.changed(str3) ? 131072 : 65536;
        }
        int i8 = i3 & 64;
        if (i8 != 0) {
            i4 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 1048576 : 524288;
            i5 = i3 & 128;
            if (i5 == 0) {
                i4 |= 12582912;
            } else if ((12582912 & i2) == 0) {
                str5 = str4;
                i4 |= startRestartGroup.changed(str5) ? 8388608 : 4194304;
                i6 = i3 & 256;
                if (i6 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    i4 |= startRestartGroup.changedInstance(function0) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                if (!startRestartGroup.shouldExecute((i4 & 38347923) != 38347922, i4 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    function02 = function0;
                    modifier3 = modifier2;
                    str6 = str5;
                } else {
                    if (i8 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i7 = i6;
                    } else {
                        i7 = i6;
                        modifier4 = modifier2;
                    }
                    final String str7 = i5 != 0 ? null : str5;
                    final Function0<Unit> function03 = i7 != 0 ? null : function0;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1591370554, i4, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeader (TradingInstrumentHeader.kt:44)");
                    }
                    composer2 = startRestartGroup;
                    InstrumentHeaderKt.InstrumentHeader(ComposableLambdaKt.rememberComposableLambda(735900210, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit TradingInstrumentHeader$lambda$0;
                            TradingInstrumentHeader$lambda$0 = TradingInstrumentHeaderKt.TradingInstrumentHeader$lambda$0(str, i, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return TradingInstrumentHeader$lambda$0;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-532442276, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TradingInstrumentHeader$lambda$1;
                            TradingInstrumentHeader$lambda$1 = TradingInstrumentHeaderKt.TradingInstrumentHeader$lambda$1(title, (Composer) obj, ((Integer) obj2).intValue());
                            return TradingInstrumentHeader$lambda$1;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(939836317, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TradingInstrumentHeader$lambda$10;
                            TradingInstrumentHeader$lambda$10 = TradingInstrumentHeaderKt.TradingInstrumentHeader$lambda$10(str2, str3, description, str7, function03, (Composer) obj, ((Integer) obj2).intValue());
                            return TradingInstrumentHeader$lambda$10;
                        }
                    }, startRestartGroup, 54), modifier4, composer2, ((i4 >> 9) & 7168) | 438, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str6 = str7;
                    function02 = function03;
                    modifier3 = modifier4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TradingInstrumentHeader$lambda$11;
                            TradingInstrumentHeader$lambda$11 = TradingInstrumentHeaderKt.TradingInstrumentHeader$lambda$11(title, description, str, str2, i, str3, modifier3, str6, function02, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return TradingInstrumentHeader$lambda$11;
                        }
                    });
                    return;
                }
                return;
            }
            str5 = str4;
            i6 = i3 & 256;
            if (i6 != 0) {
            }
            if (!startRestartGroup.shouldExecute((i4 & 38347923) != 38347922, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 128;
        if (i5 == 0) {
        }
        str5 = str4;
        i6 = i3 & 256;
        if (i6 != 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 38347923) != 38347922, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingInstrumentHeader$lambda$0(String str, int i, BoxScope InstrumentHeader, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(InstrumentHeader, "$this$InstrumentHeader");
        ComposerKt.sourceInformation(composer, "C46@1590L108:TradingInstrumentHeader.kt#ktw3la");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(735900210, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeader.<anonymous> (TradingInstrumentHeader.kt:46)");
            }
            InstrumentHeaderKt.InstrumentHeaderLogo(str, i, null, composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingInstrumentHeader$lambda$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@1719L11:TradingInstrumentHeader.kt#ktw3la");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-532442276, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeader.<anonymous> (TradingInstrumentHeader.kt:51)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TradingInstrumentHeader$lambda$10(String str, final String str2, String str3, String str4, Function0 function0, Composer composer, int i) {
        Clipboard clipboard;
        String str5;
        final CoroutineScope coroutineScope;
        String str6;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C53@1762L1719:TradingInstrumentHeader.kt#ktw3la");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(939836317, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeader.<anonymous> (TradingInstrumentHeader.kt:53)");
            }
            Alignment.Horizontal start = Alignment.INSTANCE.getStart();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, start, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -869015519, "C57@1958L7,58@1990L24,64@2282L244,63@2200L376:TradingInstrumentHeader.kt#ktw3la");
            ProvidableCompositionLocal<Clipboard> localClipboard = CompositionLocalsKt.getLocalClipboard();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer2.consume(localClipboard);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Clipboard clipboard2 = (Clipboard) consume;
            ComposerKt.sourceInformationMarkerStart(composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer2);
                composer2.updateRememberedValue(rememberedValue);
            }
            CoroutineScope coroutineScope2 = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (str == null) {
                composer2.startReplaceGroup(-868943849);
                composer2.endReplaceGroup();
                clipboard = clipboard2;
                coroutineScope = coroutineScope2;
                str5 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            } else {
                composer2.startReplaceGroup(-868943848);
                ComposerKt.sourceInformation(composer2, "*61@2106L10,61@2147L6,61@2058L115");
                clipboard = clipboard2;
                str5 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                coroutineScope = coroutineScope2;
                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                TextKt.m2626Text4IGK_g(str3, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean z = str2 != null;
            ComposerKt.sourceInformationMarkerStart(composer2, 803261511, "CC(remember):TradingInstrumentHeader.kt#9igjgp");
            final Clipboard clipboard3 = clipboard;
            boolean changedInstance = composer2.changedInstance(coroutineScope) | composer2.changed(str2) | composer2.changedInstance(clipboard3);
            Object rememberedValue2 = composer2.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TradingInstrumentHeader$lambda$10$lambda$9$lambda$4$lambda$3;
                        TradingInstrumentHeader$lambda$10$lambda$9$lambda$4$lambda$3 = TradingInstrumentHeaderKt.TradingInstrumentHeader$lambda$10$lambda$9$lambda$4$lambda$3(CoroutineScope.this, str2, clipboard3);
                        return TradingInstrumentHeader$lambda$10$lambda$9$lambda$4$lambda$3;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            TextKt.m2626Text4IGK_g(str3, ClickableKt.m687clickableoSLSa3U$default(companion2, z, null, null, null, (Function0) rememberedValue2, 14, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131068);
            if (str4 == null) {
                composer.startReplaceGroup(-868364924);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-868364923);
                ComposerKt.sourceInformation(composer, "*74@2629L828");
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_42, centerVertically, composer, 48);
                String str7 = str5;
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str7);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion3);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                String str8 = str6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str8);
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
                ComposerKt.sourceInformationMarkerStart(composer, -727390345, "C78@2827L103:TradingInstrumentHeader.kt#ktw3la");
                Modifier weight = rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str7);
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, weight);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str8);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 2132192853, "C79@2896L12:TradingInstrumentHeader.kt#ktw3la");
                TextKt.m2626Text4IGK_g(str4, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (function0 == null) {
                    composer.startReplaceGroup(-727258690);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-727258689);
                    ComposerKt.sourceInformation(composer, "*88@3358L6,82@2994L423");
                    UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, ClickableKt.m687clickableoSLSa3U$default(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), false, null, null, null, function0, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
                    Unit unit3 = Unit.INSTANCE;
                    composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Unit unit5 = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            }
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
    public static final Unit TradingInstrumentHeader$lambda$10$lambda$9$lambda$4$lambda$3(CoroutineScope coroutineScope, String str, Clipboard clipboard) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TradingInstrumentHeaderKt$TradingInstrumentHeader$3$1$2$1$1(str, clipboard, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final void PreviewTradingInstrumentHeader(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-32283966);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewTradingInstrumentHeader)101@3597L288:TradingInstrumentHeader.kt#ktw3la");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-32283966, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.PreviewTradingInstrumentHeader (TradingInstrumentHeader.kt:100)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TradingInstrumentHeaderKt.INSTANCE.getLambda$1891600383$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.TradingInstrumentHeaderKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewTradingInstrumentHeader$lambda$12;
                    PreviewTradingInstrumentHeader$lambda$12 = TradingInstrumentHeaderKt.PreviewTradingInstrumentHeader$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewTradingInstrumentHeader$lambda$12;
                }
            });
        }
    }
}
