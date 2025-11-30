package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mikepenz.iconics.typeface.IIcon;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuListItem.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"MenuListItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "leftIcon", "Lcom/moneyfarm/ds/components/models/Illustration;", "text", "", "rightIcon", "Lcom/mikepenz/iconics/typeface/IIcon;", "isFirst", "", "onClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/components/models/Illustration;Ljava/lang/String;Lcom/mikepenz/iconics/typeface/IIcon;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MenuListPreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MenuListItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuListItem$lambda$2(Modifier modifier, Illustration illustration, String str, IIcon iIcon, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        MenuListItem(modifier, illustration, str, iIcon, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuListPreview$lambda$3(int i, Composer composer, int i2) {
        MenuListPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void MenuListItem(Modifier modifier, final Illustration leftIcon, final String text, IIcon iIcon, boolean z, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        IIcon iIcon2;
        boolean z2;
        Composer composer2;
        final Modifier modifier3;
        final IIcon iIcon3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        int i4;
        IIcon iIcon4;
        boolean z4;
        int hashCode;
        Composer m5397constructorimpl;
        String str;
        String str2;
        Composer composer3;
        Modifier modifier5;
        Object obj;
        String str3;
        String str4;
        int i5;
        int i6;
        BorderStroke m676BorderStrokecXLIe8U;
        int hashCode2;
        Composer m5397constructorimpl2;
        int i7;
        Intrinsics.checkNotNullParameter(leftIcon, "leftIcon");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-1153035306);
        ComposerKt.sourceInformation(startRestartGroup, "C(MenuListItem)N(modifier,leftIcon,text,rightIcon,isFirst,onClick)29@1300L1902:MenuListItem.kt#o4hur0");
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= startRestartGroup.changed(leftIcon) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(text) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                iIcon2 = iIcon;
                if (startRestartGroup.changedInstance(iIcon2)) {
                    i7 = 2048;
                    i3 |= i7;
                }
            } else {
                iIcon2 = iIcon;
            }
            i7 = 1024;
            i3 |= i7;
        } else {
            iIcon2 = iIcon;
        }
        int i9 = i2 & 16;
        if (i9 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onClick) ? 131072 : 65536;
            }
            if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    modifier4 = modifier2;
                    i4 = i3;
                    iIcon4 = iIcon2;
                } else {
                    Modifier.Companion companion = i8 != 0 ? Modifier.INSTANCE : modifier2;
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        iIcon2 = HugeIcons.INSTANCE.getIcon("arrow-right-01");
                    }
                    modifier4 = companion;
                    i4 = i3;
                    iIcon4 = iIcon2;
                    if (i9 != 0) {
                        z4 = false;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1153035306, i4, -1, "com.moneyfarm.ds.composables.MenuListItem (MenuListItem.kt:28)");
                        }
                        int i10 = i4;
                        Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12349getXxxlD9Ej5fM()), false, null, null, null, onClick, 15, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (!startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor);
                        } else {
                            startRestartGroup.useNode();
                        }
                        m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2015457697, "C65@2490L99,61@2375L821:MenuListItem.kt#o4hur0");
                        if (!(leftIcon instanceof Illustration.Drawable)) {
                            startRestartGroup.startReplaceGroup(-2015440617);
                            ComposerKt.sourceInformation(startRestartGroup, "43@1763L29,45@1883L6,40@1622L313");
                            composer3 = startRestartGroup;
                            str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                            str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                            modifier5 = modifier4;
                            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(((Illustration.Drawable) leftIcon).m11297unboximpl(), startRestartGroup, 0), (String) null, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), composer3, 432, 0);
                            composer3.endReplaceGroup();
                            obj = null;
                            str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                            str4 = "C101@5233L9:Row.kt#2w3rfo";
                            i5 = 1;
                        } else {
                            str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                            str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                            composer3 = startRestartGroup;
                            modifier5 = modifier4;
                            if (leftIcon instanceof Illustration.Icon) {
                                composer3.startReplaceGroup(-2015061208);
                                ComposerKt.sourceInformation(composer3, "55@2249L6,50@2005L296");
                                obj = null;
                                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                str4 = "C101@5233L9:Row.kt#2w3rfo";
                                i5 = 1;
                                UniconKt.m12227UniconfWhpE4E(((Illustration.Icon) leftIcon).m11304unboximpl(), null, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer3, 432, 48);
                                composer3 = composer3;
                                composer3.endReplaceGroup();
                            } else {
                                obj = null;
                                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                str4 = "C101@5233L9:Row.kt#2w3rfo";
                                i5 = 1;
                                if (!(leftIcon instanceof Illustration.Url)) {
                                    composer3.startReplaceGroup(489173734);
                                    composer3.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composer3.startReplaceGroup(489198710);
                                composer3.endReplaceGroup();
                            }
                        }
                        Modifier modifier6 = modifier5;
                        Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, modifier6, 1.0f, false, 2, null), 0.0f, i5, obj);
                        if (z4) {
                            composer3.startReplaceGroup(489204510);
                            ComposerKt.sourceInformation(composer3, "65@2533L12");
                            BorderStroke borderStroke = CardBorder.Default.INSTANCE.getBorderStroke(composer3, 6);
                            composer3.endReplaceGroup();
                            m676BorderStrokecXLIe8U = borderStroke;
                            i6 = 0;
                        } else {
                            composer3.startReplaceGroup(489205111);
                            composer3.endReplaceGroup();
                            i6 = 0;
                            m676BorderStrokecXLIe8U = BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(0), Color.INSTANCE.m6139getTransparent0d7_KjU());
                        }
                        Modifier modifier7 = DSExtensionsKt.topBorder(fillMaxHeight$default, m676BorderStrokecXLIe8U, composer3, i6);
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str2);
                        MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer3, 48);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str);
                        hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i6));
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifier7);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (!composer3.getInserting()) {
                            composer3.createNode(constructor2);
                        } else {
                            composer3.useNode();
                        }
                        m5397constructorimpl2 = Updater.m5397constructorimpl(composer3);
                        Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str4);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1905717131, "C72@2817L10,73@2874L6,68@2674L239,80@3139L6,75@2926L260:MenuListItem.kt#o4hur0");
                        Composer composer4 = composer3;
                        TextKt.m2626Text4IGK_g(text, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, 6).getBody1(), composer4, (i10 >> 6) & 14, 0, 65528);
                        IIcon iIcon5 = iIcon4;
                        UniconKt.m12227UniconfWhpE4E(iIcon5, null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(composer4, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer4, ((i10 >> 9) & 14) | 432, 48);
                        composer2 = composer4;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        iIcon3 = iIcon5;
                        z3 = z4;
                        modifier3 = modifier6;
                    }
                }
                z4 = z2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                int i102 = i4;
                Modifier m687clickableoSLSa3U$default2 = ClickableKt.m687clickableoSLSa3U$default(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12349getXxxlD9Ej5fM()), false, null, null, null, onClick, 15, null);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                }
                startRestartGroup.startReusableNode();
                if (!startRestartGroup.getInserting()) {
                }
                m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!m5397constructorimpl.getInserting()) {
                }
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash3);
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2015457697, "C65@2490L99,61@2375L821:MenuListItem.kt#o4hur0");
                if (!(leftIcon instanceof Illustration.Drawable)) {
                }
                Modifier modifier62 = modifier5;
                Modifier fillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance3, modifier62, 1.0f, false, 2, null), 0.0f, i5, obj);
                if (z4) {
                }
                Modifier modifier72 = DSExtensionsKt.topBorder(fillMaxHeight$default2, m676BorderStrokecXLIe8U, composer3, i6);
                Alignment.Vertical centerVertically22 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str2);
                MeasurePolicy rowMeasurePolicy22 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically22, composer3, 48);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str);
                hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i6));
                CompositionLocalMap currentCompositionLocalMap22 = composer3.getCurrentCompositionLocalMap();
                Modifier materializeModifier22 = ComposedModifierKt.materializeModifier(composer3, modifier72);
                Function0<ComposeUiNode> constructor22 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
                if (!(composer3.getApplier() instanceof Applier)) {
                }
                composer3.startReusableNode();
                if (!composer3.getInserting()) {
                }
                m5397constructorimpl2 = Updater.m5397constructorimpl(composer3);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy22, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap22, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash22 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!m5397constructorimpl2.getInserting()) {
                }
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash22);
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier22, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str4);
                RowScopeInstance rowScopeInstance22 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1905717131, "C72@2817L10,73@2874L6,68@2674L239,80@3139L6,75@2926L260:MenuListItem.kt#o4hur0");
                Composer composer42 = composer3;
                TextKt.m2626Text4IGK_g(text, RowScope.weight$default(rowScopeInstance22, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer3, 6).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, 6).getBody1(), composer42, (i102 >> 6) & 14, 0, 65528);
                IIcon iIcon52 = iIcon4;
                UniconKt.m12227UniconfWhpE4E(iIcon52, null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 11, null), MoneyfarmTheme.INSTANCE.getColors(composer42, 6).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer42, ((i102 >> 9) & 14) | 432, 48);
                composer2 = composer42;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                }
                iIcon3 = iIcon52;
                z3 = z4;
                modifier3 = modifier62;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                iIcon3 = iIcon2;
                z3 = z2;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MenuListItemKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        Unit MenuListItem$lambda$2;
                        MenuListItem$lambda$2 = MenuListItemKt.MenuListItem$lambda$2(Modifier.this, leftIcon, text, iIcon3, z3, onClick, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        return MenuListItem$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void MenuListPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1292766997);
        ComposerKt.sourceInformation(startRestartGroup, "C(MenuListPreview)88@3272L673:MenuListItem.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1292766997, i, -1, "com.moneyfarm.ds.composables.MenuListPreview (MenuListItem.kt:88)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$MenuListItemKt.INSTANCE.m11652getLambda$2107929617$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MenuListItemKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MenuListPreview$lambda$3;
                    MenuListPreview$lambda$3 = MenuListItemKt.MenuListPreview$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                    return MenuListPreview$lambda$3;
                }
            });
        }
    }
}
