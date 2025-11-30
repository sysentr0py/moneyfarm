package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.InfoBarMode;
import com.moneyfarm.ds.composables.InfoBarStyle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoBar.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a#\u0010\u000b\u001a\u00020\u00012\u0014\b\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\rH\u0001¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"InfoBar", "", "text", "", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Lcom/moneyfarm/ds/composables/InfoBarStyle;", "mode", "Lcom/moneyfarm/ds/composables/InfoBarMode;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/InfoBarStyle;Lcom/moneyfarm/ds/composables/InfoBarMode;Landroidx/compose/runtime/Composer;II)V", "InfoBarDefaultPreview", "args", "Lkotlin/Pair;", "(Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class InfoBarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoBar$lambda$3(String str, Modifier modifier, InfoBarStyle infoBarStyle, InfoBarMode infoBarMode, int i, int i2, Composer composer, int i3) {
        InfoBar(str, modifier, infoBarStyle, infoBarMode, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoBarDefaultPreview$lambda$5(Pair pair, int i, Composer composer, int i2) {
        InfoBarDefaultPreview(pair, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void InfoBar(final String text, Modifier modifier, InfoBarStyle infoBarStyle, InfoBarMode infoBarMode, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        int i6;
        final InfoBarStyle infoBarStyle2;
        final InfoBarMode infoBarMode2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        long m12517getRegular0d7_KjU;
        long m12516getLightest0d7_KjU;
        IconInterface iconInterface;
        InfoBarStyle.Default r1 = infoBarStyle;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer startRestartGroup = composer.startRestartGroup(505567638);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoBar)N(text,modifier,style,mode)58@2350L12,58@2318L45,50@2014L930:InfoBar.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= (i & 512) == 0 ? startRestartGroup.changed(r1) : startRestartGroup.changedInstance(r1) ? 256 : 128;
            }
            i5 = i2 & 8;
            if (i5 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= (i & 4096) == 0 ? startRestartGroup.changed(infoBarMode) : startRestartGroup.changedInstance(infoBarMode) ? 2048 : 1024;
            }
            i6 = i3;
            if (startRestartGroup.shouldExecute((i6 & 1171) == 1170, i6 & 1)) {
                startRestartGroup.skipToGroupEnd();
                infoBarStyle2 = r1;
                infoBarMode2 = infoBarMode;
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if (i4 != 0) {
                    r1 = InfoBarStyle.Default.INSTANCE;
                }
                InfoBarStyle infoBarStyle3 = r1;
                InfoBarMode infoBarMode3 = i5 != 0 ? InfoBarMode.Default.INSTANCE : infoBarMode;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(505567638, i6, -1, "com.moneyfarm.ds.composables.InfoBar (InfoBar.kt:25)");
                }
                if (Intrinsics.areEqual(infoBarStyle3, InfoBarStyle.Default.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(-1084529930);
                    ComposerKt.sourceInformation(startRestartGroup, "30@1291L6,31@1378L6");
                    m12517getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU();
                    m12516getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                } else if (Intrinsics.areEqual(infoBarStyle3, InfoBarStyle.FeaturePrimary.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(-1084309241);
                    ComposerKt.sourceInformation(startRestartGroup, "35@1514L6,36@1591L6");
                    m12517getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getFeature().getPrimary().m12507getRegular0d7_KjU();
                    m12516getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getFeature().getPrimary().m12506getLightest0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!Intrinsics.areEqual(infoBarStyle3, InfoBarStyle.FeatureSecondary.INSTANCE)) {
                        startRestartGroup.startReplaceGroup(519203459);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-1084102781);
                    ComposerKt.sourceInformation(startRestartGroup, "40@1722L6,41@1801L6");
                    m12517getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getFeature().getSecondary().m12517getRegular0d7_KjU();
                    m12516getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getFeature().getSecondary().m12516getLightest0d7_KjU();
                    startRestartGroup.endReplaceGroup();
                }
                long j = m12517getRegular0d7_KjU;
                long j2 = m12516getLightest0d7_KjU;
                boolean z = infoBarMode3 instanceof InfoBarMode.Clickable;
                if (z) {
                    iconInterface = ((InfoBarMode.Clickable) infoBarMode3).getIcon();
                } else if (infoBarMode3 instanceof InfoBarMode.Icon) {
                    iconInterface = ((InfoBarMode.Icon) infoBarMode3).getIcon();
                } else {
                    if (!Intrinsics.areEqual(infoBarMode3, InfoBarMode.Default.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iconInterface = null;
                }
                IconInterface iconInterface2 = iconInterface;
                if (z) {
                    ClickableKt.m687clickableoSLSa3U$default(modifier4, true, text, Role.m8022boximpl(Role.INSTANCE.m8029getButtono7Vup1c()), null, ((InfoBarMode.Clickable) infoBarMode3).getOnClick(), 8, null);
                }
                Modifier modifier5 = modifier4;
                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(DSExtensionsKt.bottomBorder(BackgroundKt.m646backgroundbw27NRU$default(modifier4, j, null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6), startRestartGroup, 0), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN4);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1055031604, "C67@2691L10,62@2517L247:InfoBar.kt#o4hur0");
                InfoBarMode infoBarMode4 = infoBarMode3;
                TextKt.m2626Text4IGK_g(text, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel3(), startRestartGroup, i6 & 14, 3120, 55288);
                startRestartGroup = startRestartGroup;
                if (iconInterface2 == null) {
                    startRestartGroup.startReplaceGroup(-1054779824);
                } else {
                    startRestartGroup.startReplaceGroup(-1054779823);
                    ComposerKt.sourceInformation(startRestartGroup, "*71@2797L131");
                    UniconKt.m12227UniconfWhpE4E(iconInterface2, null, null, j2, false, 0, startRestartGroup, 48, 52);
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
                modifier3 = modifier5;
                infoBarStyle2 = infoBarStyle3;
                infoBarMode2 = infoBarMode4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoBarKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InfoBar$lambda$3;
                        InfoBar$lambda$3 = InfoBarKt.InfoBar$lambda$3(text, modifier3, infoBarStyle2, infoBarMode2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InfoBar$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        i6 = i3;
        if (startRestartGroup.shouldExecute((i6 & 1171) == 1170, i6 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void InfoBarDefaultPreview(@PreviewParameter(provider = InfoBarProvider.class) final Pair<? extends InfoBarStyle, ? extends InfoBarMode> args, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(args, "args");
        Composer startRestartGroup = composer.startRestartGroup(-324965401);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoBarDefaultPreview)N(args)114@4440L246,114@4425L261:InfoBar.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(args) : startRestartGroup.changedInstance(args) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-324965401, i2, -1, "com.moneyfarm.ds.composables.InfoBarDefaultPreview (InfoBar.kt:112)");
            }
            final InfoBarStyle component1 = args.component1();
            final InfoBarMode component2 = args.component2();
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-590081181, true, new Function2() { // from class: com.moneyfarm.ds.composables.InfoBarKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoBarDefaultPreview$lambda$4;
                    InfoBarDefaultPreview$lambda$4 = InfoBarKt.InfoBarDefaultPreview$lambda$4(InfoBarStyle.this, component2, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoBarDefaultPreview$lambda$4;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.InfoBarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoBarDefaultPreview$lambda$5;
                    InfoBarDefaultPreview$lambda$5 = InfoBarKt.InfoBarDefaultPreview$lambda$5(Pair.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoBarDefaultPreview$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoBarDefaultPreview$lambda$4(InfoBarStyle infoBarStyle, InfoBarMode infoBarMode, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@4450L230:InfoBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-590081181, i, -1, "com.moneyfarm.ds.composables.InfoBarDefaultPreview.<anonymous> (InfoBar.kt:115)");
            }
            InfoBar("Do you know that Moneyfarm has more than 90,000 investors and manages £2.5 billion for them", PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(4)), infoBarStyle, infoBarMode, composer, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
